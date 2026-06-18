package com.mwananchigo.communicationservice.queues.listener;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.mwananchigo.communicationservice.queues.jobs.TelegramJob;
import com.mwananchigo.communicationservice.service.TelegramService;
import com.mwananchigo.communicationservice.shared.constants.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class TelegramListener {
    private static final Logger log = LoggerFactory.getLogger(TelegramListener.class);

    private final TelegramService telegramService;

    public TelegramListener(TelegramService telegramService) {
        this.telegramService = telegramService;
    }

    @RabbitListener(queues = Constants.TELEGRAM_QUEUE)
    public void processSmsJob(TelegramJob job) throws JsonProcessingException {

        log.info("Processing SMS job: {}", job);

        telegramService.prepareMessage(job.getMessage(), job.getScheduledAt());
    }
}
