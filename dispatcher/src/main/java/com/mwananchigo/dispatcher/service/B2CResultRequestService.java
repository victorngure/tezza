package com.mwananchigo.dispatcher.service;

import com.mwananchigo.dispatcher.controller.B2CTransactionController;
import com.mwananchigo.dispatcher.dao.B2CResultRequestDao;
import com.mwananchigo.dispatcher.dto.B2CResultRequestDTO;
import com.mwananchigo.dispatcher.events.UpdateB2CTransaction;
import com.mwananchigo.dispatcher.integration.dynamics.network.DynamicsRestClient;
import com.mwananchigo.dispatcher.integration.dynamics.request.B2CResultRequestBuilder;
import com.mwananchigo.dispatcher.mapper.B2CResultRequestMapper;
import com.mwananchigo.dispatcher.model.B2CResultRequest;
import com.mwananchigo.dispatcher.model.B2CTransaction;
import com.mwananchigo.dispatcher.shared.constants.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class B2CResultRequestService {
    private final Logger log = LoggerFactory.getLogger(B2CTransactionController.class);

    private final DynamicsRestClient dynamicsRestClient;
    private final B2CResultRequestDao b2CResultRequestDao;
    private final ApplicationEventPublisher eventPublisher;
    private final B2CResultRequestMapper b2CResultRequestMapper;
    private final B2CResultRequestBuilder b2CResultRequestBuilder;

    public B2CResultRequestService(
            DynamicsRestClient dynamicsRestClient,
            B2CResultRequestDao b2CResultRequestDao,
            ApplicationEventPublisher eventPublisher,
            B2CResultRequestMapper b2CResultRequestMapper,
            B2CResultRequestBuilder b2CResultRequestBuilder
    ) {
        this.eventPublisher = eventPublisher;
        this.dynamicsRestClient = dynamicsRestClient;
        this.b2CResultRequestDao = b2CResultRequestDao;
        this.b2CResultRequestMapper = b2CResultRequestMapper;
        this.b2CResultRequestBuilder = b2CResultRequestBuilder;
    }

    public void prepareRequest(B2CTransaction b2CTransactionDTO) {
        log.info("B2C Result Request Service - Preparing to save B2C result request for transaction ID: {}", b2CTransactionDTO.getId());

        String requestPayload = b2CResultRequestBuilder.build(
                b2CTransactionDTO.getBusinessReferenceNumber(),
                b2CTransactionDTO.getTransactionId(),
                b2CTransactionDTO.getStatus()
        );

        B2CResultRequestDTO b2CResultRequestDTO = new B2CResultRequestDTO();

        b2CResultRequestDTO.setRequestPayload(requestPayload);
        b2CResultRequestDTO.setLoanNumber(b2CTransactionDTO.getBusinessReferenceNumber());
        b2CResultRequestDTO.setTransactionId(b2CTransactionDTO.getTransactionId());
        b2CResultRequestDTO.setStatus(Constants.PENDING);
        b2CResultRequestDTO.setOriginatorConversationId(b2CTransactionDTO.getOriginatorConversationId());

        save(b2CResultRequestDTO);
    }

    public B2CResultRequestDTO save(B2CResultRequestDTO dto) {
        log.info("Saving B2C disbursement request.");

        var entity = b2CResultRequestMapper.toEntity(dto);
        entity = b2CResultRequestDao.save(entity);

        dto = b2CResultRequestMapper.toDto(entity);

        sendB2CResultRequest(dto);
        return dto;
    }

    public void sendB2CResultRequest(B2CResultRequestDTO b2CResultRequestDTO) {
        log.info("Sending B2C disbursement request for request id: {}", b2CResultRequestDTO.getId());

        ResponseEntity<?> response = dynamicsRestClient.sendRequest(b2CResultRequestDTO.getRequestPayload(), Constants.B2C_PAYBILL_RESULT);
        log.debug("Received response from Dynamics: {}", response);

        if (response == null || response.getBody() == null || !response.getStatusCode().is2xxSuccessful()) {
            log.error("Received error response from dynamics.");

            b2CResultRequestDTO.setResponsePayload(response.getBody().toString());
            b2CResultRequestDTO.setStatus(Constants.FAILED);

            update(b2CResultRequestDTO.getId(), b2CResultRequestDTO);
            return;
        }

        log.info("Response received successfully for B2C result request id: {}", b2CResultRequestDTO.getId());

        b2CResultRequestDTO.setResponsePayload(response.getBody().toString());
        b2CResultRequestDTO.setStatus(Constants.SUCCESS);

        update(b2CResultRequestDTO.getId(), b2CResultRequestDTO);
        updateB2CTransaction(b2CResultRequestDTO.getLoanNumber());
    }

    public void updateB2CTransaction(String loanNumber) {
        UpdateB2CTransaction event = new UpdateB2CTransaction(loanNumber);
        eventPublisher.publishEvent(event);
    }

    public B2CResultRequestDTO update(Long id, B2CResultRequestDTO dto) {
        if (id == null) {
            log.error("B2C result request ID must not be null for update.");
            throw new IllegalArgumentException("B2C result request ID must not be null for update.");
        }
        if(!b2CResultRequestDao.existsById(id)) {
            log.error("B2C result request with id {} not found for update.", id);
            throw new IllegalArgumentException("B2C result request not found.");
        }
        var entity = b2CResultRequestMapper.toEntity(dto);
        entity = b2CResultRequestDao.save(entity);

        log.info("Updated B2C disbursement request with id: {}", id);
        return b2CResultRequestMapper.toDto(entity);
    }

    public B2CResultRequest findByOriginatorConversationId(String originatorConversationId) {
        log.info("Finding B2C result request by originator conversation ID: {}", originatorConversationId);

        Optional<B2CResultRequest> b2CResultRequest = b2CResultRequestDao.findTopByOriginatorConversationIdOrderByIdDesc(originatorConversationId);
        if(b2CResultRequest.isEmpty()) {
            log.error("B2C result request with originator conversation ID {} not found.", originatorConversationId);
            return null;
        }
        return b2CResultRequest.get();
    }
}
