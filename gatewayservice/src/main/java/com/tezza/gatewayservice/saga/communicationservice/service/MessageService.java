package com.tezza.gatewayservice.saga.communicationservice.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.communicationservice.criteria.MessageCriteria;
import com.tezza.gatewayservice.saga.communicationservice.dto.MessageDTO;
import com.tezza.gatewayservice.saga.userservice.dto.UserDTO;
import com.tezza.gatewayservice.saga.userservice.service.UserService;
import com.tezza.gatewayservice.shared.constants.Constants;
import com.tezza.gatewayservice.shared.constants.endpoints.CommunicationServiceEndpoints;
import com.tezza.gatewayservice.shared.exceptions.BadRequestException;
import com.tezza.gatewayservice.shared.exceptions.ForbiddenRequestException;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import com.tezza.gatewayservice.shared.utils.SecurityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tech.jhipster.service.filter.StringFilter;

import java.util.HashMap;
import java.util.Map;

import static com.tezza.gatewayservice.shared.utils.RequestUtils.getStringObjectHashMap;

@Service
public class MessageService {
    private static final Logger log = LoggerFactory.getLogger(MessageService.class);

    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;
    private final UserService userService;
    private final ObjectMapper objectMapper;

    public MessageService(BaseUrl baseUrl, HttpUtility httpUtility, UserService userService, ObjectMapper objectMapper) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
        this.userService = userService;
        this.objectMapper = objectMapper;
    }

    public GenericResponse save(MessageDTO request) {
        log.info("Saving message request for phoneNumber:{}", request.getPhoneNumber());
        return httpUtility.sendSyncPostRequest(
                baseUrl.communicationServiceBaseUrl() + CommunicationServiceEndpoints.MESSAGE_REQUESTS,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse update(Long id, MessageDTO request) {
        log.info("Updating message request with id {}: {}", id, request);
        return httpUtility.sendSyncPutRequest(
                baseUrl.communicationServiceBaseUrl() + CommunicationServiceEndpoints.MESSAGE_REQUESTS + "/" + id,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse findByCriteria(MessageCriteria criteria, Pageable pageable) {
        log.info("Finding message requests by criteria: {}, pageable: {}", criteria, pageable);
        MessageCriteria effectiveCriteria = criteria == null ? new MessageCriteria() : criteria;
        applyCustomerRestrictions(effectiveCriteria);
        Map<String, Object> queryParams = getStringObjectHashMap(effectiveCriteria, pageable);
        return httpUtility.sendSyncGetRequest(
                baseUrl.communicationServiceBaseUrl() + CommunicationServiceEndpoints.MESSAGE_REQUESTS,
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse countByCriteria(MessageCriteria criteria) {
        log.info("Counting message requests by criteria: {}", criteria);
        MessageCriteria effectiveCriteria = criteria == null ? new MessageCriteria() : criteria;
        applyCustomerRestrictions(effectiveCriteria);
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("criteria", effectiveCriteria);
        return httpUtility.sendSyncGetRequest(
                baseUrl.communicationServiceBaseUrl() + CommunicationServiceEndpoints.MESSAGE_REQUESTS + "/count",
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse findOne(Long id) {
        log.info("Finding message request by id: {}", id);
        GenericResponse response = httpUtility.sendSyncGetRequest(
                baseUrl.communicationServiceBaseUrl() + CommunicationServiceEndpoints.MESSAGE_REQUESTS + "/" + id,
                new HashMap<>(),
                GenericResponse.class
        );
        validateCustomerAccess(toMessageDTO(response));
        return response;
    }

    public GenericResponse delete(Long id) {
        log.info("Deleting message request by id: {}", id);
        return httpUtility.sendSyncDeleteRequest(
                baseUrl.communicationServiceBaseUrl() + CommunicationServiceEndpoints.MESSAGE_REQUESTS + "/" + id,
                GenericResponse.class
        );
    }

    public GenericResponse markAsRead(Long id) {
        log.info("Marking message request as read by id: {}", id);
        validateCustomerAccess(toMessageDTO(findOne(id)));
        return httpUtility.sendSyncPutRequest(
                baseUrl.communicationServiceBaseUrl()
                        + CommunicationServiceEndpoints.MESSAGE_REQUESTS
                        + "/" + id
                        + CommunicationServiceEndpoints.MESSAGE_READ,
                "",
                GenericResponse.class
        );
    }

    public GenericResponse markAllAsRead(String phoneNumber) {
        UserDTO currentUser = getCurrentUser();
        String effectivePhoneNumber = isCustomer(currentUser) ? currentUser.getPhoneNumber() : phoneNumber;
        log.info("Marking all message requests as read for phoneNumber: {}", effectivePhoneNumber);
        if (effectivePhoneNumber == null || effectivePhoneNumber.isBlank()) {
            throw new BadRequestException("Phone number must not be blank.");
        }
        return httpUtility.sendSyncPutRequest(
                baseUrl.communicationServiceBaseUrl()
                        + CommunicationServiceEndpoints.MESSAGE_REQUESTS
                        + CommunicationServiceEndpoints.MESSAGE_READ_ALL
                        + "?phoneNumber=" + effectivePhoneNumber,
                "",
                GenericResponse.class
        );
    }

    private void applyCustomerRestrictions(MessageCriteria criteria) {
        UserDTO currentUser = getCurrentUser();
        if (!isCustomer(currentUser)) {
            return;
        }

        StringFilter phoneNumberFilter = new StringFilter();
        phoneNumberFilter.setEquals(currentUser.getPhoneNumber());
        criteria.setPhoneNumber(phoneNumberFilter);

        StringFilter channelFilter = new StringFilter();
        channelFilter.setEquals(Constants.FCM);
        criteria.setChannel(channelFilter);
    }

    private void validateCustomerAccess(MessageDTO messageDTO) {
        UserDTO currentUser = getCurrentUser();
        if (!isCustomer(currentUser) || messageDTO == null) {
            return;
        }

        boolean ownsMessage = currentUser.getPhoneNumber() != null
                && currentUser.getPhoneNumber().equals(messageDTO.getPhoneNumber())
                && Constants.FCM.equalsIgnoreCase(messageDTO.getChannel());

        if (!ownsMessage) {
            throw new ForbiddenRequestException("You are not allowed to access this message.");
        }
    }

    private MessageDTO toMessageDTO(GenericResponse response) {
        if (response == null || response.getData() == null) {
            return null;
        }
        return objectMapper.convertValue(response.getData(), MessageDTO.class);
    }

    private UserDTO getCurrentUser() {
        String token = SecurityUtils.getCurrentUserJWT()
                .orElseThrow(() -> new BadRequestException("Authorization token is missing"));
        return userService.getUserDetails(token);
    }

    private boolean isCustomer(UserDTO userDTO) {
        return userDTO != null && userDTO.getUserType() != null
                && Constants.CUSTOMER.equalsIgnoreCase(userDTO.getUserType());
    }
}
