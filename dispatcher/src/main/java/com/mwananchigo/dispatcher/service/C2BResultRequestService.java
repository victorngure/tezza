package com.mwananchigo.dispatcher.service;

import com.mwananchigo.dispatcher.dao.C2BResultRequestDao;
import com.mwananchigo.dispatcher.dto.C2BResultRequestDTO;
import com.mwananchigo.dispatcher.events.UpdateC2BTransaction;
import com.mwananchigo.dispatcher.integration.dynamics.network.DynamicsRestClient;
import com.mwananchigo.dispatcher.integration.dynamics.request.C2BResultRequestBuilder;
import com.mwananchigo.dispatcher.mapper.C2BResultRequestMapper;
import com.mwananchigo.dispatcher.model.C2BResultRequest;
import com.mwananchigo.dispatcher.model.C2BTransaction;
import com.mwananchigo.dispatcher.shared.constants.Constants;
import com.mwananchigo.dispatcher.shared.util.DateParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class C2BResultRequestService {
    private final Logger log = LoggerFactory.getLogger(C2BResultRequestService.class);

    private final DynamicsRestClient dynamicsRestClient;
    private final C2BResultRequestDao c2BResultRequestDao;
    private final ApplicationEventPublisher eventPublisher;
    private final C2BResultRequestMapper c2BResultRequestMapper;
    private final C2BResultRequestBuilder c2BResultRequestBuilder;

    public C2BResultRequestService(
            DynamicsRestClient dynamicsRestClient,
            C2BResultRequestDao c2BResultRequestDao,
            ApplicationEventPublisher eventPublisher,
            C2BResultRequestMapper c2BResultRequestMapper,
            C2BResultRequestBuilder c2BResultRequestBuilder
    ) {
        this.dynamicsRestClient = dynamicsRestClient;
        this.c2BResultRequestDao = c2BResultRequestDao;
        this.eventPublisher = eventPublisher;
        this.c2BResultRequestMapper = c2BResultRequestMapper;
        this.c2BResultRequestBuilder = c2BResultRequestBuilder;
    }

    public void prepareRequest(C2BTransaction c2BTransaction) {
        log.info("Preparing to save C2B result request for transaction ID: {}", c2BTransaction.getId());

        String requestPayload = c2BResultRequestBuilder.build(
                c2BTransaction.getTransactionId(),
                c2BTransaction.getTransactionReference(),
                DateParser.toDateOnly(c2BTransaction.getTransactionCompletedAt()),
                c2BTransaction.getStatusDescription(),
                c2BTransaction.getAmount().toString(),
                c2BTransaction.getBusinessReferenceNumber(),
                c2BTransaction.getPaybillNumber()
        );

        C2BResultRequestDTO c2BResultRequestDTO = new C2BResultRequestDTO();

        c2BResultRequestDTO.setRequestPayload(requestPayload);
        c2BResultRequestDTO.setRefNumber(c2BTransaction.getTransactionReference());
        c2BResultRequestDTO.setMpesaReferenceNumber(c2BTransaction.getTransactionId());
        c2BResultRequestDTO.setTransactionDate(c2BTransaction.getTransactionCompletedAt().toString());
        c2BResultRequestDTO.setDescription(c2BTransaction.getStatusDescription());
        c2BResultRequestDTO.setAmount(c2BTransaction.getAmount().toString());
        c2BResultRequestDTO.setAccountNumber(c2BTransaction.getBusinessReferenceNumber());
        c2BResultRequestDTO.setPaybillNumber(c2BTransaction.getPaybillNumber());
        c2BResultRequestDTO.setStatus(Constants.PENDING);
        c2BResultRequestDTO.setRequestPayload(requestPayload);

        save(c2BResultRequestDTO);
    }

    public C2BResultRequestDTO save(C2BResultRequestDTO dto) {
        log.info("Saving C2B disbursement request.");

        var entity = c2BResultRequestMapper.toEntity(dto);
        entity = c2BResultRequestDao.save(entity);

        dto = c2BResultRequestMapper.toDto(entity);

        sendC2BResultRequest(dto);
        return dto;
    }

    public void sendC2BResultRequest(C2BResultRequestDTO dto) {
        log.info("Sending C2B disbursement request for request id: {}", dto.getId());

        ResponseEntity<?> response = dynamicsRestClient.sendRequest(dto.getRequestPayload(), Constants.C2B_PAYBILL_RESULT);
        log.debug("Received response from Dynamics: {}", response);

        if (response == null || response.getBody() == null || !response.getStatusCode().is2xxSuccessful()) {
            log.error("Received error response from dynamics.");

            dto.setResponsePayload(response.getBody().toString());
            dto.setStatus(Constants.FAILED);

            update(dto.getId(), dto);
            return;
        }

        log.info("Response received successfully for C2B result request id: {}", dto.getId());

        dto.setResponsePayload(response.getBody().toString());
        dto.setStatus(Constants.SUCCESS);

        update(dto.getId(), dto);
        updateC2BTransaction(dto.getRefNumber());
    }

    public void updateC2BTransaction(String refNumber) {
        UpdateC2BTransaction event = new UpdateC2BTransaction(refNumber);
        eventPublisher.publishEvent(event);
    }

    public C2BResultRequestDTO update(Long id, C2BResultRequestDTO dto) {
        if (id == null) {
            log.error("C2B result request ID must not be null for update.");
            throw new IllegalArgumentException("C2B result request ID must not be null for update.");
        }

        if(!c2BResultRequestDao.existsById(id)) {
            log.error("C2B result request with id {} not found for update.", id);
            throw new IllegalArgumentException("C2B result request not found.");
        }
        var entity = c2BResultRequestMapper.toEntity(dto);
        entity = c2BResultRequestDao.save(entity);

        log.info("Updated C2B disbursement request with id: {}", id);
        return c2BResultRequestMapper.toDto(entity);
    }

    public C2BResultRequest findByRefNumber(String refNumber) {
        Optional<C2BResultRequest> c2BResultRequest = c2BResultRequestDao.findByRefNumber(refNumber);

        if(c2BResultRequest.isEmpty()) {
            log.error("C2B result request with ref number {} not found.", refNumber);
            return null;
        }

        return c2BResultRequest.get();
    }
}
