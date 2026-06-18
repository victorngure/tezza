package com.tezza.gatewayservice.saga.userservice.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.userservice.criteria.UserCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.UserDTO;
import com.tezza.gatewayservice.saga.ussdservice.dao.UssdSessionDao;
import com.tezza.gatewayservice.security.JwtUtil;
import com.tezza.gatewayservice.shared.constants.Constants;
import com.tezza.gatewayservice.shared.constants.endpoints.UserServiceEndpoints;
import com.tezza.gatewayservice.shared.exceptions.BadRequestException;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.pagination.PagedResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tech.jhipster.service.filter.StringFilter;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import static com.tezza.gatewayservice.shared.utils.RequestUtils.getStringObjectHashMap;

@Service
public class UserService {
    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    private final JwtUtil jwtUtil;
    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;
    private final ObjectMapper objectMapper;
    private final UssdSessionDao ussdSessionDao;
    //private final UssdSessionManager ussdSessionManager;
    
    public UserService(
            JwtUtil jwtUtil,
            BaseUrl baseUrl,
            HttpUtility httpUtility,
            ObjectMapper objectMapper,
            //UssdSessionManager ussdSessionManager
            UssdSessionDao ussdSessionDao) {
        this.jwtUtil = jwtUtil;
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
        this.objectMapper = objectMapper;
        //this.ussdSessionManager = ussdSessionManager;
        this.ussdSessionDao = ussdSessionDao;
    }

    public GenericResponse save(@Valid UserDTO request, String channel) {
        if (channel == null || channel.isEmpty()) {
            log.info("channel is missing in the user creation request.");

            request.setStatus(Constants.PENDING_VERIFICATION);
        }
        else if(channel.equalsIgnoreCase(Constants.USSD)) {
            log.info("ussd channel detected, validating session for phone number: {}", request.getPhoneNumber());

            validateUssdSession(request.getPhoneNumber());
            request.setStatus(Constants.ACTIVE);
        }

        return httpUtility.sendSyncPostRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USERS, request, GenericResponse.class);
    }

    public GenericResponse saveAdmin(@Valid UserDTO request) {
        return httpUtility.sendSyncPostRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USERS + "/admin", request, GenericResponse.class);
    }

    public GenericResponse updateDetails(Long id, @Valid UserDTO request) {
        return httpUtility.sendSyncPutRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USERS + "/" + id + UserServiceEndpoints.USER_DETAILS,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse unblock(Long id) {
        return httpUtility.sendSyncPutRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USERS + "/" + id + UserServiceEndpoints.USER_UNBLOCK,
                new HashMap<>(),
                GenericResponse.class
        );
    }

    public GenericResponse updateCanApplyLoan(Long id, UserDTO request) {
        return httpUtility.sendSyncPutRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USERS + "/" + id + UserServiceEndpoints.USER_LOAN_APPLICATION,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse updateActivationStatus(Long id, UserDTO request) {
        return httpUtility.sendSyncPutRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USERS + "/" + id + UserServiceEndpoints.USER_ACTIVATION,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse deactivateUser() {
        return httpUtility.sendSyncPutRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USERS + UserServiceEndpoints.USER_DEACTIVATION,
                new HashMap<>(),
                GenericResponse.class
        );
    }

    public GenericResponse updatePassword(Long id, UserDTO request) {
        return httpUtility.sendSyncPutRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USERS + "/" + id + UserServiceEndpoints.USER_PASSWORD,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse findByCriteria(UserCriteria criteria, Pageable pageable) {
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USERS, queryParams, GenericResponse.class);
    }

    public GenericResponse countByCriteria(UserCriteria criteria) {
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("criteria", criteria);

        return httpUtility.sendSyncGetRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USERS + "/count", queryParams, GenericResponse.class);
    }

    public GenericResponse findOne(Long id) {
        return httpUtility.sendSyncGetRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USERS + "/" + id, new HashMap<>(), GenericResponse.class);
    }

    public GenericResponse delete(Long id) {
        return httpUtility.sendSyncDeleteRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USERS + "/" + id, GenericResponse.class);
    }

    public GenericResponse getUserProfile(String nationalId) {
        log.info("Fetching user profile for national ID: {}", nationalId);

        return httpUtility.sendSyncGetRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.USERS + "/" + nationalId + "/profile",
                new HashMap<>(),
                GenericResponse.class);
    }

    public UserDTO getUserDetails(String token) {
        log.info("Getting user details from token");

        String username = jwtUtil.extractUsername(token);

        if(username == null || username.isEmpty()) {
            log.error("Invalid token: username not found");
            throw new BadRequestException("Invalid token: username not found");
        }

        UserCriteria criteria = new UserCriteria();
        StringFilter filter = new StringFilter();
        filter.setEquals(username);
        criteria.setUsername(filter);
        criteria.setDistinct(true);

        GenericResponse response = findByCriteria(criteria, Pageable.unpaged());
        if(response == null || response.getData() == null) {
            log.error("User not found for username: {}", username);
            throw new BadRequestException("User not found for username: " + username);
        }

        PagedResponse<UserDTO> users = objectMapper.convertValue(
                response.getData(),
                new TypeReference<PagedResponse<UserDTO>>() {}
        );

        if(users == null || users.getContent().isEmpty()) {
            log.error("User not found for username: {}", username);
            throw new BadRequestException("User not found for username: " + username);
        }

        log.info("Get user from token result: {}", users.getContent().get(0));
        return users.getContent().get(0);
    }
    public void validateUssdSession(String phoneNumber) {
        log.info("Validating USSD session for phone number: {}", phoneNumber);

        LocalDateTime oneMinuteAgo = LocalDateTime.now().minusMinutes(1);

        boolean sessionExists = ussdSessionDao.existsByMsisdnAndModifiedAtAfter(phoneNumber, oneMinuteAgo);

        if (!sessionExists) {
            log.info("USSD session has expired for phone number: {}", phoneNumber);
            throw new BadRequestException("Unable to validate session.");
        }

        log.info("USSD session is valid for phone number: {}", phoneNumber);
    }
}
