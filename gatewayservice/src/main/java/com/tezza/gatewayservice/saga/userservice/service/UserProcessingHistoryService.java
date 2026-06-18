package com.tezza.gatewayservice.saga.userservice.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.shared.constants.endpoints.UserServiceEndpoints;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class UserProcessingHistoryService {
    private static final Logger log = LoggerFactory.getLogger(UserProcessingHistoryService.class);

    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;

    public UserProcessingHistoryService(BaseUrl baseUrl, HttpUtility httpUtility) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
    }

    public GenericResponse get(String nationalId) {
        log.info("Getting user processing history for {}", nationalId);

        Map<String, Object> queryParams = Map.of("nationalId", nationalId);

        return httpUtility.sendSyncGetRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USER_PROCESSING_HISTORY,
                queryParams,
                GenericResponse.class
        );
    }
}
