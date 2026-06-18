package com.tezza.gatewayservice.saga.gatewayservice.dto;

public class InitResponseDTO {
    private String deviceId;
    private String clientId;
    private String clientToken;
    private String deviceOwner;
    private String status;

    public InitResponseDTO() {
        //
    }

    public InitResponseDTO(String deviceId, String clientId, String clientToken, String deviceOwner, String status) {
        this.deviceId = deviceId;
        this.clientId = clientId;
        this.clientToken = clientToken;
        this.deviceOwner = deviceOwner;
        this.status = status;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getClientToken() {
        return clientToken;
    }

    public void setClientToken(String clientToken) {
        this.clientToken = clientToken;
    }

    public String getDeviceOwner() {
        return deviceOwner;
    }

    public void setDeviceOwner(String deviceOwner) {
        this.deviceOwner = deviceOwner;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
