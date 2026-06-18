package com.tezza.gatewayservice.saga.ussdservice.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class UssdEntryPointService {
    private static final Logger logger = LoggerFactory.getLogger(UssdEntryPointService.class);

    private final UssdSessionManager sessionManager;
    private final UssdUserInteractionService userInteractionService;

    public UssdEntryPointService(UssdSessionManager sessionManager,
                                 UssdUserInteractionService userInteractionService) {
        this.sessionManager = sessionManager;
        this.userInteractionService = userInteractionService;
    }

    public String processUssd(String msisdn, String accessPoint, String input,String expiryPeriod,String sessionID,String token) {
        logger.debug("Received USSD request:  msisdn={}, accessPoint={}, input={}, expiryPeriod={}, sessionID={}, token={} "
                ,msisdn,accessPoint, input,expiryPeriod,sessionID,token);

        try {
            boolean exists = sessionManager.checkUserByPhoneNumber(msisdn);

            if (exists) {
                return userInteractionService.handleExistingUser(msisdn, accessPoint, input, expiryPeriod, sessionID, token);
            } else {
                return userInteractionService.handleNewUser(msisdn, accessPoint, input, expiryPeriod, sessionID, token);
            }
        } catch (Exception e) {
            logger.error("Error processing USSD request for MSISDN: {}, Error: {}", msisdn, e.getMessage(), e);
            return "END Service Unavailable! Please try again later.";
        }
    }
}
