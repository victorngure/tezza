package com.tezza.gatewayservice.saga.loanservice.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.shared.constants.endpoints.LoanServiceEndpoints;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class LoanProcessingHistoryService {
    private static final Logger log = LoggerFactory.getLogger(LoanProcessingHistoryService.class);

    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;

    public LoanProcessingHistoryService(BaseUrl baseUrl, HttpUtility httpUtility) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
    }

    public GenericResponse get(String loanReference) {
        log.info("Getting loan processing history for {}", loanReference);

        Map<String, Object> queryParams = Map.of("loanReference", loanReference);

        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_PROCESSING_HISTORY,
                queryParams,
                GenericResponse.class
        );
    }
}
