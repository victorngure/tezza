package com.tezza.gatewayservice.saga.userservice.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.userservice.criteria.SecurityQuestionCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.SecurityQuestionDTO;
import com.tezza.gatewayservice.shared.constants.endpoints.UserServiceEndpoints;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

import static com.tezza.gatewayservice.shared.utils.RequestUtils.getStringObjectHashMap;

@Service
public class SecurityQuestionService {
    private final HttpUtility httpUtility;
    private final BaseUrl baseUrl;

    public SecurityQuestionService(HttpUtility httpUtility, BaseUrl baseUrl) {
        this.httpUtility = httpUtility;
        this.baseUrl = baseUrl;
    }

    public GenericResponse save(SecurityQuestionDTO request) {
        return httpUtility.sendSyncPostRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.SECURITY_QUESTIONS, request, GenericResponse.class);
    }

    public GenericResponse update(Long id, SecurityQuestionDTO request) {
        return httpUtility.sendSyncPutRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.SECURITY_QUESTIONS + "/" + id, request, GenericResponse.class);
    }

    public GenericResponse findByCriteria(SecurityQuestionCriteria criteria, Pageable pageable) {
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.SECURITY_QUESTIONS, queryParams, GenericResponse.class);
    }

    public GenericResponse countByCriteria(SecurityQuestionCriteria criteria) {
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("criteria", criteria);
        return httpUtility.sendSyncGetRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.SECURITY_QUESTIONS + "/count", queryParams, GenericResponse.class);
    }

    public GenericResponse findOne(Long id) {
        return httpUtility.sendSyncGetRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.SECURITY_QUESTIONS + "/" + id, new HashMap<>(), GenericResponse.class);
    }

    public GenericResponse getSetupQuestions() {
        return httpUtility.sendSyncGetRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.SECURITY_QUESTIONS + "/setup", new HashMap<>(), GenericResponse.class);
    }

    public GenericResponse delete(Long id) {
        return httpUtility.sendSyncDeleteRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.SECURITY_QUESTIONS + "/" + id, GenericResponse.class);
    }
}
