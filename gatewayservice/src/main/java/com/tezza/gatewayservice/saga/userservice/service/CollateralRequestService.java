package com.tezza.gatewayservice.saga.userservice.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.userservice.criteria.CollateralRequestCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.CollateralRequestDTO;
import com.tezza.gatewayservice.shared.constants.endpoints.UserServiceEndpoints;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

import static com.tezza.gatewayservice.shared.utils.RequestUtils.getStringObjectHashMap;

@Service
public class CollateralRequestService {
    private final HttpUtility httpUtility;
    private final BaseUrl baseUrl;

    public CollateralRequestService(HttpUtility httpUtility, BaseUrl baseUrl) {
        this.httpUtility = httpUtility;
        this.baseUrl = baseUrl;
    }

    public GenericResponse save(CollateralRequestDTO request) {
        return httpUtility.sendSyncPostRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.COLLATERAL_REQUEST,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse update(Long id, CollateralRequestDTO request) {
        return httpUtility.sendSyncPutRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.COLLATERAL_REQUEST + "/" + id,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse findByCriteria(CollateralRequestCriteria criteria, Pageable pageable) {
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.COLLATERAL_REQUEST,
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse countByCriteria(CollateralRequestCriteria criteria) {
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("criteria", criteria);
        return httpUtility.sendSyncGetRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.COLLATERAL_REQUEST + "/count",
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse findOne(Long id) {
        return httpUtility.sendSyncGetRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.COLLATERAL_REQUEST + "/" + id,
                new HashMap<>(),
                GenericResponse.class
        );
    }

    public GenericResponse delete(Long id) {
        return httpUtility.sendSyncDeleteRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.COLLATERAL_REQUEST + "/" + id,
                GenericResponse.class
        );
    }
}