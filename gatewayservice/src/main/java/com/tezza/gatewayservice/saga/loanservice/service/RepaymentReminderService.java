package com.tezza.gatewayservice.saga.loanservice.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.loanservice.criteria.RepaymentReminderCriteria;
import com.tezza.gatewayservice.saga.loanservice.dto.RepaymentReminderDTO;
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
public class RepaymentReminderService {
    private static final Logger log = LoggerFactory.getLogger(RepaymentReminderService.class);

    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;

    public RepaymentReminderService(BaseUrl baseUrl, HttpUtility httpUtility) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
    }

    public GenericResponse save(RepaymentReminderDTO request) {
        log.info("Saving repayment reminder configuration: {}", request.getName());
        return httpUtility.sendSyncPostRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.REPAYMENT_REMINDERS,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse update(Long id, RepaymentReminderDTO request) {
        log.info("Updating repayment reminder configuration with id {}: {}", id, request);
        return httpUtility.sendSyncPutRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.REPAYMENT_REMINDERS + "/" + id,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse findByCriteria(RepaymentReminderCriteria criteria, Pageable pageable) {
        log.info("Finding repayment reminder configurations by criteria: {}, pageable: {}", criteria, pageable);
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.REPAYMENT_REMINDERS,
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse countByCriteria(RepaymentReminderCriteria criteria) {
        log.info("Counting repayment reminder configurations by criteria: {}", criteria);
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("criteria", criteria);
        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.REPAYMENT_REMINDERS + "/count",
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse findOne(Long id) {
        log.info("Finding repayment reminder configuration by id: {}", id);
        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.REPAYMENT_REMINDERS + "/" + id,
                new HashMap<>(),
                GenericResponse.class
        );
    }

    public GenericResponse delete(Long id) {
        log.info("Deleting repayment reminder configuration by id: {}", id);
        return httpUtility.sendSyncDeleteRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.REPAYMENT_REMINDERS + "/" + id,
                GenericResponse.class
        );
    }
}
