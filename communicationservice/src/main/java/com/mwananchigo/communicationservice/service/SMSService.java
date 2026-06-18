package com.mwananchigo.communicationservice.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mwananchigo.communicationservice.dto.MessageDTO;
import com.mwananchigo.communicationservice.shared.constants.Constants;
import com.mwananchigo.communicationservice.shared.exceptions.BadRequestException;
import com.mwananchigo.communicationservice.integrations.vaspro.dto.SMSRequestDTO;
import com.mwananchigo.communicationservice.integrations.vaspro.dto.SMSResponseDTO;
import com.mwananchigo.communicationservice.integrations.network.RestClient;
import com.mwananchigo.communicationservice.integrations.vaspro.request.SMSRequestBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class SMSService {
    private final Logger log = LoggerFactory.getLogger(SMSService.class);

    @Value("${vas.pro.base.url}")
    private String baseUrl;

    private final RestClient restClient;
    private final MessageService messageService;
    private final ObjectMapper objectMapper;
    private final SMSRequestBuilder smsRequestBuilder;

    public SMSService(
            RestClient restClient,
            ObjectMapper objectMapper,
            MessageService messageService,
            SMSRequestBuilder smsRequestBuilder) {
        this.restClient = restClient;
        this.objectMapper = objectMapper;
        this.messageService = messageService;
        this.smsRequestBuilder = smsRequestBuilder;
    }

    public MessageDTO prepareSMSRequest(String phoneNumber, String message, LocalDateTime time)
            throws JsonProcessingException {
        log.debug("Preparing Message request for phone number: {} with message: {}", phoneNumber, message);

        validateRequest(phoneNumber, message);

        MessageDTO messageDTO = prepareMessage(phoneNumber, message, time);

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime scheduledTime = messageDTO.getScheduledTime();

        if (scheduledTime == null || !scheduledTime.isAfter(now)) {
            sendNetworkRequest(messageDTO);
        }

        return messageDTO;
    }

    public MessageDTO prepareMessage(String phoneNumber, String message, LocalDateTime time) throws JsonProcessingException {
        SMSRequestDTO requestBody = smsRequestBuilder.build(phoneNumber, message);
        String requestBodyString = objectMapper.writeValueAsString(requestBody);

        MessageDTO messageDTO = new MessageDTO();

        messageDTO.setPhoneNumber(phoneNumber);
        messageDTO.setMessage(message);
        messageDTO.setChannel(Constants.SMS_CHANNEL);
        messageDTO.setRequestPayload(requestBodyString);
        messageDTO.setStatus(Constants.PENDING);
        messageDTO.setRetryCount(0);
        messageDTO.setScheduledTime(time != null ? time : LocalDateTime.now());
        messageDTO = messageService.save(messageDTO);

        return messageDTO;
    }

    public void validateRequest(String phoneNumber, String message) {
        if (phoneNumber == null || phoneNumber.isEmpty()) {
            throw new BadRequestException("Phone number cannot be null or empty");
        }
        if (message == null || message.isEmpty()) {
            throw new BadRequestException("Message cannot be null or empty");
        }
    }

    public void sendNetworkRequest(MessageDTO messageDTO) {
        log.info("Sending Message request to: {}", messageDTO.getPhoneNumber());

        SMSRequestDTO smsRequestDTO;

        try {
            smsRequestDTO = objectMapper.readValue(messageDTO.getRequestPayload(), SMSRequestDTO.class);
        } catch (Exception e) {
            log.error("Error parsing SMSRequestDTO: {}", e.getMessage());
            throw new IllegalArgumentException("Error parsing request body.");
        }

        if(baseUrl == null || baseUrl.isEmpty()) {
            log.error("Base URL for VAS Pro is not configured.");
            throw new IllegalStateException("Base URL for VAS Pro is not configured.");
        }

        ResponseEntity<?> response = restClient.sendRequest(smsRequestDTO, baseUrl + Constants.SMS_ENDPOINT);
        log.debug("Received response from Dynamics: {}", response);
        processResponse(response, messageDTO);
    }

    public void processResponse(ResponseEntity<?> response, MessageDTO messageDTO) {
        SMSResponseDTO responseBody;
        try {
            responseBody = objectMapper.readValue(response.getBody().toString(), SMSResponseDTO.class);
        } catch (Exception e) {
            log.error("Error parsing SMSResponseDTO: {}", e.getMessage());
            throw new IllegalArgumentException("Error parsing request body.");
        }

        messageDTO.setResponsePayload(response.getBody().toString());

        if (responseBody != null
                && responseBody.getData() != null
                && responseBody.getData().getData() != null
                && responseBody.getData().getData().getSms_data() != null
                && responseBody.getData().getData().getSms_data().getCorrelators() != null) {
            messageDTO.setRequestId(responseBody.getData().getData().getSms_data().getCorrelators());
        }

        if (response == null || response.getBody() == null || !response.getStatusCode().is2xxSuccessful()) {
            messageDTO.setStatus(Constants.FAILED);
            throw new RuntimeException("An error occurred when processing the request.");
        } else {
            messageDTO.setStatus(Constants.PROCESSING);
        }

        messageService.update(messageDTO.getId(), messageDTO);
    }
}
