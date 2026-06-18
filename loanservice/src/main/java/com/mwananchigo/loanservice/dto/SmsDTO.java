package com.mwananchigo.loanservice.dto;

import java.time.LocalDateTime;

public class SmsDTO implements java.io.Serializable {
    public static final long serialVersionUID = 1L;

    String message;
    String phoneNumber;
    LocalDateTime scheduledAt;

    public SmsDTO() {
    }

    public SmsDTO(String message, String phoneNumber, LocalDateTime scheduledAt) {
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
