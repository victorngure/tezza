package com.tezza.gatewayservice.saga.ussdservice.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.userservice.criteria.UserCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.UserDTO;
import com.tezza.gatewayservice.saga.userservice.service.AuthService;
import com.tezza.gatewayservice.saga.userservice.service.UserService;
import com.tezza.gatewayservice.saga.ussdservice.dto.PinValidationResult;
import com.tezza.gatewayservice.shared.constants.endpoints.UserServiceEndpoints;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import com.tezza.gatewayservice.saga.userservice.dto.AuthRequestDTO;
import com.tezza.gatewayservice.saga.userservice.dto.AuthResponseDTO;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.saga.ussdservice.model.UssdSession;
import com.tezza.gatewayservice.shared.utils.SecurityUtils;
import com.tezza.gatewayservice.shared.utils.UssdInputTempData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import tech.jhipster.service.filter.StringFilter;

import java.util.List;
import java.util.Map;

@Service
public class UssdAuthService {
    private final Logger logger = LoggerFactory.getLogger(UssdAuthService.class);

    private final HttpUtility httpUtility;
    private final BaseUrl baseUrl;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final UssdInputTempData ussdInputTempData;
    private final AuthService authService;
    private final UserService userService;

    public UssdAuthService(HttpUtility httpUtility, BaseUrl baseUrl,
                           UssdInputTempData ussdInputTempData,
                           AuthService authService,
                           UserService userService) {
        this.httpUtility = httpUtility;
        this.baseUrl = baseUrl;
        this.ussdInputTempData = ussdInputTempData;
        this.authService = authService;
        this.userService = userService;
    }

    public PinValidationResult validatePin(UssdSession session, String passcode) {
        String msisdn = session.getMsisdn();

        if (msisdn == null || msisdn.isEmpty() || passcode == null) {
            return new PinValidationResult(false, "Invalid request", false);
        }

        try {
            AuthRequestDTO req = new AuthRequestDTO();
            req.setUsername(msisdn);
            req.setPassword(passcode.trim());

            GenericResponse<?> response = httpUtility.sendSyncPostRequest(
                    baseUrl.userServiceBaseUrl() + UserServiceEndpoints.AUTH,
                    req,
                    GenericResponse.class
            );

            if (response == null) {
                return new PinValidationResult(false, "Service unavailable", false);
            }

            if (response.getStatus() == null ||
                    !response.getStatus().equalsIgnoreCase("success")) {

                return new PinValidationResult(
                        false,
                        response.getMessage() != null ? response.getMessage() : "Authentication failed",
                        false
                );
            }

            Object data = response.getData();
            if (data == null) {
                return new PinValidationResult(false, "Invalid response from server", false);
            }

            AuthResponseDTO authResponse = (data instanceof AuthResponseDTO) ?
                    (AuthResponseDTO) data :
                    objectMapper.convertValue(data, AuthResponseDTO.class);

            if (authResponse == null || authResponse.getToken() == null || authResponse.getToken().isEmpty()) {
                return new PinValidationResult(false, "Invalid authentication token", false);
            }

            String token = authResponse.getToken();
            session.setUssdToken(token);
            session.setTempData(authResponse.getUserId());

            boolean resetPassword = authResponse.getResetPassword();

            return new PinValidationResult(true, "Success", resetPassword);

        } catch (Exception e) {
            logger.error("Error validating PIN for msisdn={}: {}", msisdn, e.getMessage(), e);

            Throwable cause = e;

            while (cause != null) {

                if (cause instanceof org.springframework.web.client.HttpClientErrorException ex) {

                    try {
                        String body = ex.getResponseBodyAsString();

                        logger.info("Raw response body: {}", body);

                        GenericResponse<?> errorResponse =
                                objectMapper.readValue(body, GenericResponse.class);

                        return new PinValidationResult(
                                false,
                                errorResponse.getMessage(),
                                false
                        );

                    } catch (Exception parseEx) {
                        logger.warn("Failed to parse HTTP error body: {}", parseEx.getMessage());
                    }
                }

                String msg = cause.getMessage();

                if (msg != null && msg.contains("responseCode")) {
                    try {
                        GenericResponse<?> errorResponse =
                                objectMapper.readValue(msg, GenericResponse.class);

                        return new PinValidationResult(
                                false,
                                errorResponse.getMessage(),
                                false
                        );
                    } catch (Exception ignore) {

                    }
                }
                cause = cause.getCause();
            }

            return new PinValidationResult(false, "System error occurred", false);
        }
    }

    public boolean changePassword(UssdSession session, String passcode) {

        String msisdn = session.getMsisdn();

        if (msisdn == null || msisdn.isEmpty() || passcode == null || passcode.isBlank()) {
            return false;
        }

        try {
            String token = session.getUssdToken();

            SecurityUtils.setAuthToken(token);
            getAuthInstance(token);

            UserCriteria criteria = new UserCriteria();
            StringFilter userIdFilter = new StringFilter();
            userIdFilter.setEquals(session.getTempData());
            criteria.setUserId(userIdFilter);

            GenericResponse<?> response =
                    userService.findByCriteria(criteria, PageRequest.of(0, 1));

            if (response == null || response.getData() == null) {
                return false;
            }

            Object data = response.getData();
            Long internalUserId = null;

            if (data instanceof List<?> list && !list.isEmpty()) {
                Object first = list.get(0);

                if (first instanceof Map<?, ?> map) {
                    Object id = map.get("id");

                    if (id instanceof Long) internalUserId = (Long) id;
                    else if (id instanceof Integer) internalUserId = ((Integer) id).longValue();
                    else if (id instanceof String s && !s.isBlank()) {
                        try { internalUserId = Long.valueOf(s); } catch (Exception ignored) {}
                    }
                }
            } else if (data instanceof Map<?, ?> wrapper) {
                Object content = wrapper.get("content");

                if (content instanceof List<?> list && !list.isEmpty()) {
                    Object first = list.get(0);

                    if (first instanceof Map<?, ?> map) {
                        Object id = map.get("id");

                        if (id instanceof Long) internalUserId = (Long) id;
                        else if (id instanceof Integer) internalUserId = ((Integer) id).longValue();
                        else if (id instanceof String s && !s.isBlank()) {
                            try { internalUserId = Long.valueOf(s); } catch (Exception ignored) {}
                        }
                    }
                }
            }

            if (internalUserId == null) {
                return false;
            }

            // Update password
            UserDTO userDTO = new UserDTO();
            userDTO.setFcmToken(token);
            userDTO.setPassword(passcode.trim());

            userService.updatePassword(internalUserId, userDTO);

            return true;

        } catch (Exception e) {
            logger.error("Error changing PIN for msisdn={}: {}", msisdn, e.getMessage(), e);
            return false;
        }
    }
    public void getAuthInstance(String ussdToken) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth instanceof UsernamePasswordAuthenticationToken upt) {
            upt.setDetails(ussdToken);
            SecurityContextHolder.getContext().setAuthentication(upt);
        }
    }
}
