package com.tezza.gatewayservice.saga.userservice.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.userservice.criteria.UserSecurityQuestionCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.PasswordResetRequestDTO;
import com.tezza.gatewayservice.saga.userservice.dto.UserSecurityQuestionDTO;
import com.tezza.gatewayservice.saga.userservice.dto.UserSecurityQuestionValidationDTO;
import com.tezza.gatewayservice.shared.constants.endpoints.UserServiceEndpoints;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.tezza.gatewayservice.shared.utils.RequestUtils.getStringObjectHashMap;

@Service
public class UserSecurityQuestionService {
    private final HttpUtility httpUtility;
    private final BaseUrl baseUrl;
    private final ObjectMapper objectMapper;
    private final AuthService authService;

    public UserSecurityQuestionService(HttpUtility httpUtility,
                                       BaseUrl baseUrl,
                                       ObjectMapper objectMapper,
                                       AuthService authService) {
        this.httpUtility = httpUtility;
        this.baseUrl = baseUrl;
        this.objectMapper = objectMapper;
        this.authService = authService;
    }

    public GenericResponse save(List<UserSecurityQuestionDTO> request) {
        return httpUtility.sendSyncPostRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USER_SECURITY_QUESTIONS, request, GenericResponse.class);
    }

    public GenericResponse update(Long id, UserSecurityQuestionDTO request) {
        return httpUtility.sendSyncPutRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USER_SECURITY_QUESTIONS + "/" + id, request, GenericResponse.class);
    }

    public GenericResponse findByCriteria(UserSecurityQuestionCriteria criteria, Pageable pageable) {
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USER_SECURITY_QUESTIONS, queryParams, GenericResponse.class);
    }

    public GenericResponse countByCriteria(UserSecurityQuestionCriteria criteria) {
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("criteria", criteria);
        return httpUtility.sendSyncGetRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USER_SECURITY_QUESTIONS + "/count", queryParams, GenericResponse.class);
    }

    public GenericResponse findOne(Long id) {
        return httpUtility.sendSyncGetRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USER_SECURITY_QUESTIONS + "/" + id, new HashMap<>(), GenericResponse.class);
    }

    public GenericResponse findForPasswordReset(String username) {
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("username", username);
        return httpUtility.sendSyncGetRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USER_SECURITY_QUESTIONS + "/configured-for-reset",
                queryParams,
                GenericResponse.class
        );
    }

    public Object validateForPasswordReset(String username, List<UserSecurityQuestionValidationDTO> request) {
        String url = baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USER_SECURITY_QUESTIONS + "/validate-for-reset"
                + "?username=" + username;
        GenericResponse response = httpUtility.sendSyncPostRequest(url, request, GenericResponse.class);
        PasswordResetRequestDTO passwordResetRequestDTO = objectMapper.convertValue(response.getData(), PasswordResetRequestDTO.class);
        return authService.completeResetPassword(passwordResetRequestDTO);
    }

    public GenericResponse delete(Long id) {
        return httpUtility.sendSyncDeleteRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USER_SECURITY_QUESTIONS + "/" + id, GenericResponse.class);
    }
}
