package com.mwananchigo.dispatcher.scheduled;

import com.mwananchigo.dispatcher.service.B2CDisbursementRequestService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class B2CDisbursementScheduler {
    private static final Logger log = LoggerFactory.getLogger(B2CDisbursementScheduler.class);

    private final B2CDisbursementRequestService b2CDisbursementRequestService;

    public B2CDisbursementScheduler(B2CDisbursementRequestService b2CDisbursementRequestService) {
        this.b2CDisbursementRequestService = b2CDisbursementRequestService;
    }

    @Scheduled(cron = "0 * * * * ?")
    public void runEveryMinute() {
        log.info("Running B2C disbursement status check (every minute) at {}", LocalDateTime.now());

        b2CDisbursementRequestService.prepareRequest();
    }
}
