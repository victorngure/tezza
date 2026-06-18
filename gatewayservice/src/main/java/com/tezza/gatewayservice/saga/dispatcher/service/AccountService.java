package com.tezza.gatewayservice.saga.dispatcher.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.dispatcher.criteria.AccountCriteria;
import com.tezza.gatewayservice.saga.dispatcher.dto.AccountDTO;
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
public class AccountService {
    private static final Logger log = LoggerFactory.getLogger(AccountService.class);

    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;

    public AccountService(BaseUrl baseUrl, HttpUtility httpUtility) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
    }

    public GenericResponse save(AccountDTO dto) {
        log.info("Saving account: {}", dto);
        return httpUtility.sendSyncPostRequest(
                baseUrl.dispatcherUrl() + DispatcherEndpoints.ACCOUNT,
                dto,
                GenericResponse.class
        );
    }

    public GenericResponse update(Long id, AccountDTO dto) {
        log.info("Updating account id {}: {}", id, dto);
        return httpUtility.sendSyncPutRequest(
                baseUrl.dispatcherUrl() + DispatcherEndpoints.ACCOUNT + "/" + id,
                dto,
                GenericResponse.class
        );
    }

    public GenericResponse findOne(Long id) {
        log.info("Getting account id {}", id);
        return httpUtility.sendSyncGetRequest(
                baseUrl.dispatcherUrl() + DispatcherEndpoints.ACCOUNT + "/" + id,
                null,
                GenericResponse.class
        );
    }

    public GenericResponse findByCriteria(AccountCriteria criteria, Pageable pageable) {
        log.info("Finding accounts by criteria: {}, pageable: {}", criteria, pageable);
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(
                baseUrl.dispatcherUrl() + DispatcherEndpoints.ACCOUNT,
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse delete(Long id) {
        log.info("Deleting account id {}", id);
        return httpUtility.sendSyncDeleteRequest(
                baseUrl.dispatcherUrl() + DispatcherEndpoints.ACCOUNT + "/" + id,
                GenericResponse.class
        );
    }
}
