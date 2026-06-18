package com.mwananchigo.communicationservice.queues.listener;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.mwananchigo.communicationservice.queues.jobs.SmsJob;
import com.mwananchigo.communicationservice.service.MessageService;
import com.mwananchigo.communicationservice.service.SMSService;
import com.mwananchigo.communicationservice.shared.constants.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class SmsListener {
    private static final Logger log = LoggerFactory.getLogger(SmsListener.class);

    private final SMSService smsService;

    public SmsListener(SMSService smsService) {
        this.smsService = smsService;
    }

    @RabbitListener(queues = Constants.SMS_QUEUE)
    public void processSmsJob(SmsJob job) throws JsonProcessingException {

        log.info("Processing SMS job: {}", job);

        smsService.prepareSMSRequest(job.getPhoneNumber(), job.getMessage(), job.getScheduledAt());
    }
}
