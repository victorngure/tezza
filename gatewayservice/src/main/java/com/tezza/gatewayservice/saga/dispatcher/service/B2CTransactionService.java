package com.tezza.gatewayservice.saga.dispatcher.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.dispatcher.criteria.B2CTransactionCriteria;
import com.tezza.gatewayservice.saga.dispatcher.dto.B2CTransactionDTO;
import com.tezza.gatewayservice.saga.dispatcher.dto.B2CTransactionResultDTO;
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
public class B2CTransactionService {
    private static final Logger log = LoggerFactory.getLogger(B2CTransactionService.class);

    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;

    public B2CTransactionService(BaseUrl baseUrl, HttpUtility httpUtility) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
    }

    public GenericResponse save(B2CTransactionDTO b2CTransactionDTO) {
        log.info("Received B2C Transaction: {}", b2CTransactionDTO);

        return httpUtility.sendSyncPostRequest(
                baseUrl.dispatcherUrl() + DispatcherEndpoints.B2C_TRANSACTION,
                b2CTransactionDTO,
                GenericResponse.class
        );
    }

    public GenericResponse processResultCallback(B2CTransactionResultDTO callbackDTO) {
        log.info("Received B2C Transaction Result Callback: {}", callbackDTO);

        return httpUtility.sendSyncPostRequest(
                baseUrl.dispatcherUrl() + DispatcherEndpoints.B2C_TRANSACTION + "/results",
                callbackDTO,
                GenericResponse.class
        );
    }

    public GenericResponse findByCriteria(B2CTransactionCriteria criteria, Pageable pageable) {
        log.info("Finding transactions by criteria: {}, pageable: {}", criteria, pageable);

        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(
                baseUrl.dispatcherUrl() + DispatcherEndpoints.B2C_TRANSACTION,
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse getTransactionHistory(String transactionReference) {
        log.info("Getting transaction history for reference: {}", transactionReference);

        Map<String, Object> queryParams = Map.of("transactionReference", transactionReference);
        return httpUtility.sendSyncGetRequest(
                baseUrl.dispatcherUrl() + DispatcherEndpoints.B2C_TRANSACTION + "/history",
                queryParams,
                GenericResponse.class
        );
    }
}
