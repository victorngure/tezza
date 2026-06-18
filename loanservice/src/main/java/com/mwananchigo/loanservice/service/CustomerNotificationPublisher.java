package com.mwananchigo.loanservice.service;

import com.mwananchigo.loanservice.dto.NotificationJob;
import com.mwananchigo.loanservice.dto.SmsDTO;
import com.mwananchigo.loanservice.shared.constants.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class CustomerNotificationPublisher {
    private static final Logger log = LoggerFactory.getLogger(CustomerNotificationPublisher.class);

    private final RabbitTemplate rabbitTemplate;
    private final DeviceLookupService deviceLookupService;

    public CustomerNotificationPublisher(RabbitTemplate rabbitTemplate,
                                         DeviceLookupService deviceLookupService) {
        this.rabbitTemplate = rabbitTemplate;
        this.deviceLookupService = deviceLookupService;
    }

    public void sendAll(String phoneNumber, String message) {
        sendSms(phoneNumber, message);
        sendInApp(phoneNumber, message);
    }

    public void sendSms(String phoneNumber, String message) {
        if (phoneNumber == null || phoneNumber.isBlank() || message == null || message.isBlank()) {
            return;
        }

        rabbitTemplate.convertAndSend(Constants.SMS_QUEUE, new SmsDTO(message, phoneNumber, null));
    }

    public void sendInApp(String phoneNumber, String message) {
        if (phoneNumber == null || phoneNumber.isBlank() || message == null || message.isBlank()) {
            return;
        }

        deviceLookupService.findLatestFcmTokenByDeviceOwner(phoneNumber).ifPresentOrElse(
                fcmToken -> rabbitTemplate.convertAndSend(
                        Constants.NOTIFICATION_QUEUE,
                        new NotificationJob(message, phoneNumber, fcmToken, null)
                ),
                () -> log.info("No FCM token found for phone number: {}", phoneNumber)
        );
    }
}
