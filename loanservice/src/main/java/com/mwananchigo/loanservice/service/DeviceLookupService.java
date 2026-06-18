package com.mwananchigo.loanservice.service;

import com.mwananchigo.loanservice.shared.constants.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DeviceLookupService {
    private static final Logger log = LoggerFactory.getLogger(DeviceLookupService.class);

    private final RabbitTemplate rabbitTemplate;

    public DeviceLookupService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public Optional<String> findLatestFcmTokenByDeviceOwner(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isBlank()) {
            return Optional.empty();
        }

        try {
            Object response = rabbitTemplate.convertSendAndReceive(Constants.DEVICE_LOOKUP_QUEUE, phoneNumber);
            String token = response instanceof String ? (String) response : null;
            return token == null || token.isBlank() ? Optional.empty() : Optional.of(token);
        } catch (Exception e) {
            log.warn("Failed to retrieve FCM token from gateway queue for phone number {}: {}",
                    phoneNumber,
                    e.getMessage());
            return Optional.empty();
        }
    }
}
