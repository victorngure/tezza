package com.tezza.gatewayservice.saga.loanservice.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.loanservice.criteria.RepaymentScheduleRequestCriteria;
import com.tezza.gatewayservice.saga.loanservice.dto.RepaymentScheduleRequestDTO;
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
public class RepaymentScheduleRequestService {
    private static final Logger log = LoggerFactory.getLogger(RepaymentScheduleRequestService.class);

    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;

    public RepaymentScheduleRequestService(BaseUrl baseUrl, HttpUtility httpUtility) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
    }

    public GenericResponse save(RepaymentScheduleRequestDTO request) {
        log.info("Saving repayment schedule request for contractId:{}", request.getLoanContractId());
        return httpUtility.sendSyncPostRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.REPAYMENT_SCHEDULE_REQUESTS,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse update(Long id, RepaymentScheduleRequestDTO request) {
        log.info("Updating repayment schedule request with id {}: {}", id, request);
        return httpUtility.sendSyncPutRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.REPAYMENT_SCHEDULE_REQUESTS + "/" + id,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse findByCriteria(RepaymentScheduleRequestCriteria criteria, Pageable pageable) {
        log.info("Finding repayment schedule requests by criteria: {}, pageable: {}", criteria, pageable);
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.REPAYMENT_SCHEDULE_REQUESTS,
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse countByCriteria(RepaymentScheduleRequestCriteria criteria) {
        log.info("Counting repayment schedule requests by criteria: {}", criteria);
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("criteria", criteria);
        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.REPAYMENT_SCHEDULE_REQUESTS + "/count",
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse findOne(Long id) {
        log.info("Finding repayment schedule request by id: {}", id);
        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.REPAYMENT_SCHEDULE_REQUESTS + "/" + id,
                new HashMap<>(),
                GenericResponse.class
        );
    }

    public GenericResponse delete(Long id) {
        log.info("Deleting repayment schedule request by id: {}", id);
        return httpUtility.sendSyncDeleteRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.REPAYMENT_SCHEDULE_REQUESTS + "/" + id,
                GenericResponse.class
        );
    }
}

