package com.mwananchigo.dispatcher.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mwananchigo.dispatcher.criteria.AccountBalanceRequestCriteria;
import com.mwananchigo.dispatcher.dao.AccountBalanceRequestDao;
import com.mwananchigo.dispatcher.dto.AccountBalanceRequestDTO;
import com.mwananchigo.dispatcher.integration.mpesa.dto.*;
import com.mwananchigo.dispatcher.integration.mpesa.network.MpesaRestClient;
import com.mwananchigo.dispatcher.integration.mpesa.request.BalanceRequestBuilder;
import com.mwananchigo.dispatcher.integration.mpesa.response.B2CResponseBuilder;
import com.mwananchigo.dispatcher.integration.mpesa.response.BalanceResponseBuilder;
import com.mwananchigo.dispatcher.mapper.AccountBalanceRequestMapper;
import com.mwananchigo.dispatcher.model.AccountBalanceRequest;
import com.mwananchigo.dispatcher.model.B2CTransaction;
import com.mwananchigo.dispatcher.shared.constants.Constants;
import com.mwananchigo.dispatcher.shared.exceptions.BadRequestException;
import com.mwananchigo.dispatcher.shared.util.DateParser;
import com.mwananchigo.dispatcher.specification.AccountBalanceRequestSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Service
@Transactional
public class AccountBalanceRequestService {
    private final Logger log = LoggerFactory.getLogger(AccountBalanceRequestService.class);

    private final ObjectMapper objectMapper;
    private final AccountService accountService;
    private final MpesaRestClient mpesaRestClient;
    private final B2CResponseBuilder b2CResponseBuilder;
    private final BalanceRequestBuilder balanceRequestBuilder;
    private final BalanceResponseBuilder balanceResponseBuilder;
    private final AccountBalanceRequestDao accountBalanceRequestDao;
    private final AccountBalanceRequestMapper accountBalanceRequestMapper;

    public AccountBalanceRequestService(
            ObjectMapper objectMapper,
            AccountService accountService,
            MpesaRestClient mpesaRestClient,
            B2CResponseBuilder b2CResponseBuilder,
            BalanceRequestBuilder balanceRequestBuilder,
            BalanceResponseBuilder balanceResponseBuilder,
            AccountBalanceRequestDao accountBalanceRequestDao,
            AccountBalanceRequestMapper accountBalanceRequestMapper
    ) {
        this.objectMapper = objectMapper;
        this.accountService = accountService;
        this.mpesaRestClient = mpesaRestClient;
        this.b2CResponseBuilder = b2CResponseBuilder;
        this.balanceRequestBuilder = balanceRequestBuilder;
        this.balanceResponseBuilder = balanceResponseBuilder;
        this.accountBalanceRequestDao = accountBalanceRequestDao;
        this.accountBalanceRequestMapper = accountBalanceRequestMapper;
    }

    public AccountBalanceRequestDTO prepareRequest(AccountBalanceRequestDTO dto) throws JsonProcessingException {
        log.info("AccountBalanceRequestService prepareRequest for account number: {}", dto.getAccountNumber());

        if(dto.getAccountNumber() == null || dto.getAccountNumber().isEmpty()) {
            throw new BadRequestException("Account number must not be null or empty.");
        }

        if(!accountService.existsByAccountNumber(dto.getAccountNumber())) {
            throw new BadRequestException("Account not found with account number: " + dto.getAccountNumber());
        }

        BalanceRequestDTO requestBody = balanceRequestBuilder.build();
        String requestBodyString = objectMapper.writeValueAsString(requestBody);

        dto.setStatus(Constants.PENDING);
        dto.setCallbackReceived(false);
        dto.setRequestPayload(requestBodyString);

        return save(dto);
    }

    public AccountBalanceRequestDTO save(AccountBalanceRequestDTO dto) {
        log.debug("Request to save AccountBalanceRequest : {}", dto);
        AccountBalanceRequest entity = accountBalanceRequestMapper.toEntity(dto);
        entity = accountBalanceRequestDao.save(entity);
        log.info("AccountBalanceRequest saved with id: {}", entity.getId());
        dto = accountBalanceRequestMapper.toDto(entity);

        return sendNetworkRequest(dto);
    }

    public AccountBalanceRequestDTO sendNetworkRequest(AccountBalanceRequestDTO dto) {
        log.info("Sending network request for AccountBalanceRequest with id: {}", dto.getId());

        BalanceRequestDTO requestBody = null;

        try {
            requestBody = objectMapper.readValue(dto.getRequestPayload(), BalanceRequestDTO.class);
            log.info("Request body: {}", requestBody);

        } catch (Exception e) {
            log.error("Error parsing B2C request body: {}", dto.getRequestPayload(), e);
            throw new IllegalArgumentException("Error parsing request body.");
        }

        ResponseEntity<?> response = mpesaRestClient.sendPostRequest(requestBody, Constants.MPESA_ACCOUNT_BALANCE_URL);
        log.debug("Received response from mpesa: {}", response);

        B2CResponseDTO transactionResponse = b2CResponseBuilder.parse(response);

        if(transactionResponse == null) {
            log.error("Failed to parse M-Pesa response for transaction: {}", dto.getId());
            throw new IllegalStateException("Failed to parse M-Pesa response.");
        }

        return processResponse(transactionResponse, dto);
    }

    public AccountBalanceRequestDTO processResponse(B2CResponseDTO b2CResponseDTO, AccountBalanceRequestDTO accountBalanceRequestDTO) {
        log.info("Processing response for transaction: {}", accountBalanceRequestDTO.getId());

        accountBalanceRequestDTO.setStatus(b2CResponseDTO.getStatus());
        accountBalanceRequestDTO.setResponseDescription(b2CResponseDTO.getMessage());
        accountBalanceRequestDTO.setResponsePayload(b2CResponseDTO.toString());
        accountBalanceRequestDTO.setOriginatorConversationID(b2CResponseDTO.getOriginatorConversationId());
        accountBalanceRequestDTO.setConversationID(b2CResponseDTO.getConversationId());

        return update(accountBalanceRequestDTO.getId(), accountBalanceRequestDTO);
    }

    public AccountBalanceRequestDTO update(Long id, AccountBalanceRequestDTO dto) {
        if (id == null) {
            throw new IllegalArgumentException("AccountBalanceRequest ID must not be null for update.");
        }
        if (!accountBalanceRequestDao.existsById(id)) {
            throw new EntityNotFoundException("AccountBalanceRequest not found with id: " + id);
        }

        dto.setId(id);
        AccountBalanceRequest entity = accountBalanceRequestMapper.toEntity(dto);
        entity = accountBalanceRequestDao.save(entity);
        log.info("AccountBalanceRequest updated with id: {}", entity.getId());
        return accountBalanceRequestMapper.toDto(entity);
    }

    @Transactional(readOnly = true)
    public AccountBalanceRequestDTO findOne(Long id) {
        log.debug("Request to get AccountBalanceRequest : {}", id);
        AccountBalanceRequest entity = accountBalanceRequestDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("AccountBalanceRequest not found with id: " + id));
        return accountBalanceRequestMapper.toDto(entity);
    }

    @Transactional(readOnly = true)
    public Page<AccountBalanceRequestDTO> findByCriteria(AccountBalanceRequestCriteria criteria, Pageable pageable) {
        log.debug("Request to get AccountBalanceRequests by criteria: {}", criteria);
        Specification<AccountBalanceRequest> specification = AccountBalanceRequestSpecification.byCriteria(criteria);
        return accountBalanceRequestDao.findAll(specification, pageable).map(accountBalanceRequestMapper::toDto);
    }

    public void delete(Long id) {
        log.debug("Request to delete AccountBalanceRequest : {}", id);
        if (!accountBalanceRequestDao.existsById(id)) {
            throw new EntityNotFoundException("AccountBalanceRequest not found with id: " + id);
        }
        accountBalanceRequestDao.deleteById(id);
        log.info("AccountBalanceRequest deleted: {}", id);
    }

    public void processResultCallback(String callbackDTO) {
        log.info("Processing result callback for account balance request.");

        BalanceCallbackDTO balanceCallbackDTO = balanceResponseBuilder.build(callbackDTO);
        log.info("Parsed balance callback DTO: {}", balanceCallbackDTO);

        if(balanceCallbackDTO.getConversationID() == null) {
            log.info("Looking up AccountBalanceRequest with conversation ID: {}", balanceCallbackDTO.getConversationID());
            throw new BadRequestException("AccountBalanceRequest with conversation ID not found.");
        }

        AccountBalanceRequest accountBalanceRequest =  accountBalanceRequestDao.findByConversationIDAndStatus(
                balanceCallbackDTO.getConversationID(),
                Constants.PROCESSING
        ).orElseThrow(() -> new BadRequestException("AccountBalanceRequest with conversation ID not found."));

        accountBalanceRequest.setResponseDescription(balanceCallbackDTO.getResultDesc());
        accountBalanceRequest.setCallbackReceived(true);
        accountBalanceRequest.setCallbackBody(callbackDTO);
        accountBalanceRequest.setStatus(Constants.SUCCESS);

        update(accountBalanceRequest.getId(), accountBalanceRequestMapper.toDto(accountBalanceRequest));
        accountService.updateBalances(balanceCallbackDTO, accountBalanceRequest);
    }
}
