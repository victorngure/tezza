package com.tezza.gatewayservice.shared.exceptions;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(HttpRequestException.class)
    public ResponseEntity<JsonNode> handleHttpRequestException(HttpRequestException ex) {
        log.error("HttpRequestException: status={}, body={}", ex.getStatus(), ex.getRawBody());

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode json = mapper.readTree(ex.getRawBody());
            return ResponseEntity.status(ex.getStatus())
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(json);
        } catch (Exception parseEx) {
            return ResponseEntity.status(ex.getStatus())
                    .body(new ObjectMapper().createObjectNode()
                            .put("responseCode", ex.getStatus().value())
                            .put("status", "error")
                            .put("message", ex.getRawBody())
                    );
        }
    }

    @ExceptionHandler(ForbiddenRequestException.class)
    public ResponseEntity<JsonNode> handleForbiddenException(ForbiddenRequestException ex) {
        log.warn("Forbidden request: {}", ex.getMessage());

        ObjectMapper mapper = new ObjectMapper();
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .contentType(MediaType.APPLICATION_JSON)
                .body(mapper.createObjectNode()
                        .put("responseCode", 403)
                        .put("status", "error")
                        .put("message", ex.getMessage())
                );
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<JsonNode> handleGeneralException(Exception ex) {
        log.error("Unexpected exception caught: {}", ex.getMessage(), ex);

        ObjectMapper mapper = new ObjectMapper();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .contentType(MediaType.APPLICATION_JSON)
                .body(mapper.createObjectNode()
                        .put("responseCode", 500)
                        .put("status", "error")
                        .put("message", ex.getMessage())
                );
    }
}
