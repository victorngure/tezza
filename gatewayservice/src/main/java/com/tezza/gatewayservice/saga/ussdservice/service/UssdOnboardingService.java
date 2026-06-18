package com.tezza.gatewayservice.saga.ussdservice.service;

import com.tezza.gatewayservice.saga.userservice.dto.LeadDTO;
import com.tezza.gatewayservice.saga.userservice.dto.OnboardingDTO;
import com.tezza.gatewayservice.saga.userservice.dto.UserDTO;
import com.tezza.gatewayservice.saga.userservice.service.LeadService;
import com.tezza.gatewayservice.saga.userservice.service.OnboardingService;
import com.tezza.gatewayservice.saga.userservice.service.UserService;
import com.tezza.gatewayservice.shared.constants.Constants;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class UssdOnboardingService {
    private final Logger logger = LoggerFactory.getLogger(UssdOnboardingService.class);

    private final UserService userService;
    private final OnboardingService onboardingService;
    private final LeadService leadService;

    public UssdOnboardingService(UserService userService,
                                 OnboardingService onboardingService,
                                 LeadService leadService) {
        this.userService = userService;
        this.onboardingService = onboardingService;
        this.leadService = leadService;
    }

    //Submit onboarding request and then call validate.
    public GenericResponse<?> userOnboarding(String msisdn, String nationalId) {
        try {
            OnboardingDTO dto = new OnboardingDTO();

            dto.setPhoneNumber(msisdn);
            dto.setNationalId(nationalId);

            // send onboarding request

            GenericResponse<?> onboardingResp = onboardingService.save(dto);

            if (onboardingResp == null || onboardingResp.getResponseCode() == null || onboardingResp.getResponseCode() != HttpStatus.OK.value()) {
                // onboarding failed or returned non-200 -> return as-is so caller can handle
                return onboardingResp;
            }

            return onboardingService.validate(dto);
        } catch (Exception e) {
            logger.error("Error during USSD onboarding flow", e);
            return GenericResponse.error(HttpStatus.INTERNAL_SERVER_ERROR, "Onboarding error", null);
        }
    }

    /**
     * Save a user based on temp-data string stored in session.
     * Expected temp-data format (pipe-separated): [externalUserId]|[fullNames]|[nationalId]|[pin]s
     */
    public GenericResponse<?> saveUser(String phoneNumber,String data) {
        try {
            if (data == null || data.isEmpty()) {
                return GenericResponse.error(HttpStatus.BAD_REQUEST, "Missing user data", null);
            }

            String[] parts = data.split("\\|");
            int n = parts.length;

            String pin = null;
            String nationalId = null;
            String fullNames = null;
            String externalUserId = null;

            // If data contains at least 4 segments, assume format: externalUserId|fullNames|nationalId|pin[|...]
            if (n >= 4) {
                externalUserId = parts[0];
                fullNames = parts.length > 1 ? parts[1] : null;
                nationalId = parts.length > 2 ? parts[2] : null;
                pin = parts[3];
            } else {
                // fallback: last element is pin, preceding elements are nationalId/fullNames if present
                if (n >= 1) pin = parts[n - 1];
                if (n >= 2) nationalId = parts[n - 2];
                if (n >= 3) fullNames = parts[n - 3];
                if (n >= 4) externalUserId = parts[n - 4];
            }

            UserDTO userDTO = new UserDTO();
            if (phoneNumber != null && !phoneNumber.isEmpty()) userDTO.setPhoneNumber(phoneNumber);
            if (externalUserId != null && !externalUserId.isEmpty()) userDTO.setExternalUserId(externalUserId);
            if (fullNames != null && !fullNames.isEmpty()) userDTO.setFullNames(fullNames);
            if (nationalId != null && !nationalId.isEmpty()) userDTO.setNationalId(nationalId);
            if (pin != null && !pin.isEmpty()) userDTO.setPassword(pin);
            userDTO.setExternalStatus(Constants.ACTIVE);
            return userService.save(userDTO, Constants.USSD);
        } catch (Exception e) {
            logger.error("Error saving user from USSD onboarding data", e);
            return GenericResponse.error(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to save user", null);
        }
    }
    public GenericResponse<?> saveContactsDetails(String phoneNumber,String fullNames, String emailAddress) {
        try {
            LeadDTO leadDTO = new LeadDTO();
            leadDTO.setPhoneNumber(phoneNumber);
            leadDTO.setFullNames(fullNames);
            leadDTO.setEmail(emailAddress);
            return leadService.save(leadDTO);
        }catch (Exception e) {
            logger.error("Error saving user from USSD onboarding data", e);
            return GenericResponse.error(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to save user", null);
        }
    }
}
