package com.tezza.gatewayservice.saga.communicationservice.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.communicationservice.dto.FcmNotificationRequestDTO;
import com.tezza.gatewayservice.shared.constants.endpoints.CommunicationServiceEndpoints;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class FirebaseNotificationService {
    private static final Logger log = LoggerFactory.getLogger(FirebaseNotificationService.class);

    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;

    public FirebaseNotificationService(BaseUrl baseUrl, HttpUtility httpUtility) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
    }

    public GenericResponse sendNotification(FcmNotificationRequestDTO request) {
        log.info("Sending FCM notification for token: {}", request.getFcmToken());
        return httpUtility.sendSyncPostRequest(
                baseUrl.communicationServiceBaseUrl() + CommunicationServiceEndpoints.FCM_NOTIFICATIONS,
                request,
                GenericResponse.class
        );
    }
}
