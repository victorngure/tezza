package com.tezza.gatewayservice.saga.loanservice.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.loanservice.criteria.LoanDisbursementCriteria;
import com.tezza.gatewayservice.saga.loanservice.dto.LoanDisbursementDTO;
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
public class LoanDisbursementService {
    private static final Logger log = LoggerFactory.getLogger(LoanDisbursementService.class);

    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;

    public LoanDisbursementService(BaseUrl baseUrl, HttpUtility httpUtility) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
    }

    public GenericResponse save(LoanDisbursementDTO request) {
        log.info("Saving loan disbursement for contractId:{}", request.getLoanContractId());
        return httpUtility.sendSyncPostRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_DISBURSEMENTS,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse update(Long id, LoanDisbursementDTO request) {
        log.info("Updating loan disbursement with id {}: {}", id, request);
        return httpUtility.sendSyncPutRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_DISBURSEMENTS + "/" + id,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse findByCriteria(LoanDisbursementCriteria criteria, Pageable pageable) {
        log.info("Finding loan disbursements by criteria: {}, pageable: {}", criteria, pageable);
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_DISBURSEMENTS,
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse countByCriteria(LoanDisbursementCriteria criteria) {
        log.info("Counting loan disbursements by criteria: {}", criteria);
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("criteria", criteria);
        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_DISBURSEMENTS + "/count",
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse findOne(Long id) {
        log.info("Finding loan disbursement by id: {}", id);
        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_DISBURSEMENTS + "/" + id,
                new HashMap<>(),
                GenericResponse.class
        );
    }

    public GenericResponse delete(Long id) {
        log.info("Deleting loan disbursement by id: {}", id);
        return httpUtility.sendSyncDeleteRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_DISBURSEMENTS + "/" + id,
                GenericResponse.class
        );
    }
}

