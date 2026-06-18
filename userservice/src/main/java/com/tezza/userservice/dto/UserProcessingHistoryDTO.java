package com.tezza.userservice.dto;

import java.util.Date;

public class UserProcessingHistoryDTO {
    private Date createdAt;
    private String requestType;
    private String requestBody;
    private String responseBody;
    private String callbackBody;
    private String endpoint;
    private String status;

    public UserProcessingHistoryDTO() {
    }

    public UserProcessingHistoryDTO(Date createdAt, String requestType, String requestBody,
                                    String responseBody, String callbackBody, String status,
                                    String endpoint) {
        this.createdAt = createdAt;
        this.requestType = requestType;
        this.requestBody = requestBody;
        this.responseBody = responseBody;
        this.callbackBody = callbackBody;
        this.status = status;
        this.endpoint = endpoint;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public String getRequestType() {
        return requestType;
    }

    public void setRequestType(String requestType) {
        this.requestType = requestType;
    }

    public String getRequestBody() {
        return requestBody;
    }

    public void setRequestBody(String requestBody) {
        this.requestBody = requestBody;
    }

    public String getResponseBody() {
        return responseBody;
    }

    public void setResponseBody(String responseBody) {
        this.responseBody = responseBody;
    }

    public String getCallbackBody() {
        return callbackBody;
    }

    public void setCallbackBody(String callbackBody) {
        this.callbackBody = callbackBody;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }
}
