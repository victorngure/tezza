package com.mwananchigo.loanservice.dynamics.aspect;

import com.mwananchigo.loanservice.dto.TelegramNotificationDTO;
import com.mwananchigo.loanservice.shared.constants.Constants;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Aspect
@Component
public class DynamicsErrorPublisherAspect {
    private static final Logger log = LoggerFactory.getLogger(DynamicsErrorPublisherAspect.class);
    private static final Pattern FAULTSTRING_PATTERN = Pattern.compile(
            "<(?:\\w+:)?faultstring(?:\\s+[^>]*)?>(.*?)</(?:\\w+:)?faultstring>",
            Pattern.CASE_INSENSITIVE | Pattern.DOTALL
    );
    private static final DateTimeFormatter TELEGRAM_TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final RabbitTemplate rabbitTemplate;

    public DynamicsErrorPublisherAspect(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Around("execution(* com.mwananchigo.loanservice.dynamics.network.DynamicsRestClient.sendRequest(..))")
    public Object publishDynamicsError(ProceedingJoinPoint joinPoint) throws Throwable {
        log.info("Observing dynamics request for method: {}", joinPoint.getSignature().toShortString());

        String requestPayload = joinPoint.getArgs().length > 0 ? toStringSafe(joinPoint.getArgs()[0]) : null;
        String requestType = joinPoint.getArgs().length > 1 ? toStringSafe(joinPoint.getArgs()[1]) : "N/A";
        String reference = extractReferenceFromPayload(requestPayload);

        try {
            Object result = joinPoint.proceed();

            if (isFailureResponse(result)) {
                String errorMessage = buildFailureMessage(result);
                publishTelegramNotification(
                        requestType,
                        reference,
                        errorMessage
                );
            }

            return result;
        } catch (Throwable throwable) {
            publishTelegramNotification(
                    requestType,
                    reference,
                    throwable.getMessage()
            );
            throw throwable;
        }
    }

    private void publishTelegramNotification(
            String requestType,
            String reference,
            String errorMessage
    ) {
        try {
            log.info("Publishing dynamics error notification to telegram queue for requestType={}",
                    requestType);

            String message = buildTelegramMessage(
                    requestType,
                    reference,
                    errorMessage
            );

            TelegramNotificationDTO telegramNotificationDTO =
                    new TelegramNotificationDTO(message, LocalDateTime.now());
            rabbitTemplate.convertAndSend(Constants.TELEGRAM_QUEUE, telegramNotificationDTO);

            log.info("Dynamics error notification published to telegram queue for requestType={}, reference={}",
                    requestType, reference);
        } catch (Exception ex) {
            log.error("Failed to publish dynamics error telegram notification: {}", ex.getMessage());
        }
    }

    private String buildTelegramMessage(
            String requestType,
            String reference,
            String errorMessage
    ) {
        return "❌ Exception - Dynamics Nav Request Failed\n\n"
                + "Endpoint: " + safe(requestType) + "\n"
                + "Reference: " + safe(reference) + "\n"
                + "Error Message: " + formatErrorMessage(errorMessage) + "\n"
                + "Time: " + LocalDateTime.now().format(TELEGRAM_TIME_FORMAT);
    }

    private String safe(String value) {
        return value == null || value.trim().isEmpty() ? "N/A" : value;
    }

    private String toStringSafe(Object value) {
        return value == null ? null : String.valueOf(value);
    }

    private boolean isFailureResponse(Object result) {
        if (result == null) {
            return true;
        }
        if (!(result instanceof ResponseEntity<?> responseEntity)) {
            return false;
        }
        return responseEntity.getBody() == null || !responseEntity.getStatusCode().is2xxSuccessful();
    }

    private String buildFailureMessage(Object result) {
        if (result == null) {
            return "Dynamics request returned null response.";
        }
        if (!(result instanceof ResponseEntity<?> responseEntity)) {
            return "Dynamics request failed.";
        }

        if (responseEntity.getBody() == null) {
            return "Dynamics request returned response with empty body.";
        }

        return "Dynamics request failed with status "
                + responseEntity.getStatusCode()
                + ": "
                + responseEntity.getBody();
    }

    private String extractReferenceFromPayload(String payload) {
        if (payload == null || payload.isBlank()) {
            return "N/A";
        }

        String[] tagNames = {
                "loanNumber",
                "loanNo",
                "loanRef",
                "loanApplicationReference",
                "memberNo"
        };

        for (String tagName : tagNames) {
            String value = extractTagValue(payload, tagName);
            if (!"N/A".equals(value)) {
                return value;
            }
        }

        return "N/A";
    }

    private String extractTagValue(String payload, String localTagName) {
        Pattern pattern = Pattern.compile(
                "<(?:\\w+:)?" + Pattern.quote(localTagName) + ">(.*?)</(?:\\w+:)?" + Pattern.quote(localTagName) + ">"
        );
        Matcher matcher = pattern.matcher(payload);
        if (!matcher.find()) {
            return "N/A";
        }
        return safe(matcher.group(1));
    }

    private String formatErrorMessage(String errorMessage) {
        if (errorMessage == null || errorMessage.isBlank()) {
            return "N/A";
        }

        String faultString = extractFaultString(errorMessage);
        if (!"N/A".equals(faultString)) {
            return truncateTo150(faultString);
        }

        return truncateTo150(errorMessage);
    }

    private String extractFaultString(String value) {
        Matcher matcher = FAULTSTRING_PATTERN.matcher(value);
        if (!matcher.find()) {
            // Some clients wrap SOAP in escaped XML inside the exception message.
            String unescaped = unescapeXml(value);
            matcher = FAULTSTRING_PATTERN.matcher(unescaped);
            if (!matcher.find()) {
                return "N/A";
            }
        }

        String extracted = matcher.group(1);
        if (extracted == null || extracted.isBlank()) {
            return "N/A";
        }

        return extracted.replaceAll("\\s+", " ").trim();
    }

    private String unescapeXml(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        return input
                .replace("&lt;", "<")
                .replace("&gt;", ">")
                .replace("&quot;", "\"")
                .replace("&apos;", "'")
                .replace("&amp;", "&");
    }

    private String truncateTo150(String value) {
        String normalized = value.replaceAll("\\s+", " ").trim();
        if (normalized.length() <= 150) {
            return normalized;
        }
        // Keep total output length at 150 characters including ellipsis.
        return normalized.substring(0, 147) + "...";
    }
}

