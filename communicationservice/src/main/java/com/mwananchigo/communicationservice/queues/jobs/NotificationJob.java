package com.mwananchigo.communicationservice.queues.jobs;

import java.time.LocalDateTime;

public class NotificationJob implements java.io.Serializable {
    public static final long serialVersionUID = 1L;

    String message;
    String phoneNumber;
    String fcmToken;
    LocalDateTime scheduledAt;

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
