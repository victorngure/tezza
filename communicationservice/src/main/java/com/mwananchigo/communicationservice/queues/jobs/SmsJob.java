package com.mwananchigo.communicationservice.queues.jobs;

import java.time.LocalDateTime;

public class SmsJob implements java.io.Serializable {
    public static final long serialVersionUID = 1L;

    String message;
    String phoneNumber;
    LocalDateTime scheduledAt;

    public SmsJob() {
    }

    public SmsJob(String message, String phoneNumber, String channel, LocalDateTime scheduledAt) {
        this.message = message;
        this.phoneNumber = phoneNumber;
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

    public LocalDateTime getScheduledAt() { return scheduledAt; }
    public void setScheduledAt(LocalDateTime scheduledAt) { this.scheduledAt = scheduledAt; }
}
