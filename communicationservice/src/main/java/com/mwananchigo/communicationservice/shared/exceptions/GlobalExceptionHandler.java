package com.mwananchigo.communicationservice.shared.exceptions;

import com.mwananchigo.communicationservice.shared.generic.GenericResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<?> handleBadRequest(BadRequestException ex) {
        log.error("Bad Request Exception: {}", ex.getMessage());

        return ResponseEntity.badRequest()
                .body(GenericResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage(), null));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGeneralException(Exception ex) {
        log.error("An error occurred: {}", ex.getMessage(), ex);

        return ResponseEntity.internalServerError()
                .body(GenericResponse.error(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage(), null));
    }
}