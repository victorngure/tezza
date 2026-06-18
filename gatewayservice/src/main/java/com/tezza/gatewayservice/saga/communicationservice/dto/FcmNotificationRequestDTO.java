package com.tezza.gatewayservice.saga.communicationservice.dto;

public class FcmNotificationRequestDTO {
    private String phoneNumber;
    private String fcmToken;
    private String message;

    public FcmNotificationRequestDTO() {
        //
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getFcmToken() {
        return fcmToken;
    }

    public void setFcmToken(String fcmToken) {
        this.fcmToken = fcmToken;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
