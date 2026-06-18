package com.tezza.gatewayservice.saga.ussdservice.dto;

public class UssdMainRequestDto {
    private String tokenKey;
    private String msisdn;
    private String sessionID;
    private String expiryPeriod;
    private String input;
    private String accessPoint;

    public UssdMainRequestDto(String tokenKey, String msisdn, String sessionID,
                              String expiryPeriod, String input, String accessPoint) {
        this.tokenKey = tokenKey;
        this.msisdn = msisdn;
        this.sessionID = sessionID;
        this.expiryPeriod = expiryPeriod;
        this.input = input;
        this.accessPoint = accessPoint;
    }

    public String getTokenKey() {
        return tokenKey;
    }

    public void setTokenKey(String tokenKey) {
        this.tokenKey = tokenKey;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getSessionID() {
        return sessionID;
    }

    public void setSessionID(String sessionID) {
        this.sessionID = sessionID;
    }

    public String getExpiryPeriod() {
        return expiryPeriod;
    }

    public void setExpiryPeriod(String expiryPeriod) {
        this.expiryPeriod = expiryPeriod;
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
}
