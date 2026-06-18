package com.mwananchigo.auditservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuditBatchWriterStarter {

    private final AuditBatchWriter writer;

    @EventListener(ApplicationReadyEvent.class)
    public void onReady() {
        writer.start();
    }
}
