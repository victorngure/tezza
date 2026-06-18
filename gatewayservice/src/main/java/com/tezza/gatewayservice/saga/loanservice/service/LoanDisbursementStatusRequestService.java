package com.tezza.gatewayservice.saga.loanservice.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.loanservice.criteria.LoanDisbursementStatusRequestCriteria;
import com.tezza.gatewayservice.saga.loanservice.dto.LoanDisbursementStatusRequestDTO;
import com.tezza.gatewayservice.shared.constants.endpoints.LoanServiceEndpoints;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

import static com.tezza.gatewayservice.shared.utils.RequestUtils.getStringObjectHashMap;

@Service
public class LoanDisbursementStatusRequestService {
    private static final Logger log = LoggerFactory.getLogger(LoanDisbursementStatusRequestService.class);

    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;

    public LoanDisbursementStatusRequestService(BaseUrl baseUrl, HttpUtility httpUtility) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
    }

    public GenericResponse save(LoanDisbursementStatusRequestDTO request) {
        log.info("Saving loan disbursement status request for disbursementId:{}", request.getId());
        return httpUtility.sendSyncPostRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_DISBURSEMENT_STATUS_REQUESTS,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse update(Long id, LoanDisbursementStatusRequestDTO request) {
        log.info("Updating loan disbursement status request with id {}: {}", id, request);
        return httpUtility.sendSyncPutRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_DISBURSEMENT_STATUS_REQUESTS + "/" + id,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse findByCriteria(LoanDisbursementStatusRequestCriteria criteria, Pageable pageable) {
        log.info("Finding loan disbursement status requests by criteria: {}, pageable: {}", criteria, pageable);
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_DISBURSEMENT_STATUS_REQUESTS,
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse countByCriteria(LoanDisbursementStatusRequestCriteria criteria) {
        log.info("Counting loan disbursement status requests by criteria: {}", criteria);
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("criteria", criteria);
        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_DISBURSEMENT_STATUS_REQUESTS + "/count",
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse findOne(Long id) {
        log.info("Finding loan disbursement status request by id: {}", id);
        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_DISBURSEMENT_STATUS_REQUESTS + "/" + id,
                new HashMap<>(),
                GenericResponse.class
        );
    }

    public GenericResponse delete(Long id) {
        log.info("Deleting loan disbursement status request by id: {}", id);
        return httpUtility.sendSyncDeleteRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_DISBURSEMENT_STATUS_REQUESTS + "/" + id,
                GenericResponse.class
        );
    }
}

