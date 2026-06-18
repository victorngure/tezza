package com.tezza.gatewayservice.saga.ussdservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class USSDDTO {

    @JsonProperty("sessionID")
    public String sessionId;

    @JsonProperty("expiryPeriod")
    public String expiryPeriod;

    @JsonProperty("MSISDN")
    public String msisdn;

    @JsonProperty("input")
    public String input;

    @JsonProperty("accessPoint")
    public String accessPoint;

    @JsonProperty("token")
    public String token;

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getExpiryPeriod() {
        return expiryPeriod;
    }

    public void setExpiryPeriod(String expiryPeriod) {
        this.expiryPeriod = expiryPeriod;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getInput() {
        return input;
    }

    public void setInput(String input) {
        this.input = input;
    }

    public String getAccessPoint() {
        return accessPoint;
    }

    public void setAccessPoint(String accessPoint) {
        this.accessPoint = accessPoint;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    @Override
    public String toString() {
        return "USSDDTO{" +
                "sessionId='" + sessionId + '\'' +
                ", expiryPeriod='" + expiryPeriod + '\'' +
                ", msisdn='" + msisdn + '\'' +
                ", input='" + input + '\'' +
                ", accessPoint='" + accessPoint + '\'' +
                ", token='" + token + '\'' +
                '}';
    }
}