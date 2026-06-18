package com.mwananchigo.dispatcher.service;

import com.mwananchigo.dispatcher.dao.B2CDisbursementRequestDao;
import com.mwananchigo.dispatcher.criteria.B2CDisbursementRequestCriteria;
import com.mwananchigo.dispatcher.dto.B2CDisbursementRequestDTO;
import com.mwananchigo.dispatcher.dto.B2CTransactionDTO;
import com.mwananchigo.dispatcher.integration.dynamics.network.DynamicsRestClient;
import com.mwananchigo.dispatcher.integration.dynamics.request.B2CDisbursementRequestBuilder;
import com.mwananchigo.dispatcher.integration.dynamics.response.B2CDisbursementResponseBuilder;
import com.mwananchigo.dispatcher.mapper.B2CDisbursementRequestMapper;
import com.mwananchigo.dispatcher.model.B2CDisbursementRequest;
import com.mwananchigo.dispatcher.shared.constants.Constants;
import com.mwananchigo.dispatcher.shared.util.DateParser;
import com.mwananchigo.dispatcher.specification.B2CDisbursementRequestSpecification;
import org.apache.coyote.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@Service
public class B2CDisbursementRequestService {
    private static final Logger log = LoggerFactory.getLogger(B2CDisbursementRequestService.class);

    private final DynamicsRestClient dynamicsRestClient;
    private final B2CTransactionService b2CTransactionService;
    private final B2CDisbursementRequestDao b2CDisbursementRequestDao;
    private final B2CDisbursementRequestMapper b2CDisbursementRequestMapper;
    private final B2CDisbursementRequestBuilder b2CDisbursementRequestBuilder;
    private final B2CDisbursementResponseBuilder b2CDisbursementResponseBuilder;

    public B2CDisbursementRequestService(
            DynamicsRestClient dynamicsRestClient,
            B2CTransactionService b2CTransactionService,
            B2CDisbursementRequestDao b2CDisbursementRequestDao,
            B2CDisbursementRequestMapper b2CDisbursementRequestMapper,
            B2CDisbursementRequestBuilder b2CDisbursementRequestBuilder,
            B2CDisbursementResponseBuilder b2CDisbursementResponseBuilder) {
        this.dynamicsRestClient = dynamicsRestClient;
        this.b2CTransactionService = b2CTransactionService;
        this.b2CDisbursementRequestDao = b2CDisbursementRequestDao;
        this.b2CDisbursementRequestMapper = b2CDisbursementRequestMapper;
        this.b2CDisbursementRequestBuilder = b2CDisbursementRequestBuilder;
        this.b2CDisbursementResponseBuilder = b2CDisbursementResponseBuilder;
    }

    public void prepareRequest() {
        log.info("B2C Disbursement Request Service - Preparing to save B2C disbursement request");

        String currentDate = DateParser.todayIsoDate();
        String requestPayload = b2CDisbursementRequestBuilder.build(currentDate);

        B2CDisbursementRequestDTO b2CDisbursementRequestDTO = new B2CDisbursementRequestDTO();

        b2CDisbursementRequestDTO.setDate(currentDate);
        b2CDisbursementRequestDTO.setRequestPayload(requestPayload);
        b2CDisbursementRequestDTO.setStatus(Constants.PENDING);

        save(b2CDisbursementRequestDTO);
    }

    public B2CDisbursementRequestDTO save(B2CDisbursementRequestDTO dto) {
        log.info("Saving B2C disbursement request.");

        var entity = b2CDisbursementRequestMapper.toEntity(dto);
        entity = b2CDisbursementRequestDao.save(entity);

        dto = b2CDisbursementRequestMapper.toDto(entity);

        sendB2CDisbursementRequest(dto);
        return dto;
    }

    public B2CDisbursementRequestDTO update(Long id, B2CDisbursementRequestDTO dto) {
        if (id == null) {
            log.error("B2C disbursement request ID must not be null for update.");
            throw new IllegalArgumentException("B2C disbursement request ID must not be null for update.");
        }
        if(!b2CDisbursementRequestDao.existsById(id)) {
            log.error("B2C disbursement request with id {} not found for update.", id);
            throw new IllegalArgumentException("B2C disbursement request not found.");
        }
        var entity = b2CDisbursementRequestMapper.toEntity(dto);
        entity = b2CDisbursementRequestDao.save(entity);

        log.info("Updated B2C disbursement request with id: {}", id);
        return b2CDisbursementRequestMapper.toDto(entity);
    }

    public void sendB2CDisbursementRequest(B2CDisbursementRequestDTO b2CDisbursementRequestDTO) {
        log.info("Sending B2C disbursement request to Dynamics.");

        ResponseEntity<?> response = dynamicsRestClient.sendRequest(b2CDisbursementRequestDTO.getRequestPayload(), Constants.B2C_PAYBILL);
        log.debug("Received response from Dynamics: {}", response);

        if (response == null || response.getBody() == null || !response.getStatusCode().is2xxSuccessful()) {
            log.error("Received error response from dynamics.");

            CompletableFuture.runAsync(() -> {
                b2CDisbursementRequestDTO.setResponsePayload(response != null && response.getBody() != null ? response.getBody().toString() : null);
                b2CDisbursementRequestDTO.setStatus(Constants.FAILED);
                if (b2CDisbursementRequestDTO.getId() != null) {
                    update(b2CDisbursementRequestDTO.getId(), b2CDisbursementRequestDTO);
                }
            });

            throw new IllegalArgumentException("Received error response from dynamics.");
        }

        log.info("Response received successfully for B2C disbursement request id: {}", b2CDisbursementRequestDTO.getId());
        processResponse(response.getBody().toString(), b2CDisbursementRequestDTO);
    }

    public void processResponse(String response, B2CDisbursementRequestDTO b2CDisbursementRequestDTO) {
        log.info("Processing response for B2C disbursement request id {}: {}", b2CDisbursementRequestDTO.getId(), response);

        if (b2CDisbursementRequestDTO == null || b2CDisbursementRequestDTO.getId() == null) {
            log.error("B2C disbursement request DTO or ID is null while processing response.");
            return;
        }

        try {
            String returnValue = b2CDisbursementResponseBuilder.extractReturnValue(response, Constants.B2C_PAYBILL);
            if (returnValue == null || returnValue.isBlank()) {
                log.info("No loans retrieved for B2C disbursement request id: {}. Deleting saved request.", b2CDisbursementRequestDTO.getId());
                delete(b2CDisbursementRequestDTO.getId());
                return;
            }

            List<B2CTransactionDTO> b2CTransactionDTOList = b2CDisbursementResponseBuilder.parse(response, Constants.B2C_PAYBILL);
            if(b2CTransactionDTOList == null || b2CTransactionDTOList.isEmpty()) {
                log.error("No parsable B2C transactions found in the response for B2C disbursement request id: {}", b2CDisbursementRequestDTO.getId());
                b2CDisbursementRequestDTO.setResponsePayload(response);
                b2CDisbursementRequestDTO.setStatus(Constants.FAILED);
                update(b2CDisbursementRequestDTO.getId(), b2CDisbursementRequestDTO);
                return;
            }

            Set<String> loanReferences = b2CTransactionDTOList.stream()
                    .map(B2CTransactionDTO::getBusinessReferenceNumber)
                    .filter(Objects::nonNull)
                    .map(String::trim)
                    .filter(reference -> !reference.isEmpty())
                    .collect(Collectors.toCollection(LinkedHashSet::new));

            b2CDisbursementRequestDTO.setResponsePayload(response);
            b2CDisbursementRequestDTO.setStatus(Constants.SUCCESS);
            b2CDisbursementRequestDTO.setLoansRetrieved(b2CTransactionDTOList.size());
            b2CDisbursementRequestDTO.setLoanReferencesRetrieved(formatLoanReferencesForStorage(loanReferences));

            log.info("Updating B2C disbursement request with retrieved loan details for id: {}", b2CDisbursementRequestDTO.getId());
            update(b2CDisbursementRequestDTO.getId(), b2CDisbursementRequestDTO);
            log.info("Parsed {} B2C transactions from the response for B2C disbursement request id: {}", b2CTransactionDTOList.size(), b2CDisbursementRequestDTO.getId());
            b2CTransactionService.processB2CDisbursements(b2CTransactionDTOList);
        } catch (Exception e) {
            log.error("Failed to parse/process B2C disbursement response for request id: {}", b2CDisbursementRequestDTO.getId(), e);
            b2CDisbursementRequestDTO.setResponsePayload(response);
            b2CDisbursementRequestDTO.setStatus(Constants.FAILED);
            update(b2CDisbursementRequestDTO.getId(), b2CDisbursementRequestDTO);
        }
    }

    public void delete(Long id) {
        if (id == null) {
            return;
        }
        b2CDisbursementRequestDao.deleteById(id);
    }

    @Transactional(readOnly = true)
    public B2CDisbursementRequestDTO findOne(Long id) {
        log.info("Finding B2C disbursement request with id: {}", id);

        B2CDisbursementRequest entity = b2CDisbursementRequestDao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("B2C disbursement request could not be found."));

        return b2CDisbursementRequestMapper.toDto(entity);
    }

    @Transactional(readOnly = true)
    public Page<B2CDisbursementRequestDTO> findByCriteria(B2CDisbursementRequestCriteria criteria, Pageable pageable) {
        log.info("Finding B2C disbursement requests by criteria: {}", criteria);

        return b2CDisbursementRequestDao.findAll(B2CDisbursementRequestSpecification.byCriteria(criteria), pageable)
                .map(b2CDisbursementRequestMapper::toDto);
    }

    private String formatLoanReferencesForStorage(Set<String> loanReferences) {
        if (loanReferences == null || loanReferences.isEmpty()) {
            return null;
        }
        return "|" + String.join("|", loanReferences) + "|";
    }
}
