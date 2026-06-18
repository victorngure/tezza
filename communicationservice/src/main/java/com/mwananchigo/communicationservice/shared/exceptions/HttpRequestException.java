package com.mwananchigo.communicationservice.shared.exceptions;

import org.springframework.http.HttpStatus;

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


