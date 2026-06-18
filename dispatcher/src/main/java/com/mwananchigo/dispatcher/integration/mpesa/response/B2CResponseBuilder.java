package com.mwananchigo.dispatcher.integration.mpesa.response;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mwananchigo.dispatcher.integration.mpesa.dto.B2CResponseDTO;
import com.mwananchigo.dispatcher.integration.mpesa.dto.B2CErrorResponseDTO;
import com.mwananchigo.dispatcher.integration.mpesa.dto.B2CSuccessResponseDTO;
import com.mwananchigo.dispatcher.shared.constants.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class B2CResponseBuilder {
    private final Logger log = LoggerFactory.getLogger(B2CResponseBuilder.class);

    private final ObjectMapper objectMapper;

    public B2CResponseBuilder(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public B2CResponseDTO parse(ResponseEntity<?> response) {
        log.info("Processing M-Pesa B2C transaction response");

        if (!response.getStatusCode().is2xxSuccessful()) {
            log.error("HTTP error from M-Pesa: Status {}, Body: {}", response.getStatusCode(), response.getBody());
            return buildErrorResponse(
                    String.valueOf(response.getStatusCode().value()),
                    "HTTP error occurred: " + response.getStatusCode(),
                    null,
                    Constants.FAILED,
                    response.getBody().toString()
            );
        }

        try {
            log.info("Processing successful HTTP response from M-Pesa");

            Object body = response.getBody();

            if (body == null) {
                log.error("Received null response body from M-Pesa");
                return buildErrorResponse(null, "Response body is null", null, Constants.FAILED, null);
            }

            JsonNode jsonNode;

            if (body instanceof String) {
                jsonNode = objectMapper.readTree((String) body);
            } else {
                jsonNode = objectMapper.valueToTree(body);
            }

            if (jsonNode.has("errorCode")) {
                return buildMpesaErrorResponse(jsonNode);
            }

            return buildSuccessResponse(jsonNode);

        } catch (Exception e) {
            log.error("Error parsing M-Pesa response: {}", e.getMessage(), e);
            return buildErrorResponse(null, "Failed to parse M-Pesa response: " + e.getMessage(), null, Constants.FAILED, response.getBody().toString());
        }
    }

    private B2CResponseDTO buildErrorResponse(String responseCode, String message, String errorCode, String status, String responseBody) {
        return new B2CResponseDTO(
                false,
                null,
                null,
                responseCode,
                message,
                errorCode,
                status,
                new Date(),
                responseBody
        );
    }

    private B2CResponseDTO buildMpesaErrorResponse(JsonNode jsonNode) throws JsonProcessingException {
        log.info("Processing M-Pesa error response");

        B2CErrorResponseDTO errorResponse = objectMapper.treeToValue(jsonNode, B2CErrorResponseDTO.class);

        log.error("M-Pesa Error - Code: {}, Message: {}",
                errorResponse.getErrorCode(),
                errorResponse.getErrorMessage());

        return buildErrorResponse(
                null,
                errorResponse.getErrorMessage(),
                errorResponse.getErrorCode(),
                Constants.FAILED,
                errorResponse.toString()
        );
    }

    private B2CResponseDTO buildSuccessResponse(JsonNode jsonNode) throws JsonProcessingException {
        log.info("Processing M-Pesa success response");

        B2CSuccessResponseDTO successResponse = objectMapper.treeToValue(jsonNode, B2CSuccessResponseDTO.class);

        if (!"0".equals(successResponse.getResponseCode())) {
            log.warn("M-Pesa returned non-zero response code: {}", successResponse.getResponseCode());

            return buildErrorResponse(
                    successResponse.getResponseCode(),
                    successResponse.getResponseDescription(),
                    null,
                    Constants.FAILED,
                    successResponse.toString()
            );
        }

        log.info("B2C transaction accepted - ConversationID: {}, OriginatorConversationID: {}",
                successResponse.getConversationID(),
                successResponse.getOriginatorConversationID());

        return new B2CResponseDTO(
                true,
                successResponse.getConversationID(),
                successResponse.getOriginatorConversationID(),
                successResponse.getResponseCode(),
                successResponse.getResponseDescription(),
                null,
                Constants.PROCESSING,
                new Date(),
                successResponse.toString()
        );
    }
}
