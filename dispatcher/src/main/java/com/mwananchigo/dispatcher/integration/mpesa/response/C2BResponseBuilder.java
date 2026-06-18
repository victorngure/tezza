package com.mwananchigo.dispatcher.integration.mpesa.response;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mwananchigo.dispatcher.integration.mpesa.dto.C2BResponseDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class C2BResponseBuilder {
    private final Logger log = LoggerFactory.getLogger(C2BResponseBuilder.class);

    private final ObjectMapper objectMapper;

    public C2BResponseBuilder(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public C2BResponseDTO parse(ResponseEntity<?> response) {
        log.info("Processing M-Pesa C2B transaction response");

        if (!response.getStatusCode().is2xxSuccessful()) {
            log.error("HTTP error from M-Pesa: Status {}, Body: {}", response.getStatusCode(), response.getBody());

            return new C2BResponseDTO(
                    null,
                    null,
                    String.valueOf(response.getStatusCode().value()),
                    "HTTP error occurred: " + response.getStatusCode(),
                    response.getBody() != null ? response.getBody().toString() : null
            );
        }

        try {
            Object body = response.getBody();
            C2BResponseDTO transactionResponse;
            if (body instanceof String) {
                transactionResponse = objectMapper.readValue((String) body, C2BResponseDTO.class);
            } else {
                transactionResponse = objectMapper.convertValue(body, C2BResponseDTO.class);
            }
            return transactionResponse;
        } catch (Exception e) {
            log.error("Failed to parse C2B response: {}", e.getMessage(), e);
            return new C2BResponseDTO(
                    null,
                    null,
                    "500",
                    "Failed to parse C2B response: " + e.getMessage(),
                    response.getBody() != null ? response.getBody().toString() : null
            );
        }
    }
}
