package com.tezza.userservice.service;

import com.tezza.userservice.criteria.CollateralRequestCriteria;
import com.tezza.userservice.dao.CollateralRequestDao;
import com.tezza.userservice.dao.UserDao;
import com.tezza.userservice.dto.CollateralRequestDTO;
import com.tezza.userservice.integration.dynamics.network.DynamicsRestClient;
import com.tezza.userservice.integration.dynamics.request.CollateralRequestBuilder;
import com.tezza.userservice.mapper.CollateralRequestMapper;
import com.tezza.userservice.model.CollateralRequest;
import com.tezza.userservice.shared.constants.Constants;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.specification.CollateralRequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@Service
public class CollateralRequestService {
    private static final Logger log = LoggerFactory.getLogger(CollateralRequestService.class);

    private final UserDao userDao;

    private final CollateralService collateralService;
    private final DynamicsRestClient dynamicsRestClient;
    private final CollateralRequestDao collateralRequestDao;
    private final CollateralRequestMapper collateralRequestMapper;
    private final CollateralRequestBuilder collateralRequestBuilder;


    public CollateralRequestService(CollateralRequestDao collateralRequestDao,
                                    CollateralRequestBuilder collateralRequestBuilder,
                                    CollateralRequestMapper collateralRequestMapper,
                                    DynamicsRestClient dynamicsRestClient,
                                    CollateralService collateralService,
                                    UserDao userDao) {
        this.userDao = userDao;
        this.collateralService = collateralService;
        this.dynamicsRestClient = dynamicsRestClient;
        this.collateralRequestDao = collateralRequestDao;
        this.collateralRequestMapper = collateralRequestMapper;
        this.collateralRequestBuilder = collateralRequestBuilder;
    }

    public ResponseEntity<?> save(CollateralRequestDTO collateralRequestDTO) {
        log.info("Saving collateral request for user: {}", collateralRequestDTO.getNationalId());
        if (collateralRequestDTO == null || collateralRequestDTO.getNationalId() == null) {
            log.error("CollateralRequestDTO is missing required fields: {}", collateralRequestDTO);
            throw new BadRequestException("CollateralRequestDTO is missing required fields.");
        }

        Boolean exists = userDao.existsByNationalId(collateralRequestDTO.getNationalId());
        if(!exists) {
            log.error("No user found with national ID: {}", collateralRequestDTO.getNationalId());
            throw new BadRequestException("No user found with the provided national ID.");
        }

        String requestBody = collateralRequestBuilder.build(collateralRequestDTO.getNationalId());
        log.info("CollateralRequestDTO: {}", requestBody);

        collateralRequestDTO.setRequestPayload(requestBody);
        collateralRequestDTO.setStatus(Constants.PENDING);

        CollateralRequest collateralRequest = collateralRequestMapper.toEntity(collateralRequestDTO);
        collateralRequest = collateralRequestDao.save(collateralRequest);
        CollateralRequestDTO savedCollateralRequestDTO = collateralRequestMapper.toDto(collateralRequest);

        return sendCollateralRequest(savedCollateralRequestDTO);
    }

    public ResponseEntity<?> sendCollateralRequest(CollateralRequestDTO collateralRequestDTO) throws BadRequestException {
        log.info("Sending collateral request to Dynamics for national ID: {}", collateralRequestDTO.getNationalId());

        ResponseEntity<?> response = dynamicsRestClient.sendRequest(collateralRequestDTO.getRequestPayload(), Constants.COLLATERALREQUEST);
        log.debug("Received response from Dynamics: {}", response);

        if (response == null || response.getBody() == null) {
            log.error("No response received from Dynamics.");

            CompletableFuture.runAsync(() -> {
                collateralRequestDTO.setStatus(Constants.FAILED);
                update(collateralRequestDTO);
            });

            return ResponseEntity.status(500).body("No response received from Dynamics.");
        }

        String responseBody = response.getBody().toString();

        if (response.getStatusCode().is2xxSuccessful()) {
            log.info("Onboarding request sent successfully for national ID: {}", collateralRequestDTO.getNationalId());

            CompletableFuture.runAsync(() -> {
                collateralRequestDTO.setResponsePayload(responseBody);
                collateralRequestDTO.setStatus(Constants.SUCCESS);
                update(collateralRequestDTO);
            });

            return collateralService.processResponse(responseBody, collateralRequestDTO);
        } else {
            log.error("Failed to send onboarding request: {}", response.getBody());

            CompletableFuture.runAsync(() -> {
                collateralRequestDTO.setResponsePayload(responseBody);
                collateralRequestDTO.setStatus(Constants.FAILED);
                update(collateralRequestDTO);
            });

            return ResponseEntity.status(response.getStatusCode()).body(response.getBody());
        }
    }

    public CollateralRequestDTO update(CollateralRequestDTO collateralRequestDTO) {
        CollateralRequest collateralRequest = collateralRequestMapper.toEntity(collateralRequestDTO);
        collateralRequest = collateralRequestDao.save(collateralRequest);

        return collateralRequestMapper.toDto(collateralRequest);
    }

    public Page<CollateralRequestDTO> findByCriteria(CollateralRequestCriteria criteria, Pageable pageable) {
        return collateralRequestDao.findAll(CollateralRequestSpecification.byCriteria(criteria), pageable)
                .map(collateralRequestMapper::toDto);
    }

    public Optional<CollateralRequestDTO> findOne(Long id) {
        return collateralRequestDao.findById(id).map(collateralRequestMapper::toDto);
    }

    public void delete(Long id) {
        collateralRequestDao.deleteById(id);
    }
}
