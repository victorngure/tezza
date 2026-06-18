package com.tezza.gatewayservice.queues.listener;

import com.tezza.gatewayservice.saga.gatewayservice.service.DeviceService;
import com.tezza.gatewayservice.shared.constants.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DeviceLookupListener {
    private static final Logger log = LoggerFactory.getLogger(DeviceLookupListener.class);

    private final DeviceService deviceService;

    public DeviceLookupListener(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @RabbitListener(queues = Constants.DEVICE_LOOKUP_QUEUE)
    public String findLatestFcmTokenByDeviceOwner(String phoneNumber) {
        log.info("Received device lookup request for phone number: {}", phoneNumber);
        return deviceService.findLatestFcmTokenByDeviceOwner(phoneNumber).orElse(null);
    }
}
