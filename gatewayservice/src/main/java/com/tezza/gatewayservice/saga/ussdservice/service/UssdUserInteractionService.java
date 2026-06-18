package com.tezza.gatewayservice.saga.ussdservice.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class UssdUserInteractionService {
    private static final Logger log = LoggerFactory.getLogger(UssdUserInteractionService.class);

    private final UssdHandler ussdHandler;

    public UssdUserInteractionService(UssdHandler ussdHandler) {
        this.ussdHandler = ussdHandler;
    }

    public String handleExistingUser(String msisdn,String accessPoint, String input,String expiryPeriod,String sessionID,String token)
            throws JsonProcessingException {
        log.info("Handling existing user interaction for MSISDN: {}", msisdn);
        //String sessionId, String msisdn, String input, String expiryPeriod, String token
                //return ussdHandler.processExisting(msisdn,accessPoint, input,expiryPeriod,sessionID,token);
        return ussdHandler.processExisting(sessionID,msisdn, input,expiryPeriod,token);
    }

    public String handleNewUser(String msisdn,String accessPoint, String input,String expiryPeriod,String sessionID,String token) {
        log.info("Handling new user registration for MSISDN: {}", msisdn);
        //return ussdHandler.handleNewUser(msisdn,accessPoint, input,expiryPeriod,sessionID,token);
        return ussdHandler.handleNewUser(sessionID,msisdn, input,expiryPeriod,token);
    }
}