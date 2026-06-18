package com.mwananchigo.dispatcher.integration.aspect;

import com.mwananchigo.dispatcher.integration.mpesa.dto.B2CResponseDTO;
import com.mwananchigo.dispatcher.service.TelegramAlertService;
import com.mwananchigo.dispatcher.shared.constants.Constants;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Aspect
@Component
public class IntegrationErrorPublisherAspect {
    private static final Logger log = LoggerFactory.getLogger(IntegrationErrorPublisherAspect.class);
    private static final int ERROR_MAX_LENGTH = 150;
    private static final Pattern FAULTSTRING_PATTERN = Pattern.compile(
            "<(?:\\w+:)?faultstring(?:\\s+[^>]*)?>(.*?)</(?:\\w+:)?faultstring>",
            Pattern.CASE_INSENSITIVE | Pattern.DOTALL
    );

    private final TelegramAlertService telegramAlertService;

    public IntegrationErrorPublisherAspect(TelegramAlertService telegramAlertService) {
        this.telegramAlertService = telegramAlertService;
    }

    @Around(
            "execution(* com.mwananchigo.dispatcher.integration.dynamics.network.DynamicsRestClient.sendRequest(..)) || " +
            "execution(* com.mwananchigo.dispatcher.integration.mpesa.network.MpesaRestClient.sendPostRequest(..))"
    )
    public Object publishIntegrationError(ProceedingJoinPoint joinPoint) throws Throwable {
        log.info("Publishing integration error for method: {}", joinPoint.getSignature().toShortString());

        String payload = joinPoint.getArgs().length > 0 ? toStringSafe(joinPoint.getArgs()[0]) : null;
        String endpoint = joinPoint.getArgs().length > 1 ? toStringSafe(joinPoint.getArgs()[1]) : "N/A";
        String integration = resolveIntegration(joinPoint.getSignature().getDeclaringTypeName());
        String reference = extractReference(payload, integration);

        try {
            Object result = joinPoint.proceed();

            if (isFailureResponse(result)) {
                String errorMessage = buildFailureMessage(result);
                publishTelegramNotification(integration, endpoint, reference, errorMessage);
            }

            return result;
        } catch (Throwable throwable) {
            publishTelegramNotification(integration, endpoint, reference, throwable.getMessage());
            throw throwable;
        }
    }

    @Around("execution(* com.mwananchigo.dispatcher.integration.mpesa.response.B2CResponseBuilder.parse(..))")
    public Object publishMpesaBusinessError(ProceedingJoinPoint joinPoint) throws Throwable {
        Object result = joinPoint.proceed();

        if (!(result instanceof B2CResponseDTO)) {
            return result;
        }

        B2CResponseDTO response = (B2CResponseDTO) result;
        boolean isFailed = Constants.FAILED.equals(response.getStatus()) || !response.isSuccess();
        if (!isFailed) {
            return result;
        }

        ResponseEntity<?> httpResponse = null;
        if (joinPoint.getArgs().length > 0 && joinPoint.getArgs()[0] instanceof ResponseEntity<?>) {
            httpResponse = (ResponseEntity<?>) joinPoint.getArgs()[0];
        }

        // Avoid duplicate notifications; rest-client advice already publishes non-2xx transport failures.
        if (httpResponse != null && !httpResponse.getStatusCode().is2xxSuccessful()) {
            return result;
        }

        String endpoint = "Mpesa B2C Request";
        String reference = firstNonBlank(response.getOriginatorConversationId(), response.getConversationId());
        String errorMessage = firstNonBlank(response.getMessage(), response.getErrorCode(), response.getResponseBody());

        publishTelegramNotification("Mpesa", endpoint, reference, errorMessage);
        return result;
    }

    private void publishTelegramNotification(
            String integration,
            String endpoint,
            String reference,
            String errorMessage
    ) {
        try {
            telegramAlertService.publishIntegrationError(
                    integration,
                    endpoint,
                    reference,
                    formatErrorMessage(errorMessage)
            );
            log.info("Published {} integration error to telegram queue for endpoint={}, reference={}",
                    integration, endpoint, reference);
        } catch (Exception ex) {
            log.error("Failed to publish integration error telegram notification: {}", ex.getMessage());
        }
    }

    private String resolveIntegration(String className) {
        if (className != null && className.contains(".mpesa.")) {
            return "Mpesa";
        }
        return "Dynamics Nav";
    }

    private boolean isFailureResponse(Object result) {
        if (result == null) {
            return true;
        }
        if (!(result instanceof ResponseEntity<?>)) {
            return false;
        }
        ResponseEntity<?> responseEntity = (ResponseEntity<?>) result;
        return responseEntity.getBody() == null || !responseEntity.getStatusCode().is2xxSuccessful();
    }

    private String buildFailureMessage(Object result) {
        if (result == null) {
            return "Integration request returned null response.";
        }
        if (!(result instanceof ResponseEntity<?>)) {
            return "Integration request failed.";
        }
        ResponseEntity<?> responseEntity = (ResponseEntity<?>) result;

        if (responseEntity.getBody() == null) {
            return "Integration request returned response with empty body.";
        }

        return "Integration request failed with status "
                + responseEntity.getStatusCode()
                + ": "
                + responseEntity.getBody();
    }

    private String formatErrorMessage(String errorMessage) {
        if (errorMessage == null || errorMessage.isBlank()) {
            return "N/A";
        }

        String faultString = extractFaultString(errorMessage);
        if (!"N/A".equals(faultString)) {
            return truncateToLimit(faultString, ERROR_MAX_LENGTH);
        }

        return truncateToLimit(errorMessage, ERROR_MAX_LENGTH);
    }

    private String extractFaultString(String value) {
        Matcher matcher = FAULTSTRING_PATTERN.matcher(value);
        if (!matcher.find()) {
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

    private String extractReference(String payload, String integration) {
        if (payload == null || payload.isBlank()) {
            return "N/A";
        }

        if ("Mpesa".equals(integration)) {
            String[] mpesaKeys = {"TransactionID", "CheckoutRequestID", "OriginatorConversationID", "ConversationID", "AccountReference", "PhoneNumber"};
            for (String key : mpesaKeys) {
                String value = extractJsonLikeValue(payload, key);
                if (!"N/A".equals(value)) {
                    return value;
                }
            }
        } else {
            String[] soapTags = {"loanNumber", "refnumber", "loanNo", "loanRef", "loanApplicationReference", "memberNo", "mpesaref"};
            for (String tag : soapTags) {
                String value = extractTagValue(payload, tag);
                if (!"N/A".equals(value)) {
                    return value;
                }
            }
        }

        return "N/A";
    }

    private String extractJsonLikeValue(String payload, String key) {
        Pattern pattern = Pattern.compile("\"" + Pattern.quote(key) + "\"\\s*:\\s*\"(.*?)\"", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(payload);
        if (!matcher.find()) {
            return "N/A";
        }
        return safe(matcher.group(1));
    }

    private String extractTagValue(String payload, String localTagName) {
        Pattern pattern = Pattern.compile(
                "<(?:\\w+:)?" + Pattern.quote(localTagName) + ">(.*?)</(?:\\w+:)?" + Pattern.quote(localTagName) + ">",
                Pattern.CASE_INSENSITIVE | Pattern.DOTALL
        );
        Matcher matcher = pattern.matcher(payload);
        if (!matcher.find()) {
            return "N/A";
        }
        return safe(matcher.group(1).replaceAll("\\s+", " ").trim());
    }

    private String truncateToLimit(String value, int limit) {
        String normalized = value.replaceAll("\\s+", " ").trim();
        if (normalized.length() <= limit) {
            return normalized;
        }
        if (limit <= 3) {
            return normalized.substring(0, limit);
        }
        return normalized.substring(0, limit - 3) + "...";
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

    private String safe(String value) {
        return value == null || value.trim().isEmpty() ? "N/A" : value;
    }

    private String toStringSafe(Object value) {
        return value == null ? null : String.valueOf(value);
    }

    private String firstNonBlank(String... values) {
        if (values == null) {
            return "N/A";
        }
        for (String value : values) {
            if (value != null && !value.trim().isEmpty()) {
                return value;
            }
        }
        return "N/A";
    }
}

