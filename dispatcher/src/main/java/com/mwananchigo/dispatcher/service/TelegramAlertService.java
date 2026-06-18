package com.mwananchigo.dispatcher.service;

import com.mwananchigo.dispatcher.dto.TelegramNotificationDTO;
import com.mwananchigo.dispatcher.model.B2CTransaction;
import com.mwananchigo.dispatcher.shared.constants.Constants;
import com.mwananchigo.dispatcher.shared.util.StringMasker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

@Service
public class TelegramAlertService {
    private static final Logger log = LoggerFactory.getLogger(TelegramAlertService.class);
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final RabbitTemplate rabbitTemplate;

    public TelegramAlertService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishB2CCallbackFailed(String originatorConversationId, String errorMessage) {
        String message = "❌ Exception - Mpesa Callback Request Failed\n\n"
                + "Endpoint: /api/b2c-transactions/results\n"
                + "Reference: " + safe(originatorConversationId) + "\n"
                + "Error Message: " + truncate(errorMessage, 150) + "\n"
                + "Time: " + LocalDateTime.now().format(TIME_FORMAT);

        publish(message);
    }

    public void publishIntegrationError(String integration, String endpoint, String reference, String errorMessage) {
        String message = "❌ Exception - " + safe(integration) + " Request Failed\n\n"
                + "Endpoint: " + safe(endpoint) + "\n"
                + "Reference: " + safe(reference) + "\n"
                + "Error Message: " + truncate(errorMessage, 150) + "\n"
                + "Time: " + LocalDateTime.now().format(TIME_FORMAT);

        publish(message);
    }

    public void publishLoanDisbursementSuccessful(B2CTransaction transaction) {
        String message = "✅ Loan Disbursement Successful\n\n"
                + "Loan No: " + safe(transaction != null ? transaction.getBusinessReferenceNumber() : null) + "\n"
                + "Phone: " + safe(transaction != null ? StringMasker.mask(transaction.getMsisdn(), 6, 2) : null) + "\n"
                + "Amount: KES " + formatAmount(transaction != null ? transaction.getAmount() : null) + "\n"
                + "Time: " + formatTime(transaction != null ? transaction.getTransactionCompletedAt() : null);

        publish(message);
    }

    public void publishDuplicateDisbursementPrevented(String loanNumber, String msisdn, BigDecimal amount) {
        String message = "⚠\uFE0F Duplicate Loan Disbursement Prevented\n\n"
                + "Loan No: " + safe(loanNumber) + "\n"
                + "Phone: " + safe(maskPhone(msisdn)) + "\n"
                + "Amount: KES " + formatAmount(amount) + "\n"
                + "Time: " + LocalDateTime.now().format(TIME_FORMAT);

        publish(message);
    }

    public void publishFailedDisbursement(String loanNumber, BigDecimal amount, String reason) {
        String message = "⚠\uFE0F "+reason+"\n\n"
                + "Loan No: " + safe(loanNumber) + "\n"
                + "Amount: KES " + formatAmount(amount) + "\n"
                + "Time: " + LocalDateTime.now().format(TIME_FORMAT);

        publish(message);
    }

    public void publishLoanDisbursementProcessingFailed(String loanNumber, String msisdn, String errorMessage) {
        String message = "⚠\uFE0F Loan Disbursement Processing Failed\n\n"
                + "Loan No: " + safe(loanNumber) + "\n"
                + "Phone: " + safe(maskPhone(msisdn)) + "\n"
                + "Error Message: " + truncate(errorMessage, 150) + "\n"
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

    private String formatAmount(BigDecimal amount) {
        if (amount == null) {
            return "0";
        }
        DecimalFormat format = new DecimalFormat("#,##0.##");
        return format.format(amount);
    }

    private String formatTime(Date timestamp) {
        if (timestamp == null) {
            return LocalDateTime.now().format(TIME_FORMAT);
        }
        return timestamp.toInstant()
                .atZone(ZoneId.of("Africa/Nairobi"))
                .toLocalDateTime()
                .format(TIME_FORMAT);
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
        return value == null || value.trim().isEmpty() ? "N/A" : value;
    }

    private String maskPhone(String msisdn) {
        if (msisdn == null || msisdn.isBlank()) {
            return null;
        }
        return StringMasker.mask(msisdn, 6, 2);
    }
}
