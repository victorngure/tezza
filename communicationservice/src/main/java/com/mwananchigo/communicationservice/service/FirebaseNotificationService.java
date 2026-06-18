package com.mwananchigo.communicationservice.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.auth.oauth2.AccessToken;
import com.google.auth.oauth2.GoogleCredentials;
import com.mwananchigo.communicationservice.dto.FcmNotificationRequestDTO;
import com.mwananchigo.communicationservice.dto.MessageDTO;
import com.mwananchigo.communicationservice.integrations.network.RestClient;
import com.mwananchigo.communicationservice.shared.constants.Constants;
import com.mwananchigo.communicationservice.shared.exceptions.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import static com.mwananchigo.communicationservice.shared.constants.Constants.FIREBASE_BASE_URL;

@Service
public class FirebaseNotificationService {
    private static final Logger log = LoggerFactory.getLogger(FirebaseNotificationService.class);

    @Value("${firebase.project.id}")
    private String projectId;

    @Value("${firebase.service.account.path}")
    private String serviceAccountPath;

    @Value("${firebase.notification.title}")
    private String notificationTitle;

    private final RestClient restClient;
    private final MessageService messageService;
    private final ObjectMapper objectMapper;

    public FirebaseNotificationService(RestClient restClient, MessageService messageService, ObjectMapper objectMapper) {
        this.restClient = restClient;
        this.messageService = messageService;
        this.objectMapper = objectMapper;
    }

    public void handleNotificationFromQueue(String phoneNumber, String fcmToken, String message, LocalDateTime scheduledTime) {
        FcmNotificationRequestDTO request = prepareRequest(phoneNumber, fcmToken, message, scheduledTime);
        sendNotification(request);
    }

    public MessageDTO sendNotification(FcmNotificationRequestDTO request) {
        log.info("Received FcmNotificationRequestDTO {}", request);

        validateRequest(request);

        MessageDTO messageDTO = prepareMessage(request);

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime scheduledTime = request.getTime();

        if (scheduledTime == null || !scheduledTime.isAfter(now)) {
            sendNetworkRequest(request, messageDTO);
        }

        return messageService.findOne(messageDTO.getId());
    }

    private void sendNetworkRequest(FcmNotificationRequestDTO request,  MessageDTO messageDTO) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(generateBearerToken());

        ResponseEntity<?> response = restClient.sendRequest(buildFcmRequest(request), buildFirebaseUrl(), headers);
        processResponse(response, messageDTO);
    }

    private FcmNotificationRequestDTO prepareRequest(String phoneNumber, String fcmToken, String message, LocalDateTime time) {
        log.info("Preparing FCM notification request");

        FcmNotificationRequestDTO fcmNotificationRequestDTO = new FcmNotificationRequestDTO();
        fcmNotificationRequestDTO.setPhoneNumber(phoneNumber);
        fcmNotificationRequestDTO.setMessage(message);
        fcmNotificationRequestDTO.setFcmToken(fcmToken);
        fcmNotificationRequestDTO.setTime(time);

        return fcmNotificationRequestDTO;
    }

    private MessageDTO prepareMessage(FcmNotificationRequestDTO request) {
        log.info("Preparing message for fcm notification");

        try {
            MessageDTO messageDTO = new MessageDTO();
            messageDTO.setPhoneNumber(request.getPhoneNumber());
            messageDTO.setFcmToken(request.getFcmToken());
            messageDTO.setMessage(request.getMessage());
            messageDTO.setChannel(Constants.FCM_CHANNEL);
            messageDTO.setRequestPayload(objectMapper.writeValueAsString(buildFcmRequest(request)));
            messageDTO.setStatus(Constants.PENDING);
            messageDTO.setRetryCount(0);
            messageDTO.setScheduledTime(request.getTime() != null ? request.getTime() : LocalDateTime.now());

            return messageService.save(messageDTO);
        } catch (Exception e) {
            throw new RuntimeException("Failed to prepare FCM notification request", e);
        }
    }

    private Map<String, Object> buildFcmRequest(FcmNotificationRequestDTO request) {
        log.info("Building FCM notification request");

        Map<String, Object> notification = new HashMap<>();
        notification.put("title", notificationTitle);
        notification.put("body", request.getMessage());

        Map<String, Object> message = new HashMap<>();
        message.put("token", request.getFcmToken());
        message.put("notification", notification);

        return Collections.singletonMap("message", message);
    }

    private String buildFirebaseUrl() {
        log.info("Building Firebase notification URL");

        if (projectId == null || projectId.isBlank()) {
            throw new BadRequestException("firebase.project.id is not configured");
        }
        return FIREBASE_BASE_URL + projectId + "/messages:send";
    }

    private String generateBearerToken() {
        log.info("Generating Bearer Token");

        if (serviceAccountPath == null || serviceAccountPath.isBlank()) {
            throw new BadRequestException("firebase.service.account.path is not configured");
        }

        try (FileInputStream serviceAccount = new FileInputStream(serviceAccountPath)) {
            GoogleCredentials credentials = GoogleCredentials.fromStream(serviceAccount)
                    .createScoped(Collections.singleton(Constants.FIREBASE_SCOPE));
            credentials.refreshIfExpired();
            AccessToken accessToken = credentials.getAccessToken();

            if (accessToken == null || accessToken.getTokenValue() == null || accessToken.getTokenValue().isBlank()) {
                throw new IllegalStateException("Failed to generate Firebase access token");
            }

            return accessToken.getTokenValue();
        } catch (IOException e) {
            throw new RuntimeException("Failed to generate Firebase access token", e);
        }
    }

    private void processResponse(ResponseEntity<?> response, MessageDTO messageDTO) {
        log.info("Received response for fcm notification");

        messageDTO.setResponsePayload(response != null && response.getBody() != null ? response.getBody().toString() : null);

        if (response == null || response.getBody() == null || !response.getStatusCode().is2xxSuccessful()) {
            messageDTO.setStatus(Constants.FAILED);
            messageService.update(messageDTO.getId(), messageDTO);
            throw new RuntimeException("An error occurred when processing the FCM request.");
        }

        try {
            JsonNode responseBody = objectMapper.readTree(response.getBody().toString());
            if (responseBody.hasNonNull("name")) {
                messageDTO.setRequestId(responseBody.get("name").asText());
            }
        } catch (Exception e) {
            log.warn("Failed to parse FCM response payload: {}", e.getMessage());
        }

        messageDTO.setStatus(Constants.DELIVERED);
        messageService.update(messageDTO.getId(), messageDTO);
    }

    private void validateRequest(FcmNotificationRequestDTO request) {
        log.info("Validating FCM notification request");

        if (request == null) {
            throw new BadRequestException("Request body cannot be null");
        }
        if (request.getFcmToken() == null || request.getFcmToken().isBlank()) {
            throw new BadRequestException("fcmToken cannot be null or empty");
        }
        if (request.getPhoneNumber() == null || request.getPhoneNumber().isBlank()) {
            throw new BadRequestException("phoneNumber cannot be null or empty");
        }
        if (request.getMessage() == null || request.getMessage().isBlank()) {
            throw new BadRequestException("message cannot be null or empty");
        }
    }
}
