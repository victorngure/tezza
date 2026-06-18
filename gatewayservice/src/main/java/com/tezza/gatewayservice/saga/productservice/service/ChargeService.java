package com.tezza.gatewayservice.saga.productservice.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.productservice.criteria.ChargeCriteria;
import com.tezza.gatewayservice.saga.productservice.dto.ChargeDTO;
import com.tezza.gatewayservice.shared.constants.endpoints.ProductServiceEndpoints;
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
public class ChargeService {
    private static final Logger log = LoggerFactory.getLogger(ChargeService.class);

    private final HttpUtility httpUtility;
    private final BaseUrl baseUrl;

    public ChargeService(HttpUtility httpUtility, BaseUrl baseUrl) {
        this.httpUtility = httpUtility;
        this.baseUrl = baseUrl;
    }

    public GenericResponse save(ChargeDTO request) {
        log.info("Saving new charge: {}", request);
        return httpUtility.sendSyncPostRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.CHARGES,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse update(Long id, ChargeDTO request) {
        log.info("Updating charge with id {}: {}", id, request);
        return httpUtility.sendSyncPutRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.CHARGES + "/" + id,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse findByCriteria(ChargeCriteria criteria, Pageable pageable) {
        log.info("Finding charges by criteria: {}, pageable: {}", criteria, pageable);
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.CHARGES,
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse countByCriteria(ChargeCriteria criteria) {
        log.info("Counting charges by criteria: {}", criteria);
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("criteria", criteria);
        return httpUtility.sendSyncGetRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.CHARGES + "/count",
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse findOne(Long id) {
        log.info("Finding charge by id: {}", id);
        return httpUtility.sendSyncGetRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.CHARGES + "/" + id,
                new HashMap<>(),
                GenericResponse.class
        );
    }

    public GenericResponse delete(Long id) {
        log.info("Deleting charge by id: {}", id);
        return httpUtility.sendSyncDeleteRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.CHARGES + "/" + id,
                GenericResponse.class
        );
    }
}