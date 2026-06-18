package com.tezza.userservice.service;

import com.tezza.userservice.criteria.LoanHistoryRequestCriteria;
import com.tezza.userservice.dao.LoanHistoryRequestDao;
import com.tezza.userservice.dao.UserDao;
import com.tezza.userservice.dto.LoanHistoryRequestDTO;
import com.tezza.userservice.integration.dynamics.network.DynamicsRestClient;
import com.tezza.userservice.integration.dynamics.request.LoanHistoryRequestBuilder;
import com.tezza.userservice.mapper.LoanHistoryRequestMapper;
import com.tezza.userservice.model.LoanHistoryRequest;
import com.tezza.userservice.shared.constants.Constants;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.specification.LoanHistoryRequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@Service
public class LoanHistoryRequestService {
    private static final Logger log = LoggerFactory.getLogger(LoanHistoryRequestService.class);

    private final LoanHistoryRequestBuilder loanHistoryRequestBuilder;
    private final LoanHistoryRequestMapper loanHistoryRequestMapper;
    private final LoanHistoryRequestDao loanHistoryRequestDao;
    private final LoanHistoryService loanHistoryService;
    private final DynamicsRestClient dynamicsRestClient;
    private final UserDao userDao;

    public LoanHistoryRequestService(
            LoanHistoryRequestBuilder loanHistoryRequestBuilder,
            LoanHistoryRequestMapper loanHistoryRequestMapper,
            LoanHistoryRequestDao loanHistoryRequestDao,
            LoanHistoryService loanHistoryService,
            DynamicsRestClient dynamicsRestClient,
            UserDao userDao
    ) {
        this.loanHistoryRequestBuilder = loanHistoryRequestBuilder;
        this.loanHistoryRequestMapper = loanHistoryRequestMapper;
        this.loanHistoryRequestDao = loanHistoryRequestDao;
        this.loanHistoryService = loanHistoryService;
        this.dynamicsRestClient = dynamicsRestClient;
        this.userDao = userDao;
    }

    public ResponseEntity<?> save(LoanHistoryRequestDTO loanHistoryRequestDTO) {
        log.info("Saving loan history request for user: {}", loanHistoryRequestDTO.getNationalId());

        if (loanHistoryRequestDTO == null || loanHistoryRequestDTO.getNationalId() == null) {
            log.error("LoanHistoryRequestDTO is missing required fields: {}", loanHistoryRequestDTO);
            throw new BadRequestException("LoanHistoryRequestDTO is missing required fields.");
        }

        Boolean exists = userDao.existsByNationalId(loanHistoryRequestDTO.getNationalId());
        if (!exists) {
            log.error("No user found with national ID: {}", loanHistoryRequestDTO.getNationalId());
            throw new BadRequestException("No user found with the provided national ID.");
        }

        String requestBody = loanHistoryRequestBuilder.build(loanHistoryRequestDTO.getNationalId());
        log.info("LoanHistoryRequestDTO: {}", requestBody);

        loanHistoryRequestDTO.setRequestPayload(requestBody);
        loanHistoryRequestDTO.setStatus(Constants.PENDING);

        LoanHistoryRequest loanHistoryRequest = loanHistoryRequestMapper.toEntity(loanHistoryRequestDTO);
        loanHistoryRequest = loanHistoryRequestDao.save(loanHistoryRequest);
        loanHistoryRequestDTO = loanHistoryRequestMapper.toDto(loanHistoryRequest);

        return sendLoanHistoryRequest(loanHistoryRequestDTO);
    }

    public ResponseEntity<?> sendLoanHistoryRequest(LoanHistoryRequestDTO loanHistoryRequestDTO) throws BadRequestException {
        log.info("Sending loan history request: {}", loanHistoryRequestDTO);

        ResponseEntity<?> response = dynamicsRestClient.sendRequest(loanHistoryRequestDTO.getRequestPayload(), Constants.LOANHISTORYREQUEST);
        log.debug("Received response from Dynamics: {}", response);

        if (response == null || response.getBody() == null) {
            log.error("No response received from Dynamics.");

            CompletableFuture.runAsync(() -> {
                loanHistoryRequestDTO.setStatus(Constants.FAILED);
                update(loanHistoryRequestDTO);
            });

            return ResponseEntity.status(500).body("No response received from Dynamics.");
        }

        String responseBody = response.getBody().toString();

        if (response.getStatusCode().is2xxSuccessful()) {
            log.info("Loan history request successful: {}", responseBody);

            CompletableFuture.runAsync(() -> {
                loanHistoryRequestDTO.setStatus(Constants.SUCCESS);
                loanHistoryRequestDTO.setResponsePayload(responseBody);
                update(loanHistoryRequestDTO);
            });

            return loanHistoryService.processResponse(responseBody, loanHistoryRequestDTO);
        } else {
            log.error("Loan history request failed for national ID: {}. Response: {}", loanHistoryRequestDTO.getNationalId(), responseBody);

            CompletableFuture.runAsync(() -> {
                loanHistoryRequestDTO.setStatus(Constants.FAILED);
                loanHistoryRequestDTO.setResponsePayload(responseBody);
                update(loanHistoryRequestDTO);
            });

            return ResponseEntity.status(response.getStatusCode()).body(responseBody);
        }
    }

    public LoanHistoryRequestDTO update(LoanHistoryRequestDTO loanHistoryRequestDTO) {
        LoanHistoryRequest loanHistoryRequest = loanHistoryRequestMapper.toEntity(loanHistoryRequestDTO);
        loanHistoryRequest = loanHistoryRequestDao.save(loanHistoryRequest);
        return loanHistoryRequestMapper.toDto(loanHistoryRequest);
    }

    public Page<LoanHistoryRequestDTO> findByCriteria(LoanHistoryRequestCriteria criteria, Pageable pageable) {
        return loanHistoryRequestDao.findAll(LoanHistoryRequestSpecification.byCriteria(criteria), pageable)
                .map(loanHistoryRequestMapper::toDto);
    }

    public Optional<LoanHistoryRequestDTO> findOne(Long id) {
        return loanHistoryRequestDao.findById(id).map(loanHistoryRequestMapper::toDto);
    }

    public void delete(Long id) {
        loanHistoryRequestDao.deleteById(id);
    }
}