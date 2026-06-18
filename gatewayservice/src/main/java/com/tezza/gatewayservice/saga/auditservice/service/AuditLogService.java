package com.tezza.gatewayservice.saga.auditservice.service;

import com.tezza.gatewayservice.saga.auditservice.dto.AuditMessageDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class AuditLogService {

    private static final Logger logger = LoggerFactory.getLogger(AuditLogService.class);

    private final Queue auditQueue;
    private final RabbitTemplate rabbitTemplate;

    public AuditLogService(Queue auditQueue,  RabbitTemplate rabbitTemplate) {
        this.auditQueue = auditQueue;
        this.rabbitTemplate = rabbitTemplate;
    }

    @Async("auditExecutor")
    public void sendAuditEvent(AuditMessageDTO auditMessage) {
        try {
            rabbitTemplate.convertAndSend(auditQueue.getName(), auditMessage);
            logger.info("Audit message sent to queue successfully: {}", auditMessage);
        } catch (Exception e) {
            logger.error("Failed to send audit message to RabbitMQ", e);
        }
    }
}
