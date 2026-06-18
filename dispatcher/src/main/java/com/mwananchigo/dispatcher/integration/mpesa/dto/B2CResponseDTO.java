package com.mwananchigo.dispatcher.integration.mpesa.dto;

import java.util.Date;

public class B2CResponseDTO {
    private boolean success;
    private String conversationId;
    private String originatorConversationId;
    private String responseCode;
    private String message;
    private String errorCode;
    private String status;
    private Date timestamp;
    private String responseBody;

    public B2CResponseDTO() {
    }

    public B2CResponseDTO(boolean success, String conversationId, String originatorConversationId, String responseCode, String message, String errorCode, String status, Date timestamp, String responseBody) {
        this.success = success;
        this.conversationId = conversationId;
        this.originatorConversationId = originatorConversationId;
        this.responseCode = responseCode;
        this.message = message;
        this.errorCode = errorCode;
        this.status = status;
        this.timestamp = timestamp;
        this.responseBody = responseBody;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getConversationId() {
        return conversationId;
    }

    public void setConversationId(String conversationId) {
        this.conversationId = conversationId;
    }

    public String getOriginatorConversationId() {
        return originatorConversationId;
    }

    public void setOriginatorConversationId(String originatorConversationId) {
        this.originatorConversationId = originatorConversationId;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    public String getResponseBody() {
        return responseBody;
    }

    public void setResponseBody(String responseBody) {
        this.responseBody = responseBody;
    }

    @Override
    public String toString() {
        return "{" +
                "success:" + success +
                ", conversationId:'" + conversationId + '\'' +
                ", originatorConversationId:'" + originatorConversationId + '\'' +
                ", responseCode:'" + responseCode + '\'' +
                ", message:'" + message + '\'' +
                ", errorCode:'" + errorCode + '\'' +
                ", status:'" + status + '\'' +
                ", timestamp:" + timestamp +
                ", responseBody:'" + responseBody + '\'' +
                '}';
    }
}
