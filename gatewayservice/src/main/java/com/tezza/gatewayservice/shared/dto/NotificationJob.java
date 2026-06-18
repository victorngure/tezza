package com.tezza.gatewayservice.shared.dto;

import java.io.Serializable;
import java.time.LocalDateTime;

public class NotificationJob implements Serializable {
    public static final long serialVersionUID = 1L;

    private String message;
    private String phoneNumber;
    private String fcmToken;
    private LocalDateTime scheduledAt;

    public NotificationJob() {
    }

    public NotificationJob(String message, String phoneNumber, String fcmToken, LocalDateTime scheduledAt) {
        this.message = message;
        this.phoneNumber = phoneNumber;
        this.fcmToken = fcmToken;
        this.scheduledAt = scheduledAt;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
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

    public LocalDateTime getScheduledAt() {
        return scheduledAt;
    }

    public void setScheduledAt(LocalDateTime scheduledAt) {
        this.scheduledAt = scheduledAt;
    }
}
