package com.mwananchigo.communicationservice.queues.listener;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.mwananchigo.communicationservice.queues.jobs.NotificationJob;
import com.mwananchigo.communicationservice.service.FirebaseNotificationService;
import com.mwananchigo.communicationservice.shared.constants.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationListener {
    private static final Logger log = LoggerFactory.getLogger(NotificationListener.class);

    private final FirebaseNotificationService firebaseNotificationService;

    public NotificationListener(FirebaseNotificationService firebaseNotificationService) {
        this.firebaseNotificationService = firebaseNotificationService;
    }

    @RabbitListener(queues = Constants.FIREBASE_QUEUE)
    public void processSmsJob(NotificationJob job) throws JsonProcessingException {

        log.info("Processing SMS job: {}", job);

        firebaseNotificationService.handleNotificationFromQueue(
                job.getPhoneNumber(),
                job.getFcmToken(),
                job.getMessage(),
                job.getScheduledAt()
        );
    }
}
