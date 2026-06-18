package com.tezza.gatewayservice.saga.loanservice.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.loanservice.criteria.RepaymentScheduleCriteria;
import com.tezza.gatewayservice.saga.loanservice.dto.RepaymentScheduleDTO;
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
public class RepaymentScheduleService {
    private static final Logger log = LoggerFactory.getLogger(RepaymentScheduleService.class);

    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;

    public RepaymentScheduleService(BaseUrl baseUrl, HttpUtility httpUtility) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
    }

    public GenericResponse save(RepaymentScheduleDTO request) {
        log.info("Saving repayment schedule for contractId:{}", request.getLoanContractId());
        return httpUtility.sendSyncPostRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.REPAYMENT_SCHEDULES,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse update(Long id, RepaymentScheduleDTO request) {
        log.info("Updating repayment schedule with id {}: {}", id, request);
        return httpUtility.sendSyncPutRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.REPAYMENT_SCHEDULES + "/" + id,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse findByCriteria(RepaymentScheduleCriteria criteria, Pageable pageable) {
        log.info("Finding repayment schedules by criteria: {}, pageable: {}", criteria, pageable);
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.REPAYMENT_SCHEDULES,
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse countByCriteria(RepaymentScheduleCriteria criteria) {
        log.info("Counting repayment schedules by criteria: {}", criteria);
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("criteria", criteria);
        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.REPAYMENT_SCHEDULES + "/count",
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse findOne(Long id) {
        log.info("Finding repayment schedule by id: {}", id);
        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.REPAYMENT_SCHEDULES + "/" + id,
                new HashMap<>(),
                GenericResponse.class
        );
    }

    public GenericResponse delete(Long id) {
        log.info("Deleting repayment schedule by id: {}", id);
        return httpUtility.sendSyncDeleteRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.REPAYMENT_SCHEDULES + "/" + id,
                GenericResponse.class
        );
    }
}

