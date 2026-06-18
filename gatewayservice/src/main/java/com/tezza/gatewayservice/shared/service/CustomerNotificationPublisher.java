package com.tezza.gatewayservice.shared.service;

import com.tezza.gatewayservice.saga.gatewayservice.service.DeviceService;
import com.tezza.gatewayservice.shared.constants.Constants;
import com.tezza.gatewayservice.shared.dto.NotificationJob;
import com.tezza.gatewayservice.shared.dto.SmsJob;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class CustomerNotificationPublisher {
    private static final Logger log = LoggerFactory.getLogger(CustomerNotificationPublisher.class);

    private final RabbitTemplate rabbitTemplate;
    private final DeviceService deviceService;

    public CustomerNotificationPublisher(RabbitTemplate rabbitTemplate, DeviceService deviceService) {
        this.rabbitTemplate = rabbitTemplate;
        this.deviceService = deviceService;
    }

    public void sendAll(String phoneNumber, String message) {
        sendSms(phoneNumber, message);
        sendInApp(phoneNumber, message);
    }

    public void sendSms(String phoneNumber, String message) {
        if (phoneNumber == null || phoneNumber.isBlank() || message == null || message.isBlank()) {
            return;
        }

        rabbitTemplate.convertAndSend(
                Constants.SMS_QUEUE,
                new SmsJob(message, phoneNumber, null)
        );
    }

    public void sendInApp(String phoneNumber, String message) {
        if (phoneNumber == null || phoneNumber.isBlank() || message == null || message.isBlank()) {
            return;
        }

        deviceService.findLatestFcmTokenByDeviceOwner(phoneNumber).ifPresentOrElse(
                fcmToken -> rabbitTemplate.convertAndSend(
                        Constants.NOTIFICATION_QUEUE,
                        new NotificationJob(message, phoneNumber, fcmToken, null)
                ),
                () -> log.info("No FCM token found for phone number: {}", phoneNumber)
        );
    }
}
