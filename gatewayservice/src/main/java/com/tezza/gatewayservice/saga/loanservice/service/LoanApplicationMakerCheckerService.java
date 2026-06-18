package com.tezza.gatewayservice.saga.loanservice.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.loanservice.dto.LoanApplicationDTO;
import com.tezza.gatewayservice.security.makerchecker.MakerChecker;
import com.tezza.gatewayservice.security.makerchecker.OperationKeys;
import com.tezza.gatewayservice.shared.constants.Constants;
import com.tezza.gatewayservice.shared.constants.endpoints.LoanServiceEndpoints;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import org.springframework.stereotype.Service;

@Service
public class LoanApplicationMakerCheckerService {
    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;

    public LoanApplicationMakerCheckerService(BaseUrl baseUrl, HttpUtility httpUtility) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
    }

    @MakerChecker(operationKey = OperationKeys.LOAN_APPLICATION_CREATE,
            targetService = Constants.LOAN_SERVICE,
            apiRoute = LoanServiceEndpoints.LOAN_APPLICATIONS)
    public Object submit(LoanApplicationDTO request) {
        return httpUtility.sendSyncPostRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_APPLICATIONS,
                request,
                GenericResponse.class
        );
    }
}