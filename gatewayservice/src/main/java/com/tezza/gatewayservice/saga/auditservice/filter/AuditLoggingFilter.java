package com.tezza.gatewayservice.saga.auditservice.filter;

import com.tezza.gatewayservice.saga.auditservice.dto.AuditMessageDTO;
import com.tezza.gatewayservice.saga.auditservice.service.AuditLogService;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
@RequiredArgsConstructor
public class AuditLoggingFilter implements Filter {

    private static final Logger logger = LoggerFactory.getLogger(AuditLoggingFilter.class);

    private final AuditLogService auditLogService;

    private static final Set<String> EXCLUDED_PATHS = Set.of(
            "/swagger-ui", "/v3/api-docs", "/swagger-resources", "/actuator", "/health"
    );

    private static final int MAX_REQ_BYTES = 4096;
    private static final int MAX_RES_BYTES = 4096;

    private static final int LOG_BODIES_STATUS_AT_LEAST = 400;

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        if (!(req instanceof HttpServletRequest request) || !(res instanceof HttpServletResponse response)) {
            chain.doFilter(req, res);
            return;
        }

        String uri = request.getRequestURI();
        if (shouldSkip(uri)) {
            chain.doFilter(request, response);
            return;
        }

        boolean isAuth = "/api/auth".equalsIgnoreCase(uri);

        boolean reqContentTypeOk = isTextualContentType(request.getContentType());
        boolean captureRequestBody = isAuth && reqContentTypeOk;

        HttpServletRequest requestToUse = request;
        if (captureRequestBody) {
            requestToUse = new RequestBodyWrapper(request, MAX_REQ_BYTES);
        }

        ResponseBodyWrapper wrappedResponse = new ResponseBodyWrapper(response, MAX_RES_BYTES);

        try {
            chain.doFilter(requestToUse, wrappedResponse);
        } finally {
            int status = wrappedResponse.getStatus();

            String userName = request.getRemoteUser() != null ? request.getRemoteUser() : "anonymous";
            String reqBody = null;
            String resBody = null;

            boolean includeBodies = isAuth || status >= LOG_BODIES_STATUS_AT_LEAST;

            if (includeBodies) {
                if (isAuth && captureRequestBody && requestToUse instanceof RequestBodyWrapper lrw) {
                    reqBody = maskPasswordFields(lrw.getBodyAsString());
                    userName = extractUserNameFromBody(reqBody);
                }

                if (isTextualContentType(response.getContentType())) {
                    resBody = wrappedResponse.getBodyAsString();
                    if (isAuth) {
                        resBody = removeFieldsOnAuthResponse(resBody);
                    }
                }
            }

            try {
                AuditMessageDTO audit = AuditMessageDTO.builder()
                        .requestId(UUID.randomUUID().toString())
                        .method(request.getMethod())
                        .path(uri)
                        .timestamp(LocalDateTime.now())
                        .statusCode(status)
                        .userName(userName)
                        .ipAddress(resolveIp(request))
                        .requestBody(reqBody)
                        .responseBody(resBody)
                        .build();

                auditLogService.sendAuditEvent(audit);
            } catch (Exception e) {
                logger.error("Failed to send audit for {}: {}", uri, e.getMessage(), e);
            }
        }
    }

    private boolean shouldSkip(String uri) {
        if (uri == null) return true;
        String lower = uri.toLowerCase();
        return EXCLUDED_PATHS.stream().anyMatch(lower::startsWith);
    }

    private boolean isTextualContentType(String contentType) {
        if (contentType == null) return true;
        String ct = contentType.toLowerCase();
        if (ct.startsWith("multipart/")) return false;
        if (ct.startsWith("application/octet-stream")) return false;
        if (ct.startsWith("image/") || ct.startsWith("video/") || ct.startsWith("audio/")) return false;
        return ct.contains("json") || ct.contains("text") || ct.contains("xml") || ct.contains("application/x-www-form-urlencoded");
    }

    private String resolveIp(HttpServletRequest request) {
        for (String header : new String[]{"X-Forwarded-For", "X-Real-IP", "Forwarded"}) {
            String ip = request.getHeader(header);
            if (ip != null && !ip.isEmpty() && !"unknown".equalsIgnoreCase(ip)) {
                return ip.split(",")[0].trim();
            }
        }
        return request.getRemoteAddr();
    }

    private String maskPasswordFields(String body) {
        if (body == null || body.isEmpty()) return body;

        String[] sensitiveKeys = {"password", "oldPassword", "newPassword", "confirmPassword"};
        for (String key : sensitiveKeys) {
            Pattern pattern = Pattern.compile("(\"" + key + "\"\\s*:\\s*\")[^\"]*(\")", Pattern.CASE_INSENSITIVE);
            Matcher matcher = pattern.matcher(body);
            body = matcher.replaceAll("$1*********$2");
        }
        return body;
    }

    private String extractUserNameFromBody(String body) {
        if (body == null || body.isEmpty()) return "anonymous";
        Pattern pattern = Pattern.compile("\"username\"\\s*:\\s*\"([^\"]+)\"", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(body);
        return matcher.find() ? matcher.group(1) : "anonymous";
    }

    private String removeFieldsOnAuthResponse(String body) {
        if (body == null || body.isEmpty()) return body;

        String[] sensitiveKeys = {"token", "userId", "userType"};
        for (String key : sensitiveKeys) {
            Pattern pattern = Pattern.compile(
                    "(,?\\s*\"?" + key + "\"?\\s*:\\s*(\\[.*?\\]|\\{.*?\\}|\".*?\"|[^,}\\]]*))",
                    Pattern.CASE_INSENSITIVE | Pattern.DOTALL
            );
            body = pattern.matcher(body).replaceAll("");
        }
        body = body.replaceAll(",\\s*}", "}").replaceAll(",\\s*]", "]");
        return body.trim();
    }
}