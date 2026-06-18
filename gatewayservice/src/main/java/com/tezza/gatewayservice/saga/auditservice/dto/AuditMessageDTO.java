package com.tezza.gatewayservice.saga.auditservice.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AuditMessageDTO {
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
