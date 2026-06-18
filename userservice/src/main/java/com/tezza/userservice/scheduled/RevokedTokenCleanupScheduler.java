package com.tezza.userservice.scheduled;

import com.tezza.userservice.service.TokenRevocationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class RevokedTokenCleanupScheduler {
    private static final Logger log = LoggerFactory.getLogger(RevokedTokenCleanupScheduler.class);

    private final TokenRevocationService tokenRevocationService;

    public RevokedTokenCleanupScheduler(TokenRevocationService tokenRevocationService) {
        this.tokenRevocationService = tokenRevocationService;
    }

    @Scheduled(cron = "0 0 4 * * *", zone = "Africa/Nairobi")
    public void purgeExpiredRevokedTokensDaily() {
        log.debug("Running scheduled revoked token cleanup");
        tokenRevocationService.purgeExpiredRevokedTokens();
    }
}
