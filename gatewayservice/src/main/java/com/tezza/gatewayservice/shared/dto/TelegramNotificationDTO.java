package com.tezza.gatewayservice.shared.dto;

import java.io.Serializable;
import java.time.LocalDateTime;

public class TelegramNotificationDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String message;
    private LocalDateTime scheduledAt;

    public TelegramNotificationDTO() {
        //
    }

    public TelegramNotificationDTO(String message, LocalDateTime scheduledAt) {
        this.message = message;
        this.scheduledAt = scheduledAt;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getScheduledAt() {
        return scheduledAt;
    }

    public void setScheduledAt(LocalDateTime scheduledAt) {
        this.scheduledAt = scheduledAt;
    }
}
