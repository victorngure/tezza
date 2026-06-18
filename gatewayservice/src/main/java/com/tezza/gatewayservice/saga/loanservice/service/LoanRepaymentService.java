package com.tezza.gatewayservice.saga.loanservice.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.loanservice.criteria.LoanRepaymentCriteria;
import com.tezza.gatewayservice.saga.loanservice.dto.LoanRepaymentDTO;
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
public class LoanRepaymentService {
    private static final Logger log = LoggerFactory.getLogger(LoanRepaymentService.class);

    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;

    public LoanRepaymentService(BaseUrl baseUrl, HttpUtility httpUtility) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
    }

    public GenericResponse save(LoanRepaymentDTO request) {
        log.info("Saving loan repayment for loanContractId:{}", request.getLoanContractId());
        return httpUtility.sendSyncPostRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_REPAYMENTS,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse update(Long id, LoanRepaymentDTO request) {
        log.info("Updating loan repayment with id {}: {}", id, request);
        return httpUtility.sendSyncPutRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_REPAYMENTS + "/" + id,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse findByCriteria(LoanRepaymentCriteria criteria, Pageable pageable) {
        log.info("Finding loan repayments by criteria: {}, pageable: {}", criteria, pageable);
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_REPAYMENTS,
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse countByCriteria(LoanRepaymentCriteria criteria) {
        log.info("Counting loan repayments by criteria: {}", criteria);
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("criteria", criteria);
        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_REPAYMENTS + "/count",
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse findOne(Long id) {
        log.info("Finding loan repayment by id: {}", id);
        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_REPAYMENTS + "/" + id,
                new HashMap<>(),
                GenericResponse.class
        );
    }

    public GenericResponse delete(Long id) {
        log.info("Deleting loan repayment by id: {}", id);
        return httpUtility.sendSyncDeleteRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_REPAYMENTS + "/" + id,
                GenericResponse.class
        );
    }
}

