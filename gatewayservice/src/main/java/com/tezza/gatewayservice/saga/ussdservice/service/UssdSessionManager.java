package com.tezza.gatewayservice.saga.ussdservice.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tezza.gatewayservice.saga.userservice.criteria.UserCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.AuthRequestDTO;
import com.tezza.gatewayservice.saga.userservice.dto.AuthResponseDTO;
import com.tezza.gatewayservice.saga.userservice.dto.UserDTO;
import com.tezza.gatewayservice.saga.userservice.service.AuthService;
import com.tezza.gatewayservice.saga.userservice.service.UserService;
import com.tezza.gatewayservice.shared.exceptions.BadRequestException;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.saga.ussdservice.dao.UssdSessionDao;
import com.tezza.gatewayservice.saga.ussdservice.model.UssdSession;
import com.tezza.gatewayservice.shared.utils.SecurityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.springframework.security.core.context.SecurityContextHolder;
import tech.jhipster.service.filter.StringFilter;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.*;

@Component
public class UssdSessionManager {

    private static final Logger logger = LoggerFactory.getLogger(UssdSessionManager.class);

    private final UssdAuthService ussdAuthService;
    private final UssdSessionDao ussdSessionDao;
    private final UserService userService;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final AuthService authService;

    @Value("${USSD_USERNAME}")
    private String ussdUsername;

    @Value("${USSD_PASSWORD}")
    private String ussdPassword;

    @Value("${USSD_SESSION_EXPIRY}")
    private int ussdSessionExpiry;

    public UssdSessionManager(UssdAuthService ussdAuthService, UssdSessionDao ussdSessionDao, UserService userService,
                              AuthService authService) {
        this.ussdAuthService = ussdAuthService;
        this.ussdSessionDao = ussdSessionDao;
        this.userService = userService;
        this.authService = authService;
    }

    public UssdSession getOrSaveSession(String sessionId, String msisdn, String expiryPeriod) {
        Optional<UssdSession> existing = ussdSessionDao.findBySessionId(sessionId);
        LocalDateTime now = LocalDateTime.now(ZoneOffset.UTC);
        if (existing.isPresent()) {
            UssdSession sess = existing.get();

            // If session has expired, mark it as ended and return it
            if (sess.getExpiresAt() != null && sess.getExpiresAt().isBefore(now)) {
                String history = sess.getStateHistory();
                history = (history == null || history.isEmpty()) ? "EXPIRED" : history + ">EXPIRED";
                sess.setStateHistory(history);
                sess.setCurrentState("END");
                sess.setExpiresAt(now.plusSeconds(ussdSessionExpiry));
                ussdSessionDao.save(sess);
                return sess;
            }
            return sess;
        }

        // create new session
        UssdSession session = new UssdSession();
        session.setSessionId(sessionId);
        session.setMsisdn(msisdn);
        session.setCurrentState("START");
        session.setStateHistory("START");
        session.setPhoneChecked(null);
        session.setAuthRequired(false);
        session.setExpiresAt(now.plusSeconds(ussdSessionExpiry));
        ussdSessionDao.save(session);
        return session;
    }

    public void updateSession(UssdSession session, String newState) {
        LocalDateTime now = LocalDateTime.now(ZoneOffset.UTC);

        String history = session.getStateHistory();
        history = (history == null || history.isEmpty()) ? newState : history + ">" + newState;
        session.setStateHistory(history);
        session.setCurrentState(newState);
        // extend expiry when user interacts
        session.setExpiresAt(now.plusSeconds(ussdSessionExpiry));
        ussdSessionDao.save(session);
    }
    public boolean checkUserByPhoneNumber(String phoneNumber) {
        if (phoneNumber == null) {
            logger.debug("Invalid or empty phone number provided to checkUserByPhoneNumber: '{}'", phoneNumber);
            return false;
        }

        logger.debug("checkUserByPhoneNumber - start: msisdn={}", phoneNumber);

        Pageable pageable = PageRequest.of(0, 1);

        UserCriteria criteria = new UserCriteria();
        StringFilter phoneFilter = new StringFilter();
        phoneFilter.setEquals(phoneNumber);
        criteria.setPhoneNumber(phoneFilter);

        GenericResponse<?> response;
        String token;
        try {
            // Acquire a fresh service token for this request (no in-memory caching)
            token = generateTempToken();
            if (token == null || token.isEmpty()) {
                logger.error("Unable to obtain service token to query users for msisdn={}", phoneNumber);
                return false;
            }

            SecurityUtils.setAuthToken(token);
            ussdAuthService.getAuthInstance(token);
            response = userService.findByCriteria(criteria, pageable);
            logger.debug("userQueryService.findByCriteria returned status={}, message={}", response == null ? null : response.getStatus(), response == null ? null : response.getMessage());
        } catch (Exception e) {
            logger.error("Error calling userQueryService.findByCriteria for msisdn={}: {}", phoneNumber, e.getMessage(), e);
            return false;
        } finally {
            // Clear the SecurityContext to avoid leaking the token
            SecurityContextHolder.clearContext();
        }

        if (response == null) {
            logger.debug("userQueryService returned null response for msisdn={}", phoneNumber);
            return false;
        }

        // If the response has an explicit status field, prefer checking it.
        if (response.getStatus() != null && response.getStatus().equalsIgnoreCase("error")) {
            logger.warn("userQueryService returned error status for msisdn={}: {}", phoneNumber, response.getMessage());
            return false;
        }

        Object data = response.getData();
        if (data == null) {
            logger.debug("userQueryService returned no data for msisdn={}", phoneNumber);
            return false;
        }

        try {
            // Case A: data is a map with a 'content' list (typical pageable response)
            if (data instanceof Map<?, ?> map) {
                Object content = map.get("content");
                if (content instanceof List) {
                    boolean exists = !((List<?>) content).isEmpty();
                    logger.debug("checkUserByPhoneNumber - msisdn={}, content list size={}, exists={}", phoneNumber, ((List<?>) content).size(), exists);
                    return exists;
                }

                // Some responses include totalElements or total; check these as a fallback
                Object totalElements = map.get("totalElements");
                if (totalElements instanceof Number) {
                    return ((Number) totalElements).longValue() > 0;
                }

                // Maybe data itself is a user object encoded as a map
                if (map.containsKey("userId") || map.containsKey("username") || map.containsKey("phoneNumber")) {
                    logger.debug("checkUserByPhoneNumber - data map looks like a single user for msisdn={}", phoneNumber);
                    return true;
                }
            }

            // Case B: data is a list
            if (data instanceof List) {
                return !((List<?>) data).isEmpty();
            }

            // As a last resort, try mapping to UserDTO. This should be rare because most responses include 'content' or 'totalElements'.
            try {
                UserDTO maybeUser = objectMapper.convertValue(data, UserDTO.class);
                if (maybeUser != null && (maybeUser.getUserId() != null || maybeUser.getUsername() != null)) {
                    logger.debug("checkUserByPhoneNumber - converted data to UserDTO for msisdn={}, userId={}", phoneNumber, maybeUser.getUserId());
                    return true;
                }
            } catch (Exception ignore) {
                // ignore mapping errors — we already covered likely shapes above
            }
        } catch (Exception e) {
            logger.warn("Failed to interpret userQueryService response for msisdn={}: {}", phoneNumber, e.getMessage());
        }

        logger.debug("checkUserByPhoneNumber - end: msisdn={}, exists=false", phoneNumber);
        return false;
    }
    public String generateTempToken() {
        AuthRequestDTO authRequestDTO = new AuthRequestDTO();
        authRequestDTO.setUsername(ussdUsername);
        authRequestDTO.setPassword(ussdPassword);

        GenericResponse<?> response = authService.authenticateAdmin(authRequestDTO);

        if (response == null || response.getStatus() == null || !response.getStatus().equalsIgnoreCase("success")) {
            logger.error("Failed to authenticate USSD service user. response={}", response);
            return null;
        }

        Object data = response.getData();
        if (data == null) {
            logger.error("Authentication response contained no data");
            return null;
        }

        try {
            AuthResponseDTO authResponse = (data instanceof AuthResponseDTO)
                    ? (AuthResponseDTO) data
                    : objectMapper.convertValue(data, AuthResponseDTO.class);

            if (authResponse == null || authResponse.getToken() == null || authResponse.getToken().isEmpty()) {
                logger.error("No token present in authentication response: {}", authResponse);
                return null;
            }

            return authResponse.getToken();
        } catch (Exception e) {
            logger.error("Failed to extract token from authentication response", e);
            return null;
        }
    }

    public void validateUssdSession(String phoneNumber) {
        logger.info("Validating USSD session for phone number: {}", phoneNumber);

        LocalDateTime oneMinuteAgo = LocalDateTime.now().minusMinutes(1);

        boolean sessionExists = ussdSessionDao.existsByMsisdnAndModifiedAtAfter(phoneNumber, oneMinuteAgo);

        if (!sessionExists) {
            logger.info("USSD session has expired for phone number: {}", phoneNumber);
            throw new BadRequestException("Unable to validate session.");
        }

        logger.info("USSD session is valid for phone number: {}", phoneNumber);
    }
}

