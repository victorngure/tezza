package com.mwananchigo.communicationservice.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mwananchigo.communicationservice.dto.MessageDTO;
import com.mwananchigo.communicationservice.integrations.network.RestClient;
import com.mwananchigo.communicationservice.integrations.telegram.dto.TelegramRequestDTO;
import com.mwananchigo.communicationservice.integrations.telegram.dto.TelegramResponseDTO;
import com.mwananchigo.communicationservice.integrations.telegram.request.TelegramRequestBuilder;
import com.mwananchigo.communicationservice.integrations.vaspro.dto.SMSRequestDTO;
import com.mwananchigo.communicationservice.integrations.vaspro.dto.SMSResponseDTO;
import com.mwananchigo.communicationservice.shared.constants.Constants;
import com.mwananchigo.communicationservice.shared.exceptions.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TelegramService {
    private final Logger log = LoggerFactory.getLogger(SMSService.class);

    @Value("${telegram.base.url}")
    private String baseUrl;

    @Value("${telegram.bot.token}")
    private String botToken;

    @Value("${telegram.group.id}")
    private String groupId;

    private final RestClient restClient;
    private final MessageService messageService;
    private final ObjectMapper objectMapper;
    private final TelegramRequestBuilder telegramRequestBuilder;

    public TelegramService(
            RestClient restClient,
            ObjectMapper objectMapper,
            MessageService messageService,
            TelegramRequestBuilder telegramRequestBuilder) {
        this.restClient = restClient;
        this.objectMapper = objectMapper;
        this.messageService = messageService;
        this.telegramRequestBuilder = telegramRequestBuilder;
    }

    public MessageDTO prepareMessage(String message, LocalDateTime time)
            throws JsonProcessingException {
        if (message == null || message.isEmpty()) {
            throw new BadRequestException("Message cannot be null or empty");
        }

        log.info("Preparing Message request with message: {}", message);

        TelegramRequestDTO requestBody = telegramRequestBuilder.build(message);
        String requestBodyString = objectMapper.writeValueAsString(requestBody);

        MessageDTO messageDTO = new MessageDTO();
        messageDTO.setPhoneNumber(groupId);
        messageDTO.setMessage(message);
        messageDTO.setChannel(Constants.TELEGRAM_CHANNEL);
        messageDTO.setRequestPayload(requestBodyString);
        messageDTO.setStatus(Constants.PENDING);
        messageDTO.setRetryCount(0);
        messageDTO.setScheduledTime(time != null ? time : LocalDateTime.now());

        messageDTO = messageService.save(messageDTO);

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime scheduledTime = messageDTO.getScheduledTime();

        if (scheduledTime == null || !scheduledTime.isAfter(now)) {
            sendNetworkRequest(messageDTO);
        }

        return messageDTO;
    }

    public void sendNetworkRequest(MessageDTO messageDTO) {
        log.info("Sending Message request to: {}", messageDTO.getPhoneNumber());

        TelegramRequestDTO requestDTO;

        try {
            requestDTO = objectMapper.readValue(messageDTO.getRequestPayload(), TelegramRequestDTO.class);
        } catch (Exception e) {
            log.error("Error parsing SMSRequestDTO: {}", e.getMessage());
            throw new IllegalArgumentException("Error parsing request body.");
        }

        if(baseUrl == null || baseUrl.isEmpty()) {
            log.error("Base URL for VAS Pro is not configured.");
            throw new IllegalStateException("Base URL for VAS Pro is not configured.");
        }

        ResponseEntity<?> response = restClient.sendRequest(requestDTO, baseUrl + botToken + Constants.TELEGRAM_ENDPOINT);
        log.debug("Received response from Dynamics: {}", response);
        processResponse(response, messageDTO);
    }

    public void processResponse(ResponseEntity<?> response, MessageDTO messageDTO) {
        TelegramResponseDTO responseBody;
        try {
            responseBody = objectMapper.readValue(response.getBody().toString(), TelegramResponseDTO.class);
        } catch (Exception e) {
            log.error("Error parsing SMSResponseDTO: {}", e.getMessage());
            throw new IllegalArgumentException("Error parsing request body.");
        }

        messageDTO.setResponsePayload(response.getBody().toString());

        if (responseBody != null
                && responseBody.getResult() != null
                && responseBody.getResult().getMessageId() != null) {
            messageDTO.setRequestId(responseBody.getResult().getMessageId().toString());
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
