package com.tezza.gatewayservice.saga.loanservice.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.gatewayservice.dao.MakerCheckerRequestDao;
import com.tezza.gatewayservice.saga.gatewayservice.model.MakerCheckerRequest;
import com.tezza.gatewayservice.saga.loanservice.dto.LoanApplicationDTO;
import com.tezza.gatewayservice.saga.loanservice.dto.LoanProfileDTO;
import com.tezza.gatewayservice.security.makerchecker.OperationKeys;
import com.tezza.gatewayservice.shared.constants.Constants;
import com.tezza.gatewayservice.shared.constants.endpoints.LoanServiceEndpoints;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import com.tezza.gatewayservice.shared.utils.SecurityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LoanProfileService {
    private static final Logger log = LoggerFactory.getLogger(LoanProfileService.class);
    private static final String PENDING_APPROVAL_STATUS = "PENDING_APPROVAL";

    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;
    private final MakerCheckerRequestDao makerCheckerRequestDao;
    private final ObjectMapper objectMapper;

    public LoanProfileService(
            BaseUrl baseUrl,
            HttpUtility httpUtility,
            MakerCheckerRequestDao makerCheckerRequestDao,
            ObjectMapper objectMapper) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
        this.makerCheckerRequestDao = makerCheckerRequestDao;
        this.objectMapper = objectMapper;
    }

    public GenericResponse getLoanProfile() {
        log.info("Getting loan profile");

        Optional<LoanApplicationDTO> pendingLoanApplication = getPendingLoanApplication();
        if (pendingLoanApplication.isPresent()) {
            return pendingLoanProfileResponse(pendingLoanApplication.get());
        }

        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_PROFILE,
                null,
                GenericResponse.class
        );
    }

    private GenericResponse<LoanProfileDTO> pendingLoanProfileResponse(LoanApplicationDTO pendingLoanApplication) {
        LoanProfileDTO loanProfile = new LoanProfileDTO();
        loanProfile.setLoanApplication(pendingLoanApplication);
        return GenericResponse.success("Pending loan application awaiting maker checker approval.", loanProfile);
    }

    private Optional<LoanApplicationDTO> getPendingLoanApplication() {
        return SecurityUtils.getCurrentUserLogin()
                .map(username -> makerCheckerRequestDao
                        .findByOperationKeyAndTargetServiceAndCreatedByAndStatusInOrderByCreatedAtDesc(
                                OperationKeys.LOAN_APPLICATION_CREATE,
                                Constants.LOAN_SERVICE,
                                username,
                                List.of(Constants.PENDING, Constants.IN_PROGRESS)
                        )
                        .stream()
                        .map(this::toPendingLoanApplication)
                        .filter(loanApplication -> loanApplication != null)
                        .findFirst())
                .orElse(Optional.empty());
    }

    private LoanApplicationDTO toPendingLoanApplication(MakerCheckerRequest request) {
        try {
            LoanApplicationDTO loanApplication = objectMapper.readValue(request.getRequestBody(), LoanApplicationDTO.class);
            loanApplication.setStatus(PENDING_APPROVAL_STATUS);
            loanApplication.setRemarks("Pending maker checker approval");
            loanApplication.setCreatedAt(request.getCreatedAt());
            loanApplication.setCreatedBy(request.getCreatedBy());
            return loanApplication;
        } catch (Exception e) {
            log.warn("Failed to parse pending maker checker loan application request {}: {}",
                    request.getId(),
                    e.getMessage());
            return null;
        }
    }
}
