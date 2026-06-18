package com.tezza.userservice.service;

import com.tezza.userservice.dto.TelegramNotificationDTO;
import com.tezza.userservice.dto.UserDTO;
import com.tezza.userservice.shared.constants.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class TelegramAlertService {
    private static final Logger log = LoggerFactory.getLogger(TelegramAlertService.class);
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private static final int ERROR_MAX_LENGTH = 150;

    private final RabbitTemplate rabbitTemplate;

    public TelegramAlertService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishDynamicsError(String endpoint, String reference, String errorMessage) {
        String message = "❌ Exception - Dynamics Nav Request Failed\n\n"
                + "Endpoint: " + safe(endpoint) + "\n"
                + "Reference: " + safe(reference) + "\n"
                + "Error Message: " + truncate(errorMessage, ERROR_MAX_LENGTH) + "\n"
                + "Time: " + LocalDateTime.now().format(TIME_FORMAT);

        publish(message);
    }

    public void publishCustomerActivated(UserDTO user) {
        String userType = capitalize(user.getUserType());

        String message = "✅ " + userType + " Account Activated\n\n"
                + "Name: " + safe(user != null ? user.getFullNames() : null) + "\n"
                + "Phone: " + safe(user != null ? user.getPhoneNumber() : null) + "\n"
                + "Time: " + LocalDateTime.now().format(TIME_FORMAT);

        publish(message);
    }

    public void publishAdminCreated(UserDTO user) {
        String message = "✅ Admin Account Created\n\n"
                + "Name: " + safe(user != null ? user.getFullNames() : null) + "\n"
                + "Phone: " + safe(user != null ? user.getPhoneNumber() : null) + "\n"
                + "Time: " + LocalDateTime.now().format(TIME_FORMAT);

        publish(message);
    }

    private void publish(String message) {
        try {
            TelegramNotificationDTO dto = new TelegramNotificationDTO(message, LocalDateTime.now());
            rabbitTemplate.convertAndSend(Constants.TELEGRAM_QUEUE, dto);
            log.info("Telegram alert published to queue: {}", Constants.TELEGRAM_QUEUE);
        } catch (Exception ex) {
            log.error("Failed to publish telegram alert: {}", ex.getMessage());
        }
    }

    private String truncate(String value, int limit) {
        if (value == null || value.isBlank()) {
            return "N/A";
        }
        String normalized = value.replaceAll("\\s+", " ").trim();
        if (normalized.length() <= limit) {
            return normalized;
        }
        return normalized.substring(0, Math.max(0, limit - 3)) + "...";
    }

    private String safe(String value) {
        return value == null || value.isBlank() ? "N/A" : value;
    }

    public static String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
}
