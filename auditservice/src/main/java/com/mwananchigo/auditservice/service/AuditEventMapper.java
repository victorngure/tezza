package com.mwananchigo.auditservice.service;

import com.mwananchigo.auditservice.dto.AuditEventDTO;
import com.mwananchigo.auditservice.model.AuditEvent;
import org.springframework.stereotype.Component;

@Component
public class AuditEventMapper {

    private static final int MAX_BODY_CHARS = 4096;

    public AuditEvent toEntity(AuditEventDTO event) {
        AuditEvent auditEvent = new AuditEvent();
        auditEvent.setRequestId(event.getRequestId());
        auditEvent.setMethod(event.getMethod());
        auditEvent.setPath(event.getPath());
        auditEvent.setUserName(event.getUserName());
        auditEvent.setIpAddress(event.getIpAddress());
        auditEvent.setRequestTime(event.getTimestamp());
        auditEvent.setStatusCode(event.getStatusCode());

        // Store bodies only for error responses
        if (event.getStatusCode() >= 400) {
            auditEvent.setRequestBody(truncate(event.getRequestBody(), MAX_BODY_CHARS));
            auditEvent.setResponseBody(truncate(event.getResponseBody(), MAX_BODY_CHARS));
        } else {
            auditEvent.setRequestBody(null);
            auditEvent.setResponseBody(null);
        }

        return auditEvent;
    }

    private String truncate(String s, int maxChars) {
        if (s == null) return null;
        if (s.length() <= maxChars) return s;
        return s.substring(0, maxChars) + "..(truncated)";
    }
}
