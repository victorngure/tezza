package com.tezza.gatewayservice.saga.dispatcher.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.dispatcher.criteria.C2BTransactionCriteria;
import com.tezza.gatewayservice.saga.dispatcher.dto.C2BPaybillResultDTO;
import com.tezza.gatewayservice.saga.dispatcher.dto.C2BTransactionDTO;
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
public class C2BTransactionService {
    private static final Logger log = LoggerFactory.getLogger(C2BTransactionService.class);

    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;

    public C2BTransactionService(BaseUrl baseUrl, HttpUtility httpUtility) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
    }

    public GenericResponse save(C2BTransactionDTO callbackDTO) {
        log.info("Received C2B Transaction Request: {}", callbackDTO);

        return httpUtility.sendSyncPostRequest(
                baseUrl.dispatcherUrl() + DispatcherEndpoints.C2B_TRANSACTION,
                callbackDTO,
                GenericResponse.class
        );
    }

    public GenericResponse processResultCallback(C2BPaybillResultDTO callbackDTO) {
        log.info("Received C2B Transaction Result Callback: {}", callbackDTO);

        return httpUtility.sendSyncPostRequest(
                baseUrl.dispatcherUrl() + DispatcherEndpoints.C2B_TRANSACTION + "/results",
                callbackDTO,
                GenericResponse.class
        );
    }

    public GenericResponse findByCriteria(C2BTransactionCriteria criteria, Pageable pageable) {
        log.info("Finding transactions by criteria: {}, pageable: {}", criteria, pageable);

        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(
                baseUrl.dispatcherUrl() + DispatcherEndpoints.C2B_TRANSACTION,
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse getTransactionHistory(String transactionReference) {
        log.info("Getting transaction history for reference: {}", transactionReference);

        Map<String, Object> queryParams = Map.of("transactionReference", transactionReference);
        return httpUtility.sendSyncGetRequest(
                baseUrl.dispatcherUrl() + DispatcherEndpoints.C2B_TRANSACTION + "/history",
                queryParams,
                GenericResponse.class
        );
    }
}
