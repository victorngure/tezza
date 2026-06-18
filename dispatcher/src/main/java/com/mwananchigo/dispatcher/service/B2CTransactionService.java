package com.mwananchigo.dispatcher.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mwananchigo.dispatcher.controller.B2CTransactionController;
import com.mwananchigo.dispatcher.criteria.B2CTransactionCriteria;
import com.mwananchigo.dispatcher.dao.B2CTransactionDao;
import com.mwananchigo.dispatcher.dto.B2CTransactionDTO;
import com.mwananchigo.dispatcher.dto.TransactionHistoryDTO;
import com.mwananchigo.dispatcher.integration.mpesa.dto.B2CTransactionResultDTO;
import com.mwananchigo.dispatcher.events.UpdateB2CTransaction;
import com.mwananchigo.dispatcher.mapper.B2CTransactionMapper;
import com.mwananchigo.dispatcher.model.B2CResultRequest;
import com.mwananchigo.dispatcher.model.B2CTransaction;
import com.mwananchigo.dispatcher.integration.mpesa.dto.B2CRequestDTO;
import com.mwananchigo.dispatcher.integration.mpesa.dto.B2CResponseDTO;
import com.mwananchigo.dispatcher.integration.mpesa.network.MpesaRestClient;
import com.mwananchigo.dispatcher.integration.mpesa.request.B2CRequestBuilder;
import com.mwananchigo.dispatcher.integration.mpesa.response.B2CResponseBuilder;
import com.mwananchigo.dispatcher.shared.constants.Constants;
import com.mwananchigo.dispatcher.shared.exceptions.BadRequestException;
import com.mwananchigo.dispatcher.shared.util.DateParser;
import com.mwananchigo.dispatcher.shared.util.KenyaPhoneNumberUtil;
import com.mwananchigo.dispatcher.shared.util.PhoneNumberValidator;
import com.mwananchigo.dispatcher.shared.util.UUIDGenerator;
import com.mwananchigo.dispatcher.specification.B2CTransactionSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import static java.util.Locale.filter;

@Service
public class B2CTransactionService {
    private final Logger log = LoggerFactory.getLogger(B2CTransactionController.class);

    private final ObjectMapper objectMapper;
    private final AccountService accountService;
    private final MpesaRestClient mpesaRestClient;
    private final B2CRequestBuilder b2CRequestBuilder;
    private final B2CTransactionDao b2CTransactionDao;
    private final B2CResponseBuilder b2CResponseBuilder;
    private final B2CTransactionMapper b2CTransactionMapper;
    private final B2CResultRequestService b2CResultRequestService;
    private final TelegramAlertService telegramAlertService;
    private final LoanApplicationClient loanApplicationClient;

    public  B2CTransactionService(
            ObjectMapper objectMapper,
            AccountService accountService,
            MpesaRestClient mpesaRestClient,
            B2CRequestBuilder b2CRequestBuilder,
            B2CTransactionDao b2CTransactionDao,
            B2CResponseBuilder b2CResponseBuilder,
            B2CTransactionMapper b2CTransactionMapper,
            B2CResultRequestService b2CResultRequestService,
            TelegramAlertService telegramAlertService,
            LoanApplicationClient loanApplicationClient) {
        this.objectMapper = objectMapper;
        this.accountService = accountService;
        this.mpesaRestClient = mpesaRestClient;
        this.b2CRequestBuilder = b2CRequestBuilder;
        this.b2CTransactionDao = b2CTransactionDao;
        this.b2CResponseBuilder = b2CResponseBuilder;
        this.b2CTransactionMapper = b2CTransactionMapper;
        this.b2CResultRequestService = b2CResultRequestService;
        this.telegramAlertService = telegramAlertService;
        this.loanApplicationClient = loanApplicationClient;
    }

    public void processB2CDisbursements(List<B2CTransactionDTO> b2CTransactionDTOS) {
        log.info("Processing batch of B2C disbursements, count: {}", b2CTransactionDTOS.size());

        for (B2CTransactionDTO b2CTransactionDTO : b2CTransactionDTOS) {
            try {
                if(b2CTransactionDTO.getBusinessReferenceNumber() != null
                        && !b2CTransactionDTO.getBusinessReferenceNumber().isEmpty()) {
                    String reference = b2CTransactionDTO.getBusinessReferenceNumber();

                    if (b2CTransactionDao.existsByBusinessReferenceNumberAndStatus(reference, Constants.SUCCESS)) {
                        processFailedDisbursement(reference,
                                b2CTransactionDTO.getAmount() != null ? b2CTransactionDTO.getAmount() : BigDecimal.ZERO,
                                "Duplicate disbursement prevented.");
                        return;
                    }

                    if (!b2CTransactionDao.existsByBusinessReferenceNumberAndStatusNotIn(
                            reference, Constants.PROCESSING, Constants.SUCCESS)) {
                        populateTransactionFields(b2CTransactionDTO);
                    }
                }
            } catch (Exception e) {
                log.error("Error processing B2C disbursement for phone number: {}", b2CTransactionDTO.getMsisdn(), e);
            }
        }
    }

    public void processFailedDisbursement(String reference, BigDecimal amount, String reason) {
        log.info("Processing failed disbursement for reference: {}", reference);

        B2CTransaction failedTransaction = new B2CTransaction();
        failedTransaction.setBusinessReferenceNumber(reference);
        failedTransaction.setStatus(Constants.FAILED);
        failedTransaction.setTransactionId("");
        b2CResultRequestService.prepareRequest(failedTransaction);
        telegramAlertService.publishFailedDisbursement(reference, amount, reason);
    }

    public B2CTransactionDTO populateTransactionFields(B2CTransactionDTO b2cTransactionDTO) throws JsonProcessingException {
        log.info("Received b2c transaction request for phone number: {}", b2cTransactionDTO.getMsisdn());

        if(b2cTransactionDTO == null
                || b2cTransactionDTO.getMsisdn() == null
                || b2cTransactionDTO.getAmount() == null
                || b2cTransactionDTO.getAmount().compareTo(BigDecimal.ZERO) <= 0) {

            processFailedDisbursement(b2cTransactionDTO.getBusinessReferenceNumber(),
                    b2cTransactionDTO.getAmount() != null ? b2cTransactionDTO.getAmount() : BigDecimal.ZERO,
                    "Data validation failed.");
            log.error("Invalid b2c transaction request received: {}", b2cTransactionDTO);
            throw new BadRequestException("Invalid b2c transaction data.");
        }

        String msisdn = KenyaPhoneNumberUtil.formatToInternational(b2cTransactionDTO.getMsisdn());

        PhoneNumberValidator.ValidationResult phoneNumberResult = PhoneNumberValidator.validatePhoneNumber(msisdn);
        if (!phoneNumberResult.isValid()) {
            log.error("Invalid phone number received: {}", phoneNumberResult);
            processFailedDisbursement(b2cTransactionDTO.getBusinessReferenceNumber(),
                    b2cTransactionDTO.getAmount() != null ? b2cTransactionDTO.getAmount() : BigDecimal.ZERO,
                    "Data validation failed.");
            throw new BadRequestException("Invalid phone number.");
        }

        b2cTransactionDTO.setMsisdn(msisdn);

        String originalConversationId = UUIDGenerator.generateForLoanReference(b2cTransactionDTO.getBusinessReferenceNumber());
        b2cTransactionDTO.setOriginatorConversationId(originalConversationId);

        claimLoanDisbursement(b2cTransactionDTO);

        B2CRequestDTO requestBody = b2CRequestBuilder.build(b2cTransactionDTO);
        String requestBodyString = objectMapper.writeValueAsString(requestBody);

        b2cTransactionDTO.setRequestBody(requestBodyString);
        b2cTransactionDTO.setStatus(Constants.PENDING);
        b2cTransactionDTO.setCommandId(Constants.MPESA_B2C_COMMAND_ID);
        b2cTransactionDTO.setPaybillNumber(requestBody.getPartyA());
        b2cTransactionDTO.setCallbackReceived(false);
        b2cTransactionDTO.setDynamicsNotified(false);

        return save(b2cTransactionDTO);
    }

    private void claimLoanDisbursement(B2CTransactionDTO b2cTransactionDTO) {
        log.info("Claiming loan application for disbursement with reference: {}", b2cTransactionDTO.getBusinessReferenceNumber());

        String loanReference = b2cTransactionDTO.getBusinessReferenceNumber();
        String claimId = b2cTransactionDTO.getOriginatorConversationId();
        int updatedRows;

        try {
            updatedRows = loanApplicationClient.claimForDisbursement(loanReference, claimId);
        } catch (Exception e) {
            processFailedDisbursement(
                    loanReference,
                    b2cTransactionDTO.getAmount(),
                    "Disbursement claim failed."
            );
            throw new BadRequestException("Failed to claim loan application for disbursement.");
        }

        if (updatedRows < 1) {
            processFailedDisbursement(
                    loanReference,
                    b2cTransactionDTO.getAmount(),
                    "Disbursement claim rejected."
            );
            throw new BadRequestException("Loan application disbursement claim was not acquired.");
        }
    }

    public B2CTransactionDTO save(B2CTransactionDTO b2CTransactionDTO) {
        log.info("Request to save B2CTransaction : {}", b2CTransactionDTO);

        B2CTransaction b2CTransaction = b2CTransactionMapper.toEntity(b2CTransactionDTO);
        b2CTransaction = b2CTransactionDao.save(b2CTransaction);

        log.info("B2CTransaction saved with id: {}", b2CTransaction.getId());
        b2CTransactionDTO = b2CTransactionMapper.toDto(b2CTransaction);

        return sendNetworkRequest(b2CTransactionDTO);
    }

    public B2CTransactionDTO sendNetworkRequest(B2CTransactionDTO b2CTransactionDTO) {
        log.info("Sending B2C transaction request to M-Pesa for phone numberSending B2C transaction request to M-Pesa for phone number: {}", b2CTransactionDTO.getMsisdn());

        B2CRequestDTO requestBody = null;

        try {
            requestBody = objectMapper.readValue(b2CTransactionDTO.getRequestBody(), B2CRequestDTO.class);
            log.info("B2C request body: {}", requestBody);

        } catch (Exception e) {
            log.error("Error parsing B2C request body: {}", b2CTransactionDTO.getRequestBody(), e);
            throw new IllegalArgumentException("Error parsing request body.");
        }

        ResponseEntity<?> response = mpesaRestClient.sendPostRequest(requestBody, Constants.MPESA_B2C_ENDPOINT);
        log.debug("Received response from mpesa: {}", response);

        B2CResponseDTO transactionResponse = b2CResponseBuilder.parse(response);

        if(transactionResponse == null) {
            log.error("Failed to parse M-Pesa response for transaction: {}", b2CTransactionDTO.getId());
            throw new IllegalStateException("Failed to parse M-Pesa response.");
        }

        return processResponse(transactionResponse,b2CTransactionDTO);
    }

    public B2CTransactionDTO processResponse(B2CResponseDTO b2CResponseDTO, B2CTransactionDTO b2CTransactionDTO) {
        log.info("Processing response for transaction: {}", b2CTransactionDTO.getId());

        b2CTransactionDTO.setStatus(b2CResponseDTO.getStatus());
        b2CTransactionDTO.setStatusDescription(b2CResponseDTO.getMessage());
        b2CTransactionDTO.setResponseBody(b2CResponseDTO.toString());
        b2CTransactionDTO.setConversationId(b2CResponseDTO.getConversationId());

        return update(b2CTransactionDTO.getId(), b2CTransactionDTO);
    }

    public B2CTransactionDTO update(Long id, B2CTransactionDTO b2CTransactionDTO) {
        log.info("Updating B2C transaction with id: {}", id);

        if(!b2CTransactionDao.existsById(id)) {
            log.info("B2C transaction with id {} does not exist", id);
            throw new IllegalArgumentException("B2C transaction not found.");
        }

        B2CTransaction entity = b2CTransactionMapper.toEntity(b2CTransactionDTO);
        entity = b2CTransactionDao.save(entity);

        log.info("B2CTransaction updated with id: {}", entity.getId());
        return b2CTransactionMapper.toDto(entity);
    }

    @Transactional(readOnly = true)
    public B2CTransactionDTO findOne(Long id) {
        log.info("Finding B2C transaction with id: {}", id);

        B2CTransaction b2CTransaction = b2CTransactionDao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("B2C Transaction could not be found."));

        return b2CTransactionMapper.toDto(b2CTransaction);
    }

    public void processResultCallback(B2CTransactionResultDTO callbackDTO) {
        log.info("processing B2C Transaction Result Callback: {}", callbackDTO);

        if (callbackDTO == null || callbackDTO.getResult() == null) {
            log.error("Received null or invalid B2C Transaction Result Callback");
            throw new BadRequestException("Invalid callback data.");
        }

        B2CTransactionResultDTO.Result result = callbackDTO.getResult();
        int resultCode = result.getResultCode();

        if(result == null || result.getOriginatorConversationID() == null) {
            log.error("Result object is null in callback");
            throw new BadRequestException("Invalid callback data: Result is null.");
        }

        B2CTransaction b2CTransactionDTO = b2CTransactionDao.findByConversationIdAndStatus(result.getConversationID(), Constants.PROCESSING)
                .orElseThrow(() -> new IllegalArgumentException("B2C Transaction could not be found."));

        b2CTransactionDTO.setStatusDescription(result.getResultDesc());
        b2CTransactionDTO.setCallbackReceived(true);
        b2CTransactionDTO.setCallbackBody(parseCallbackBody(callbackDTO));

        if (result.getResultParameters() != null && resultCode == 0) {
            log.info("Processing successful transaction callback for OriginatorConversationID: {}", result.getOriginatorConversationID());

            B2CTransactionResultDTO.ResultParameters params = result.getResultParameters();
            String receiverName = null;
            Date transactionDateTime = null;
            BigDecimal workingAccountAvailableFunds = null;
            BigDecimal utilityAccountAvailableFunds = null;

            if (params != null && params.getResultParameter() != null) {
                for (B2CTransactionResultDTO.ResultParameter param : params.getResultParameter()) {
                    if ("ReceiverPartyPublicName".equals(param.getKey())) {
                        receiverName = param.getValue() != null ? param.getValue().toString() : null;
                    } else if ("TransactionCompletedDateTime".equals(param.getKey())) {
                        String dateTime = param.getValue() != null ? param.getValue().toString() : null;

                        if(dateTime != null) {
                            transactionDateTime = DateParser.parseToDate(dateTime);
                        }
                    } else if ("B2CWorkingAccountAvailableFunds".equals(param.getKey())) {
                        workingAccountAvailableFunds = parseAmount(param.getValue());
                    } else if ("B2CUtilityAccountAvailableFunds".equals(param.getKey())) {
                        utilityAccountAvailableFunds = parseAmount(param.getValue());
                    }
                }
            }

            if (workingAccountAvailableFunds != null || utilityAccountAvailableFunds != null) {
                accountService.updateB2CAvailableFunds(workingAccountAvailableFunds, utilityAccountAvailableFunds);
            }

            b2CTransactionDTO.setTransactionId(result.getTransactionID());
            b2CTransactionDTO.setReceiverName(receiverName);
            b2CTransactionDTO.setTransactionCompletedAt(transactionDateTime);
            b2CTransactionDTO.setStatus(Constants.SUCCESS);

            b2CResultRequestService.prepareRequest(b2CTransactionDTO);
            b2CTransactionDao.save(b2CTransactionDTO);
            telegramAlertService.publishLoanDisbursementSuccessful(b2CTransactionDTO);
        }

        else {
            b2CTransactionDTO.setStatus(Constants.FAILED);
            b2CTransactionDao.save(b2CTransactionDTO);

            log.error("Processing failed transaction callback for OriginatorConversationID: {}, ResultCode: {}, ResultDesc: {}",
                    result.getOriginatorConversationID(), resultCode, result.getResultDesc());

            telegramAlertService.publishB2CCallbackFailed(result.getOriginatorConversationID(), result.getResultDesc());
        }
    }

    public String parseCallbackBody(B2CTransactionResultDTO callbackDTO) {
        try {
            return objectMapper.writeValueAsString(callbackDTO);
        } catch (JsonProcessingException e) {
            log.error("Error parsing callback body: {}", callbackDTO, e);
            return null;
        }
    }

    private BigDecimal parseAmount(Object value) {
        if (value == null) {
            return null;
        }

        try {
            return new BigDecimal(value.toString().replace(",", "").trim());
        } catch (NumberFormatException e) {
            log.warn("Unable to parse callback amount value: {}", value, e);
            return null;
        }
    }

    public Page<B2CTransactionDTO> findByCriteria(B2CTransactionCriteria criteria, Pageable pageable) {
        log.debug("Finding b2c transactions by criteria: {}", criteria);
        var page = b2CTransactionDao.findAll(
                        B2CTransactionSpecification.byCriteria(criteria), pageable)
                .map(b2CTransactionMapper::toDto);
        log.info("Found {} transactions", page.getTotalElements());
        return page;
    }

    @EventListener
    public void handleUpdateB2CTranscation(UpdateB2CTransaction event) {
        log.info("Received event to update B2C transaction for loan number: {}", event.getLoanNumber());

        if(event.getLoanNumber() == null || event.getLoanNumber().isEmpty()) {
            log.error("Invalid loan number received in event: {}", event);
            return;
        }

        B2CTransaction b2CTransaction = b2CTransactionDao.findByBusinessReferenceNumber(event.getLoanNumber())
                .orElse(null);

        if(b2CTransaction == null) {
            log.error("No B2C transaction found for loan number: {}", event.getLoanNumber());
            return;
        }

        b2CTransaction.setDynamicsNotified(true);
        update(b2CTransaction.getId(), b2CTransactionMapper.toDto(b2CTransaction));
    }

    public TransactionHistoryDTO getTransactionHistory(String transactionReference) {
        log.info("Getting transaction history for transactionReference: {}", transactionReference);

        B2CTransaction b2CTransaction = b2CTransactionDao.findByOriginatorConversationId(transactionReference)
                .orElseThrow(() -> new IllegalArgumentException("B2C Transaction could not be found."));

        B2CResultRequest b2CResultRequest = b2CResultRequestService.findByOriginatorConversationId(transactionReference);

        TransactionHistoryDTO historyDTO = new TransactionHistoryDTO();

        TransactionHistoryDTO.Transaction transactionRequest = new TransactionHistoryDTO.Transaction();
        transactionRequest.setStatus(b2CTransaction.getStatus());
        transactionRequest.setCreatedAt(b2CTransaction.getCreatedAt());
//        transactionRequest.setRequestBody(b2CTransaction.getRequestBody());
        transactionRequest.setResponseBody(b2CTransaction.getResponseBody());
        historyDTO.setTransactionRequest(transactionRequest);

        TransactionHistoryDTO.Transaction transactionResult = new TransactionHistoryDTO.Transaction();
        transactionResult.setStatus(b2CTransaction.getCallbackReceived() ? Constants.SUCCESS : Constants.PENDING);
        transactionResult.setCreatedAt(b2CTransaction.getModifiedAt());
        transactionResult.setRequestBody(b2CTransaction.getCallbackBody());
        historyDTO.setTransactionResult(transactionResult);

        if(b2CResultRequest != null) {
            TransactionHistoryDTO.Transaction dynamicsRequest = new TransactionHistoryDTO.Transaction();
            dynamicsRequest.setStatus(b2CResultRequest.getStatus());
            dynamicsRequest.setCreatedAt(b2CResultRequest.getCreatedAt());
            dynamicsRequest.setRequestBody(b2CResultRequest.getRequestPayload());
            dynamicsRequest.setResponseBody(b2CResultRequest.getResponsePayload());
            historyDTO.setDynamicNotification(dynamicsRequest);
        }

        return historyDTO;
    }
}
