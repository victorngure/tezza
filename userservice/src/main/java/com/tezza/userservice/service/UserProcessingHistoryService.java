package com.tezza.userservice.service;

import com.tezza.userservice.dao.CollateralRequestDao;
import com.tezza.userservice.dao.LoanHistoryRequestDao;
import com.tezza.userservice.dao.OnboardingDao;
import com.tezza.userservice.dao.ScoreCardDao;
import com.tezza.userservice.dto.UserProcessingHistoryDTO;
import com.tezza.userservice.model.CollateralRequest;
import com.tezza.userservice.model.LoanHistoryRequest;
import com.tezza.userservice.model.Onboarding;
import com.tezza.userservice.model.ScoreCard;
import com.tezza.userservice.shared.constants.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class UserProcessingHistoryService {
    private static final Logger log = LoggerFactory.getLogger(UserProcessingHistoryService.class);

    private final OnboardingDao onboardingDao;
    private final CollateralRequestDao collateralRequestDao;
    private final LoanHistoryRequestDao loanHistoryRequestDao;
    private final ScoreCardDao scoreCardDao;

    public UserProcessingHistoryService(
            OnboardingDao onboardingDao,
            CollateralRequestDao collateralRequestDao,
            LoanHistoryRequestDao loanHistoryRequestDao,
            ScoreCardDao scoreCardDao
    ) {
        this.onboardingDao = onboardingDao;
        this.collateralRequestDao = collateralRequestDao;
        this.loanHistoryRequestDao = loanHistoryRequestDao;
        this.scoreCardDao = scoreCardDao;
    }

    public List<UserProcessingHistoryDTO> get(String nationalId) {
        log.info("Getting user processing history for national ID: {}", nationalId);

        Onboarding onboarding = onboardingDao.findTopByNationalIdOrderByCreatedAtDesc(nationalId).orElse(null);
        CollateralRequest collateralRequest = collateralRequestDao.findTopByNationalIdOrderByCreatedAtDesc(nationalId).orElse(null);
        LoanHistoryRequest loanHistoryRequest = loanHistoryRequestDao.findTopByNationalIdOrderByCreatedAtDesc(nationalId).orElse(null);
        ScoreCard scoreCard = scoreCardDao.findTopByUserNationalIdOrderByCreatedAtDesc(nationalId).orElse(null);

        List<UserProcessingHistoryDTO> history = new ArrayList<>();
        history.add(build(onboarding == null ? null : onboarding.getCreatedAt(), "Onboarding", onboarding == null ? null : onboarding.getRequestPayload(), onboarding == null ? null : onboarding.getResponsePayload(), null, onboarding == null ? null : onboarding.getStatus(), Constants.ONBOARDING_ENDPOINT));
        history.add(build(collateralRequest == null ? null : collateralRequest.getCreatedAt(), "Collateral Check", collateralRequest == null ? null : collateralRequest.getRequestPayload(), collateralRequest == null ? null : collateralRequest.getResponsePayload(), null, collateralRequest == null ? null : collateralRequest.getStatus().toUpperCase(), Constants.COLLATERAL_CHECK_ENDPOINT));
        history.add(build(loanHistoryRequest == null ? null : loanHistoryRequest.getCreatedAt(), "LoanHistory Check", loanHistoryRequest == null ? null : loanHistoryRequest.getRequestPayload(), loanHistoryRequest == null ? null : loanHistoryRequest.getResponsePayload(), null, loanHistoryRequest == null ? null : loanHistoryRequest.getStatus().toUpperCase(), Constants.LOAN_HISTORY_CHECK_ENDPOINT));
        history.add(build(scoreCard == null ? null : scoreCard.getModifiedAt(), "Credit Scoring", null, scoreCard == null ? null : scoreCard.getResponse(), null, scoreCard == null ? null : scoreCard.getStatus().toUpperCase(), Constants.SCORE_CARD_ENDPOINT));

        return history;
    }

    private UserProcessingHistoryDTO build(Date createdAt, String requestType, String requestBody, String responseBody, String callbackBody, String status, String endpoint) {
        UserProcessingHistoryDTO dto = new UserProcessingHistoryDTO();

        dto.setCreatedAt(createdAt);
        dto.setRequestType(requestType);
        dto.setRequestBody(requestBody);
        dto.setResponseBody(responseBody);
        dto.setCallbackBody(callbackBody);
        dto.setEndpoint(endpoint);
        dto.setStatus(status == null || status.isBlank() ? Constants.PENDING : status);
        return dto;
    }
}
