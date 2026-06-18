package com.mwananchigo.communicationservice.queues.jobs;

import java.time.LocalDateTime;

public class TelegramJob implements java.io.Serializable {
    public static final long serialVersionUID = 1L;

    String message;
    LocalDateTime scheduledAt;

    public TelegramJob() {
    }

    public TelegramJob(String message, LocalDateTime scheduledAt) {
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
