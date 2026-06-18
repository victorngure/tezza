package com.tezza.gatewayservice.saga.dispatcher.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.dispatcher.criteria.AccountBalanceRequestCriteria;
import com.tezza.gatewayservice.saga.dispatcher.dto.AccountBalanceRequestDTO;
import com.tezza.gatewayservice.shared.constants.endpoints.DispatcherEndpoints;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Map;

import static com.tezza.gatewayservice.shared.utils.RequestUtils.getStringObjectHashMap;

@Service
public class AccountBalanceRequestService {
    private static final Logger log = LoggerFactory.getLogger(AccountBalanceRequestService.class);

    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;

    public AccountBalanceRequestService(BaseUrl baseUrl, HttpUtility httpUtility) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
    }

    public GenericResponse save(AccountBalanceRequestDTO dto) {
        log.info("Saving account balance request: {}", dto);
        return httpUtility.sendSyncPostRequest(
                baseUrl.dispatcherUrl() + DispatcherEndpoints.ACCOUNT_BALANCE_REQUEST,
                dto,
                GenericResponse.class
        );
    }

    public GenericResponse update(Long id, AccountBalanceRequestDTO dto) {
        log.info("Updating account balance request id {}: {}", id, dto);
        return httpUtility.sendSyncPutRequest(
                baseUrl.dispatcherUrl() + DispatcherEndpoints.ACCOUNT_BALANCE_REQUEST + "/" + id,
                dto,
                GenericResponse.class
        );
    }

    public GenericResponse findOne(Long id) {
        log.info("Getting account balance request id {}", id);
        return httpUtility.sendSyncGetRequest(
                baseUrl.dispatcherUrl() + DispatcherEndpoints.ACCOUNT_BALANCE_REQUEST + "/" + id,
                null,
                GenericResponse.class
        );
    }

    public GenericResponse findByCriteria(AccountBalanceRequestCriteria criteria, Pageable pageable) {
        log.info("Finding account balance requests by criteria: {}, pageable: {}", criteria, pageable);
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(
                baseUrl.dispatcherUrl() + DispatcherEndpoints.ACCOUNT_BALANCE_REQUEST,
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse delete(Long id) {
        log.info("Deleting account balance request id {}", id);
        return httpUtility.sendSyncDeleteRequest(
                baseUrl.dispatcherUrl() + DispatcherEndpoints.ACCOUNT_BALANCE_REQUEST + "/" + id,
                GenericResponse.class
        );
    }

    public GenericResponse processResultCallback(String callbackBody) {
        log.info("Forwarding account balance callback result.");
        return httpUtility.sendSyncPostRequest(
                baseUrl.dispatcherUrl() + DispatcherEndpoints.ACCOUNT_BALANCE_REQUEST + "/results",
                callbackBody,
                GenericResponse.class
        );
    }
}
