package com.tezza.gatewayservice.saga.productservice.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.productservice.criteria.ProductRequestCriteria;
import com.tezza.gatewayservice.saga.productservice.dto.ProductRequestDTO;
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
public class ProductRequestService {
    private static final Logger log = LoggerFactory.getLogger(ProductRequestService.class);

    private final HttpUtility httpUtility;
    private final BaseUrl baseUrl;

    public ProductRequestService(HttpUtility httpUtility, BaseUrl baseUrl) {
        this.httpUtility = httpUtility;
        this.baseUrl = baseUrl;
    }

    public GenericResponse save(ProductRequestDTO request) {
        return httpUtility.sendSyncPostRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.PRODUCT_REQUESTS,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse update(Long id, ProductRequestDTO request) {
        return httpUtility.sendSyncPutRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.PRODUCT_REQUESTS + "/" + id,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse findByCriteria(ProductRequestCriteria criteria, Pageable pageable) {
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.PRODUCT_REQUESTS,
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse countByCriteria(ProductRequestCriteria criteria) {
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("criteria", criteria);
        return httpUtility.sendSyncGetRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.PRODUCT_REQUESTS + "/count",
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse findOne(Long id) {
        return httpUtility.sendSyncGetRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.PRODUCT_REQUESTS + "/" + id,
                new HashMap<>(),
                GenericResponse.class
        );
    }

    public GenericResponse delete(Long id) {
        return httpUtility.sendSyncDeleteRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.PRODUCT_REQUESTS + "/" + id,
                GenericResponse.class
        );
    }
}