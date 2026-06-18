package com.tezza.userservice.service;

import com.tezza.userservice.criteria.OnboardingCriteria;
import com.tezza.userservice.dao.OnboardingDao;
import com.tezza.userservice.dao.UserDao;
import com.tezza.userservice.dto.OnboardingDTO;
import com.tezza.userservice.dto.UserDTO;
import com.tezza.userservice.integration.dynamics.network.DynamicsRestClient;
import com.tezza.userservice.integration.dynamics.response.OnboardingResponseBuilder;
import com.tezza.userservice.mapper.OnboardingMapper;
import com.tezza.userservice.model.Onboarding;
import com.tezza.userservice.shared.constants.Constants;
import com.tezza.userservice.integration.dynamics.request.OnboardingRequestBuilder;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.shared.util.PeriodValidator;
import com.tezza.userservice.shared.util.PhoneNumberCleaner;
import com.tezza.userservice.shared.util.SanitizeStringUtil;
import com.tezza.userservice.shared.util.StringMasker;
import com.tezza.userservice.specification.OnboardingSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;

@Service
public class OnboardingService {
    private static final Logger log = LoggerFactory.getLogger(OnboardingService.class);

    private final UserDao userDao;
    private final OnboardingDao onboardingDao;
    private final DynamicsRestClient dynamicsRestClient;
    private final OnboardingMapper onboardingMapper;
    private final OnboardingRequestBuilder onboardingRequestBuilder;
    private final OnboardingResponseBuilder onboardingResponseBuilder;

    public OnboardingService(UserDao userDao,
                             OnboardingDao onboardingDao,
                             DynamicsRestClient dynamicsRestClient,
                             OnboardingMapper onboardingMapper,
                             OnboardingRequestBuilder onboardingRequestBuilder,
                             OnboardingResponseBuilder onboardingResponseBuilder) {
        this.userDao = userDao;
        this.onboardingDao = onboardingDao;
        this.dynamicsRestClient = dynamicsRestClient;
        this.onboardingMapper = onboardingMapper;
        this.onboardingRequestBuilder = onboardingRequestBuilder;
        this.onboardingResponseBuilder = onboardingResponseBuilder;
    }

    public ResponseEntity<?> save(OnboardingDTO onboardingDTO) {
        if (onboardingDTO == null || onboardingDTO.getNationalId() == null) {
            log.error("UserDTO is missing required fields: {}", onboardingDTO);
            throw new BadRequestException("Invalid national id.");
        }

        Boolean exists = userDao.existsByNationalId(onboardingDTO.getNationalId());
        if(exists) {
            log.error("User with national ID {} already exists.", onboardingDTO.getNationalId());
            throw new BadRequestException("User with this national ID already exists.");
        }

        String requestBody = onboardingRequestBuilder.build(onboardingDTO.getNationalId());
        log.debug("Generated request body for onboarding: {}", requestBody);

        onboardingDTO.setRequestPayload(requestBody);
        onboardingDTO.setStatus(Constants.PENDING);

        Onboarding onboarding = onboardingMapper.toEntity(onboardingDTO);
        onboarding = onboardingDao.save(onboarding);
        OnboardingDTO savedOnboardingDTO = onboardingMapper.toDto(onboarding);

        return sendOnboardingRequest(savedOnboardingDTO);
    }

    @Transactional(readOnly = true)
    public Page<OnboardingDTO> findByCriteria(OnboardingCriteria criteria, Pageable pageable) {
        Specification<Onboarding> specification = OnboardingSpecification.byCriteria(criteria);
        return onboardingDao.findAll(specification, pageable)
                .map(onboardingMapper::toDto);
    }

    public ResponseEntity<?> sendOnboardingRequest(OnboardingDTO onboardingDTO) {
        log.debug("Sending onboarding request to Dynamics: {}", onboardingDTO);

        ResponseEntity<?> response = dynamicsRestClient.sendRequest(onboardingDTO.getRequestPayload(), Constants.KYCREQUEST);
        log.debug("Received response from Dynamics: {}", response);

        if (response == null || response.getBody() == null) {
            log.error("No response received from Dynamics.");
            return ResponseEntity.status(500).body("No response received from Dynamics.");
        }

        if (response.getStatusCode().is2xxSuccessful()) {
            log.info("Onboarding request sent successfully for national ID: {}", onboardingDTO.getNationalId());
            
            return processResponse(response.getBody().toString(), onboardingDTO);
        } else {
            log.error("Failed to send onboarding request: {}", response.getBody());

            onboardingDTO.setResponsePayload(response.getBody().toString());
            onboardingDTO.setStatus(Constants.FAILED);
            update(onboardingDTO);

            return ResponseEntity.status(response.getStatusCode()).body(response.getBody());
        }
    }

    public OnboardingDTO update(OnboardingDTO onboardingDTO) {
        Onboarding onboarding = onboardingMapper.toEntity(onboardingDTO);
        onboarding = onboardingDao.save(onboarding);

        return onboardingMapper.toDto(onboarding);
    }

    public ResponseEntity<?> processResponse(String response, OnboardingDTO onboardingDTO) {
        log.debug("Processing successful response for onboarding: {}", onboardingDTO.getNationalId());
        UserDTO userDto = onboardingResponseBuilder.parseResponse(response, Constants.KYCREQUEST);

        if(userDto == null) {
            log.error("Account not found");
            return ResponseEntity.status(404).body("Account not found");
        }
        
        if(!userDto.getExternalStatus().equalsIgnoreCase(Constants.ACTIVE)) {
            onboardingDTO.setResponsePayload(response);
            onboardingDTO.setStatus(Constants.REJECTED);
            update(onboardingDTO);
            
            log.error("User onboarding failed with status: {}", userDto.getExternalStatus());
            throw new BadRequestException("User onboarding failed with status: " + userDto.getExternalStatus());
        }

        String phoneNumber = PhoneNumberCleaner.clean(userDto.getPhoneNumber());
        String fullNames = SanitizeStringUtil.sanitizeString(userDto.getFullNames());

        onboardingDTO.setExternalUserId(userDto.getExternalUserId());
        onboardingDTO.setPhoneNumber(phoneNumber);
        onboardingDTO.setFullNames(fullNames);
        onboardingDTO.setBranch(userDto.getBranch());

        onboardingDTO.setExternalStatus(userDto.getExternalStatus());
        onboardingDTO.setResponsePayload(response);
        onboardingDTO.setStatus(Constants.PENDING_VERIFICATION);
        update(onboardingDTO);

        HashMap<String, String> phonenumberResponse = new HashMap<>();
        phonenumberResponse.put("phoneNumber", StringMasker.mask(phoneNumber, 3, 2));

        return ResponseEntity.ok(phonenumberResponse);
    }

    public HashMap<String, String> validate(OnboardingDTO onboardingDTO) {
        log.info("Validating onboarding request for national ID: {}", onboardingDTO.getNationalId());

        if(onboardingDTO == null || onboardingDTO.getNationalId() == null || onboardingDTO.getPhoneNumber() == null) {
            log.error("OnboardingDTO is missing required fields: {}", onboardingDTO);
            throw new BadRequestException("Invalid onboarding validation request.");
        }

        Onboarding onboarding = onboardingDao.findTopByPhoneNumberAndNationalIdAndStatusOrderByCreatedAtDesc
                (onboardingDTO.getPhoneNumber(), onboardingDTO.getNationalId(), Constants.PENDING_VERIFICATION)
                .orElseThrow(() -> new BadRequestException("Error occurred with onboarding request."));

        onboarding.setStatus(Constants.SUCCESS);
        update(onboardingMapper.toDto(onboarding));

        HashMap<String, String> response = new HashMap<>();
        response.put("externalUserId", onboarding.getExternalUserId());
        response.put("fullNames", onboarding.getFullNames());
        response.put("phoneNumber", onboarding.getPhoneNumber());
        response.put("externalStatus", onboarding.getExternalStatus());
        response.put("nationalId", onboarding.getNationalId());

        return response;
    }

    public OnboardingDTO verify(UserDTO userDTO) {
        if(userDTO == null || userDTO.getNationalId() == null || userDTO.getPhoneNumber() == null) {
            log.error("UserDTO is missing required fields: {}", userDTO);
            throw new BadRequestException("An error occurred while processing the request.");
        }

        log.debug("Verifying onboarding request for user: {}", userDTO.getPhoneNumber());
        Onboarding onboarding = onboardingDao.findTopByPhoneNumberAndNationalIdAndStatusOrderByCreatedAtDesc(
                userDTO.getPhoneNumber(),
                        userDTO.getNationalId(),
                        Constants.SUCCESS)
                .orElse(null);

        if (onboarding == null) {
            log.error("No onboarding request found for phone number: {} and national ID: {}",
                    userDTO.getPhoneNumber(), userDTO.getNationalId());
            throw new BadRequestException("An error occurred while processing the request.");
        }

        if(PeriodValidator.olderThan24Hours(onboarding.getCreatedAt())) {
            log.error("Onboarding request is older than 24 hours: {}", onboarding.getCreatedAt());
            throw new BadRequestException("An error occurred while processing the request.");
        }

        return onboardingMapper.toDto(onboarding);
    }
}
