package com.mwananchigo.auditservice.service;

import com.mwananchigo.auditservice.dao.AuditDAO;
import com.mwananchigo.auditservice.dto.AuditEventDTO;
import com.mwananchigo.auditservice.model.AuditEvent;
import com.rabbitmq.client.Channel;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PreDestroy;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

@Service
@RequiredArgsConstructor
public class AuditBatchWriter {

    private static final Logger log = LoggerFactory.getLogger(AuditBatchWriter.class);

    private final AuditDAO auditDAO;
    private final AuditEventMapper mapper;


    private final int batchSize = 300;
    private final long maxWaitMs = 300;
    private final int queueCapacity = 5000;

    private final BlockingQueue<QueueItem> queue = new LinkedBlockingQueue<>(queueCapacity);

    private final ExecutorService worker =
            Executors.newSingleThreadExecutor(r -> {
                Thread t = new Thread(r, "audit-worker");
                t.setDaemon(true);
                return t;
            });

    @PostConstruct
    public void start() {
        worker.execute(this::processLoop);
    }

    public void add(AuditEventDTO dto, Channel channel, long deliveryTag) {
        boolean offered = queue.offer(new QueueItem(dto, channel, deliveryTag));

        if (!offered) {
            log.warn("Audit queue full, dropping event for msisdn={}", dto.getUserName());
        }
    }

    private void processLoop() {
        List<QueueItem> batch = new ArrayList<>(batchSize);

        while (!Thread.currentThread().isInterrupted()) {
            try {
                QueueItem first = queue.poll(maxWaitMs, TimeUnit.MILLISECONDS);

                if (first != null) {
                    batch.add(first);
                    queue.drainTo(batch, batchSize - 1);
                }

                if (!batch.isEmpty()) {
                    flushBatch(batch);
                    batch.clear();
                }

            } catch (Exception e) {
                log.error("Audit processing loop error", e);
            }
        }
    }

    private void flushBatch(List<QueueItem> batch) {
        try {
            List<AuditEvent> entities = batch.stream()
                    .map(item -> mapper.toEntity(item.dto()))
                    .toList();

            saveBatch(entities);

            AckRef lastAck = batch.getLast().ackRef();
            lastAck.channel().basicAck(lastAck.tag(), true);

        } catch (Exception e) {
            log.error("Batch save failed (size={}): {}", batch.size(), e.getMessage(), e);

            for (QueueItem item : batch) {
                try {
                    item.ackRef().nackNoRequeue();
                } catch (Exception ex) {
                    log.error("Failed to NACK audit message: {}", ex.getMessage(), ex);
                }
            }
        }
    }

    @Transactional
    public void saveBatch(List<AuditEvent> entities) {
        auditDAO.saveAll(entities);
    }

    @PreDestroy
    public void shutdown() {
        worker.shutdown();

        try {
            if (!worker.awaitTermination(5, TimeUnit.SECONDS)) {
                worker.shutdownNow();
            }
        } catch (InterruptedException e) {
            worker.shutdownNow();
        }
    }

    private record QueueItem(AuditEventDTO dto, Channel channel, long tag) {
        AckRef ackRef() {
            return new AckRef(channel, tag);
        }
    }

    private record AckRef(Channel channel, long tag) {
        void nackNoRequeue() throws IOException {
            channel.basicNack(tag, false, false);
        }
    }
}