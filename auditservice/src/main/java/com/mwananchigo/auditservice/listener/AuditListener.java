package com.mwananchigo.auditservice.listener;


import com.mwananchigo.auditservice.dto.AuditEventDTO;
import com.mwananchigo.auditservice.service.AuditBatchWriter;
import com.mwananchigo.auditservice.shared.constants.AuditConstants;
import com.rabbitmq.client.Channel;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;

@Configuration
public class AuditListener {
    private static final Logger log = LoggerFactory.getLogger(AuditListener.class);

    private final AuditBatchWriter writer;

    public AuditListener(AuditBatchWriter writer) {
        this.writer = writer;
    }

    @RabbitListener(queues = AuditConstants.AUDIT_QUEUE)
    public void auditEventHandler(AuditEventDTO event, Message message, Channel channel) {
        log.info("Received Message: {}", message);

        long tag = message.getMessageProperties().getDeliveryTag();
        writer.add(event, channel, tag);
    }
}