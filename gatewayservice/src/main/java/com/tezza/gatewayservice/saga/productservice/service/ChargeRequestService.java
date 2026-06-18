package com.tezza.gatewayservice.saga.productservice.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.productservice.criteria.ChargeRequestCriteria;
import com.tezza.gatewayservice.saga.productservice.dto.ChargeRequestDTO;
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
public class ChargeRequestService {
    private static final Logger log = LoggerFactory.getLogger(ChargeRequestService.class);

    private final HttpUtility httpUtility;
    private final BaseUrl baseUrl;

    public ChargeRequestService(HttpUtility httpUtility, BaseUrl baseUrl) {
        this.httpUtility = httpUtility;
        this.baseUrl = baseUrl;
    }

    public GenericResponse save(ChargeRequestDTO request) {
        log.info("Saving new charge request: {}", request);
        return httpUtility.sendSyncPostRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.CHARGE_REQUESTS,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse update(Long id, ChargeRequestDTO request) {
        log.info("Updating charge request with id {}: {}", id, request);
        return httpUtility.sendSyncPutRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.CHARGE_REQUESTS + "/" + id,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse findByCriteria(ChargeRequestCriteria criteria, Pageable pageable) {
        log.info("Finding charge requests by criteria: {}, pageable: {}", criteria, pageable);
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.CHARGE_REQUESTS,
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse countByCriteria(ChargeRequestCriteria criteria) {
        log.info("Counting charge requests by criteria: {}", criteria);
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("criteria", criteria);
        return httpUtility.sendSyncGetRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.CHARGE_REQUESTS + "/count",
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse findOne(Long id) {
        log.info("Finding charge request by id: {}", id);
        return httpUtility.sendSyncGetRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.CHARGE_REQUESTS + "/" + id,
                new HashMap<>(),
                GenericResponse.class
        );
    }

    public GenericResponse delete(Long id) {
        log.info("Deleting charge request by id: {}", id);
        return httpUtility.sendSyncDeleteRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.CHARGE_REQUESTS + "/" + id,
                GenericResponse.class
        );
    }
}