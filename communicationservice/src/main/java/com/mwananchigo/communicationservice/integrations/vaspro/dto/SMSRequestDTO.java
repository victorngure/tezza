package com.mwananchigo.communicationservice.integrations.vaspro.dto;

public class SMSRequestDTO {
    private String apiKey;
    private String shortCode;
    private String message;
    private String recipient;
    private String callbackURL;
    private Integer enqueue = 0;

    public SMSRequestDTO() {
    }

    public SMSRequestDTO(String apiKey, String shortCode, String message, String recipient, String callbackURL, Integer enqueue) {
        this.apiKey = apiKey;
        this.shortCode = shortCode;
        this.message = message;
        this.recipient = recipient;
        this.callbackURL = callbackURL;
        this.enqueue = enqueue;
    }

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public String getShortCode() {
        return shortCode;
    }

    public void setShortCode(String shortCode) {
        this.shortCode = shortCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public String getCallbackURL() {
        return callbackURL;
    }

    public void setCallbackURL(String callbackURL) {
        this.callbackURL = callbackURL;
    }

    public Integer getEnqueue() {
        return enqueue;
    }

    public void setEnqueue(Integer enqueue) {
        this.enqueue = enqueue;
    }

    @Override
    public String toString() {
        return "SMSRequestDTO{" +
                ", shortCode='" + shortCode + '\'' +
                ", message='" + message + '\'' +
                ", recipient='" + recipient + '\'' +
                ", callbackURL='" + callbackURL + '\'' +
                ", enqueue=" + enqueue +
                '}';
    }
}
