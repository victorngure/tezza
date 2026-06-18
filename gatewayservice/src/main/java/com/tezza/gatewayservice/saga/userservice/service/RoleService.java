package com.tezza.gatewayservice.saga.userservice.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.userservice.controller.AuthController;
import com.tezza.gatewayservice.saga.userservice.criteria.RoleCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.RoleDTO;
import com.tezza.gatewayservice.shared.constants.endpoints.UserServiceEndpoints;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

import static com.tezza.gatewayservice.shared.utils.RequestUtils.getStringObjectHashMap;

@Service
public class RoleService {
    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    private final HttpUtility httpUtility;
    private final BaseUrl baseUrl;

    public RoleService(HttpUtility httpUtility, BaseUrl baseUrl) {
        this.httpUtility = httpUtility;
        this.baseUrl = baseUrl;
    }

    public GenericResponse save(@Valid RoleDTO request) {
        return httpUtility.sendSyncPostRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.ROLES, request, GenericResponse.class);
    }

    public GenericResponse update(Long id, @Valid RoleDTO request) {
        return httpUtility.sendSyncPutRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.ROLES + "/" + id, request, GenericResponse.class);
    }

    public GenericResponse findByCriteria(RoleCriteria criteria, Pageable pageable) {
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.ROLES, queryParams, GenericResponse.class);
    }

    public GenericResponse countByCriteria(RoleCriteria criteria) {
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("criteria", criteria);

        return httpUtility.sendSyncGetRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.ROLES + "/count", queryParams, GenericResponse.class);
    }

    public GenericResponse findOne(Long id) {
        return httpUtility.sendSyncGetRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.ROLES + "/" + id, new HashMap<>(), GenericResponse.class);
    }

    public GenericResponse delete(Long id) {
        return httpUtility.sendSyncDeleteRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.ROLES + "/" + id, GenericResponse.class);
    }
}
