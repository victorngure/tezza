package com.mwananchigo.communicationservice.dto;

import java.time.LocalDateTime;

public class FcmNotificationRequestDTO {
    private String phoneNumber;
    private String fcmToken;
    private String message;
    private LocalDateTime time;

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

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }
}
