package com.tezza.userservice.integration.dynamics.aspect;

import com.tezza.userservice.service.TelegramAlertService;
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
public class DynamicsErrorPublisherAspect {
    private static final Logger log = LoggerFactory.getLogger(DynamicsErrorPublisherAspect.class);
    private static final Pattern FAULTSTRING_PATTERN = Pattern.compile(
            "<(?:\\w+:)?faultstring(?:\\s+[^>]*)?>(.*?)</(?:\\w+:)?faultstring>",
            Pattern.CASE_INSENSITIVE | Pattern.DOTALL
    );

    private final TelegramAlertService telegramAlertService;

    public DynamicsErrorPublisherAspect(TelegramAlertService telegramAlertService) {
        this.telegramAlertService = telegramAlertService;
    }

    @Around("execution(* com.tezza.userservice.integration.dynamics.network.DynamicsRestClient.sendRequest(..))")
    public Object publishDynamicsError(ProceedingJoinPoint joinPoint) throws Throwable {
        String requestPayload = joinPoint.getArgs().length > 0 ? toStringSafe(joinPoint.getArgs()[0]) : null;
        String endpoint = joinPoint.getArgs().length > 1 ? toStringSafe(joinPoint.getArgs()[1]) : "N/A";
        String reference = extractReferenceFromSoap(requestPayload);

        try {
            Object result = joinPoint.proceed();

            if (isErrorResponse(result)) {
                String errorMessage = buildFailureMessage(result);
                telegramAlertService.publishDynamicsError(endpoint, reference, formatErrorMessage(errorMessage));
            }

            return result;
        } catch (Throwable ex) {
            log.error("Dynamics request failed for endpoint={} reference={}", endpoint, reference, ex);
            telegramAlertService.publishDynamicsError(endpoint, reference, formatErrorMessage(ex.getMessage()));
            throw ex;
        }
    }

    private boolean isErrorResponse(Object result) {
        if (result == null) {
            return true;
        }
        if (!(result instanceof ResponseEntity<?>)) {
            return false;
        }
        ResponseEntity<?> response = (ResponseEntity<?>) result;
        return response.getBody() == null || !response.getStatusCode().is2xxSuccessful();
    }

    private String buildFailureMessage(Object result) {
        if (result == null) {
            return "Dynamics request returned null response.";
        }
        if (!(result instanceof ResponseEntity<?>)) {
            return "Dynamics request failed.";
        }
        ResponseEntity<?> response = (ResponseEntity<?>) result;
        if (response.getBody() == null) {
            return "Dynamics request returned response with empty body.";
        }
        return "Dynamics request failed with status " + response.getStatusCode() + ": " + response.getBody();
    }

    private String formatErrorMessage(String errorMessage) {
        if (errorMessage == null || errorMessage.isBlank()) {
            return "N/A";
        }

        String faultString = extractFaultString(errorMessage);
        if (!"N/A".equals(faultString)) {
            return faultString;
        }
        return errorMessage;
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

    private String extractReferenceFromSoap(String payload) {
        if (payload == null || payload.isBlank()) {
            return "N/A";
        }

        String[] tagNames = {"nationalid", "NationalID", "memberNo", "loanNumber", "loanNo", "refnumber"};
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
                "<(?:\\w+:)?" + Pattern.quote(localTagName) + ">(.*?)</(?:\\w+:)?" + Pattern.quote(localTagName) + ">",
                Pattern.CASE_INSENSITIVE | Pattern.DOTALL
        );
        Matcher matcher = pattern.matcher(payload);
        if (!matcher.find()) {
            return "N/A";
        }
        return matcher.group(1).replaceAll("\\s+", " ").trim();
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

    private String toStringSafe(Object value) {
        return value == null ? null : String.valueOf(value);
    }
}
