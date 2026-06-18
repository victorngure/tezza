package com.mwananchigo.communicationservice.scheduled;

import com.mwananchigo.communicationservice.dto.MessageDTO;
import com.mwananchigo.communicationservice.mapper.MessageMapper;
import com.mwananchigo.communicationservice.model.Message;
import com.mwananchigo.communicationservice.service.MessageService;
import com.mwananchigo.communicationservice.service.SMSService;
import com.mwananchigo.communicationservice.service.TelegramService;
import com.mwananchigo.communicationservice.shared.constants.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Component
public class SendMessageScheduler {
    private static final Logger log = LoggerFactory.getLogger(SendMessageScheduler.class);

    private final SMSService smsService;
    private final MessageMapper messageMapper;
    private final MessageService messageService;
    private final TelegramService telegramService;

    public SendMessageScheduler(
            SMSService smsService,
            MessageMapper messageMapper,
            MessageService messageService,
            TelegramService telegramService) {
        this.smsService = smsService;
        this.messageMapper = messageMapper;
        this.messageService = messageService;
        this.telegramService = telegramService;
    }

    @Scheduled(cron = "0 * 8-17 * * *")
    public void sendPendingMessagesWhenDue() {
        log.info("Send Message scheduler started at {}", LocalDateTime.now());

        List<Message> pendingMessages = messageService.getPendingNotifications();
        if (pendingMessages.isEmpty()) {
            log.info("No pending messages to process.");
            return;
        }

        log.info("Found {} pending messages to process", pendingMessages.size());
        processPendingMessages(pendingMessages);
    }

    public void processPendingMessages(List<Message> pendingMessages) {
        if (pendingMessages == null || pendingMessages.isEmpty()) {
            return;
        }

        int threadCount = Math.min(10, pendingMessages.size());
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);

        for (Message message : pendingMessages) {
            executor.submit(() -> {
                try {
                    log.info("Processing Message id {} with retry count {}", message.getId(), message.getRetryCount());

                    LocalDateTime now = LocalDateTime.now();
                    LocalDateTime scheduledTime = message.getScheduledTime();
                    boolean isDue = scheduledTime == null || !scheduledTime.isAfter(now);
                    if (!isDue) {
                        return;
                    }

                    Integer retryCount = message.getRetryCount() == null ? 0 : message.getRetryCount();
                    message.setRetryCount(retryCount + 1);

                    messageService.update(message.getId(), messageMapper.toDto(message));

                    MessageDTO messageDTO = messageMapper.toDto(message);

                    if(messageDTO != null && messageDTO.getChannel() != null) {
                        if(messageDTO.getChannel().equals(Constants.SMS_CHANNEL)) {
                            smsService.sendNetworkRequest(messageDTO);
                        }
                        else if(messageDTO.getChannel().equals(Constants.TELEGRAM_CHANNEL)) {
                            telegramService.sendNetworkRequest(messageDTO);
                        }
                    }

                } catch (Exception e) {
                    log.error("Failed to process scheduled Message id {}", message.getId(), e);
                }
            });
        }

        executor.shutdown();
    }
}
