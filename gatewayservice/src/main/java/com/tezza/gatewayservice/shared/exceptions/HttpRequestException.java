package com.tezza.gatewayservice.shared.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class HttpRequestException extends RuntimeException {
    private final HttpStatus status;
    private final String rawBody;

    public HttpRequestException(HttpStatus status, String rawBody) {
        super(rawBody);
        this.status = status;
        this.rawBody = rawBody;
    }

    public HttpStatus getStatus() { return status; }
    public String getRawBody() { return rawBody; }
}


