package com.mwananchigo.auditservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuditEventDTO {
    private String requestId;
    private String method;
    private String path;
    private String userName;
    private String ipAddress;
    private LocalDateTime timestamp;
    private int statusCode;
    private String requestBody;
    private String responseBody;
}
