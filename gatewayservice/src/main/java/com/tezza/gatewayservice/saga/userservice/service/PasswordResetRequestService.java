package com.tezza.gatewayservice.saga.userservice.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.userservice.criteria.PasswordResetRequestCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.PasswordResetRequestDTO;
import com.tezza.gatewayservice.shared.constants.endpoints.UserServiceEndpoints;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

import static com.tezza.gatewayservice.shared.utils.RequestUtils.getStringObjectHashMap;

@Service
public class PasswordResetRequestService {
    private final HttpUtility httpUtility;
    private final BaseUrl baseUrl;

    public PasswordResetRequestService(HttpUtility httpUtility, BaseUrl baseUrl) {
        this.httpUtility = httpUtility;
        this.baseUrl = baseUrl;
    }

    public GenericResponse save(PasswordResetRequestDTO request) {
        return httpUtility.sendSyncPostRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.PASSWORD_RESET_REQUESTS, request, GenericResponse.class);
    }

    public GenericResponse update(Long id, PasswordResetRequestDTO request) {
        return httpUtility.sendSyncPutRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.PASSWORD_RESET_REQUESTS + "/" + id, request, GenericResponse.class);
    }

    public GenericResponse findByCriteria(PasswordResetRequestCriteria criteria, Pageable pageable) {
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.PASSWORD_RESET_REQUESTS, queryParams, GenericResponse.class);
    }

    public GenericResponse countByCriteria(PasswordResetRequestCriteria criteria) {
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("criteria", criteria);
        return httpUtility.sendSyncGetRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.PASSWORD_RESET_REQUESTS + "/count", queryParams, GenericResponse.class);
    }

    public GenericResponse findOne(Long id) {
        return httpUtility.sendSyncGetRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.PASSWORD_RESET_REQUESTS + "/" + id, new HashMap<>(), GenericResponse.class);
    }

    public GenericResponse delete(Long id) {
        return httpUtility.sendSyncDeleteRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.PASSWORD_RESET_REQUESTS + "/" + id, GenericResponse.class);
    }
}
