package com.tezza.gatewayservice.saga.creditservice.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tezza.gatewayservice.network.HttpUtility;
import com.mwananchigo.gatewayservice.saga.userservice.dto.*;
import com.tezza.gatewayservice.saga.creditservice.mapper.ScoreCardMapper;
import com.tezza.gatewayservice.saga.userservice.dto.*;
import com.tezza.gatewayservice.saga.userservice.service.CollateralRequestService;
import com.tezza.gatewayservice.saga.userservice.service.LoanHistoryRequestService;
import com.tezza.gatewayservice.saga.userservice.service.ScoreCardService;
import com.tezza.gatewayservice.saga.userservice.service.UserService;
import com.tezza.gatewayservice.shared.constants.Constants;
import com.tezza.gatewayservice.shared.exceptions.BadRequestException;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import com.tezza.gatewayservice.shared.utils.StringSeparator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.concurrent.DelegatingSecurityContextRunnable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@Service
public class CreditScoreService {
    private static final Logger log = LoggerFactory.getLogger(CreditScoreService.class);

    private final UserService userService;
    private final HttpUtility httpUtility;
    private final BaseUrl baseUrl;
    private final ObjectMapper objectMapper;
    private final ScoreCardService scoreCardService;
    private final CollateralRequestService collateralRequestService;
    private final LoanHistoryRequestService loanHistoryRequestService;

    @Value("${credit.service.token}")
    private String apiToken;

    public CreditScoreService(HttpUtility httpUtility,
                              BaseUrl baseUrl,
                              ObjectMapper objectMapper,
                              UserService userService,
                              ScoreCardService scoreCardService,
                              CollateralRequestService collateralRequestService,
                              LoanHistoryRequestService loanHistoryRequestService) {
        this.baseUrl = baseUrl;
        this.userService = userService;
        this.httpUtility = httpUtility;
        this.objectMapper = objectMapper;
        this.scoreCardService = scoreCardService;
        this.collateralRequestService = collateralRequestService;
        this.loanHistoryRequestService = loanHistoryRequestService;
    }

    public GenericResponse calculateLimit(String nationalId, String token) {
        log.info("Calculating credit limit for national ID: {}", nationalId);

        if(nationalId == null || nationalId.isEmpty()) {
            log.error("National ID is required to calculate credit limit");
            throw new BadRequestException("National ID is required to calculate credit limit");
        }

        verifyRequest(token, nationalId);

        CompletableFuture.runAsync(new DelegatingSecurityContextRunnable(() -> {
            SecurityContext securityContext = SecurityContextHolder.getContext();

            CompletableFuture<Void> collateralRefreshFuture = CompletableFuture.runAsync(
                    new DelegatingSecurityContextRunnable(() -> refreshCollateral(nationalId), securityContext)
            );
            CompletableFuture<Void> loanHistoryRefreshFuture = CompletableFuture.runAsync(
                    new DelegatingSecurityContextRunnable(() -> refreshLoanHistory(nationalId), securityContext)
            );

            CompletableFuture.allOf(collateralRefreshFuture, loanHistoryRefreshFuture).join();

            UserProfileDTO userProfileDTO = fetchUserProfile(nationalId);
            ScoreCardDTO scoreCard = calculateUserLimit(userProfileDTO);

            ensureSuccessfulResponse(
                    scoreCardService.save(scoreCard),
                    "Error while saving score card for national ID: " + nationalId
            );
        })).exceptionally(ex -> {
            log.error("Credit limit calculation failed for national ID: {}", nationalId, ex);
            return null;
        });

        return new GenericResponse(200, "success", "Credit limit calculation initiated", null);
    }

    private void refreshCollateral(String nationalId) {
        CollateralRequestDTO collateralRequestDTO = new CollateralRequestDTO();
        collateralRequestDTO.setNationalId(nationalId);

        ensureSuccessfulResponse(
                collateralRequestService.save(collateralRequestDTO),
                "Error while refreshing collateral for national ID: " + nationalId
        );
    }

    private void refreshLoanHistory(String nationalId) {
        LoanHistoryRequestDTO loanHistoryRequestDTO = new LoanHistoryRequestDTO();
        loanHistoryRequestDTO.setNationalId(nationalId);

        ensureSuccessfulResponse(
                loanHistoryRequestService.save(loanHistoryRequestDTO),
                "Error while refreshing loan history for national ID: " + nationalId
        );
    }

    private void ensureSuccessfulResponse(GenericResponse response, String errorMessage) {
        if(response == null || !"success".equalsIgnoreCase(response.getStatus())) {
            log.error(errorMessage);
            throw new BadRequestException(errorMessage);
        }
    }

    public void verifyRequest(String token, String nationalId) {
        log.info("Verifying request for national ID: {}", nationalId);

        if(token == null || token.isEmpty()) {
            return;
        }

        UserDTO userDTO = userService.getUserDetails(token);

        if(userDTO == null) {
            log.error("Invalid token provided for national ID: {}", nationalId);
            throw new BadRequestException("Invalid token provided.");
        }

        if(userDTO.getUserType().equals(Constants.CUSTOMER) &&
                !userDTO.getNationalId().equals(nationalId)) {
            log.error("Token national ID does not match request national ID: {}", nationalId);
            throw new BadRequestException("An error occurred while processing the request.");
        }
    }

    public UserProfileDTO fetchUserProfile(String nationalId) {
        log.info("Fetching user profile for national ID: {}", nationalId);

        GenericResponse userProfileResponse = userService.getUserProfile(nationalId);

        if(userProfileResponse == null || !userProfileResponse.getStatus().equals("success") || userProfileResponse.getData() == null) {
            log.error("Error while fetching user profile for national ID: {}", nationalId);
            throw new BadRequestException("Error while fetching user profile");
        }

        Object data = userProfileResponse.getData();
        UserProfileDTO profile = objectMapper.convertValue(data, UserProfileDTO.class);

        LoanHistoryDTO loanHistory = profile.getLoanHistories();
        if(loanHistory != null) {
            loanHistory.setTotalLoanBalance(loanHistory.getHighestApprovedAmount());
            profile.setLoanHistories(loanHistory);
        }

        return profile;
    }

    public ScoreCardDTO calculateUserLimit(UserProfileDTO userProfileDTO) {
        log.info("Calculating user limit: {}", userProfileDTO);

        if(userProfileDTO == null || userProfileDTO.getUser() == null) {
            log.error("User profile is null");
            throw new BadRequestException("User profile is null");
        }

        if(userProfileDTO.getUser().getNationalId() == null || userProfileDTO.getUser().getNationalId().isEmpty()) {
            log.error("User national ID is required to calculate credit limit");
            throw new BadRequestException("An error occurred while processing the request.");
        }

        if(userProfileDTO.getUser().getFullNames() == null || userProfileDTO.getUser().getFullNames().isEmpty()) {
            log.error("User full names are required to calculate credit limit for user : {}", userProfileDTO.getUser().getNationalId());
            throw new BadRequestException("An error occurred while processing the request.");
        }

        String[] names = StringSeparator.extractFirstTwoNames(userProfileDTO.getUser().getFullNames());
        if(names == null || names.length < 2) {
            log.error("At least two names are required to calculate credit limit for user : {}", userProfileDTO.getUser().getNationalId());
            throw new BadRequestException("An error occurred while processing the request.");
        }

        Map<String, String> headers = new HashMap<>();
        headers.put("name1", names[0]);
        headers.put("name2", names[1]);
        headers.put("nationalId", userProfileDTO.getUser().getNationalId());
        headers.put("Authorization", "Basic " + apiToken);
        headers.put("use-fallback", "false");

        String responseJson = httpUtility.sendSyncPostRequest(
                baseUrl.creditServiceBaseUrl() + "/api/calculate-limit",
                userProfileDTO,
                String.class,
                headers
        );

        log.info("Credit scoring response : {}", responseJson);

        if(responseJson == null || responseJson.isEmpty()) {
            log.error("Error while calculating credit limit for national ID: {}", userProfileDTO.getUser().getNationalId());
            throw new BadRequestException("Error while calculating credit limit");
        }

        ScoreCardDTO scoreCard = new ScoreCardMapper().map(responseJson);
        scoreCard.setResponse(responseJson);

        log.info("Score card : {}", scoreCard);

        return scoreCard;
    }
}
