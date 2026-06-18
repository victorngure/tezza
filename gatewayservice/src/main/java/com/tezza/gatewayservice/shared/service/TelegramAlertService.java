package com.tezza.gatewayservice.shared.service;

import com.tezza.gatewayservice.saga.gatewayservice.model.MakerCheckerRequest;
import com.tezza.gatewayservice.shared.constants.Constants;
import com.tezza.gatewayservice.shared.dto.TelegramNotificationDTO;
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
    private static final int BODY_PREVIEW_LIMIT = 180;

    private final RabbitTemplate rabbitTemplate;

    public TelegramAlertService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishMakerCheckerCreated(MakerCheckerRequest request) {
        String message = "ℹ\uFE0F Maker Checker Request Created\n\n"
                + "Operation: " + safe(request != null ? request.getOperationKey() : null) + "\n"
                + "Created By: " + safe(request != null ? request.getRequesterName() : null) + "\n"
                + "Time: " + LocalDateTime.now().format(TIME_FORMAT);

        publish(message);
    }

    public void publishMakerCheckerApproved(MakerCheckerRequest request, String approverName, String remarks) {
        String message = "✅ Maker Checker Request Approved\n\n"
                + "Operation: " + safe(request != null ? request.getOperationKey() : null) + "\n"
                + "Maker: " + safe(request != null ? request.getRequesterName() : null) + "\n"
                + "Approver: " + safe(approverName) + "\n"
                + "Status: " + safe(request != null ? request.getStatus() : null) + "\n"
                + "Level: " + safe(request != null && request.getLevelOrder() != null ? String.valueOf(request.getLevelOrder()) : null) + "\n"
                + "Remarks: " + safe(remarks) + "\n"
                + "Time: " + LocalDateTime.now().format(TIME_FORMAT);

        publish(message);
    }

    public void publishMakerCheckerRejected(MakerCheckerRequest request, String approverName, String remarks) {
        String message = "❌ Maker Checker Request Rejected\n\n"
                + "Operation: " + safe(request != null ? request.getOperationKey() : null) + "\n"
                + "Maker: " + safe(request != null ? request.getRequesterName() : null) + "\n"
                + "Approver: " + safe(approverName) + "\n"
                + "Status: " + safe(request != null ? request.getStatus() : null) + "\n"
                + "Remarks: " + safe(remarks) + "\n"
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

    private String safe(Object value) {
        if (value == null) {
            return "N/A";
        }
        String text = String.valueOf(value).trim();
        return text.isEmpty() ? "N/A" : text;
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
}
