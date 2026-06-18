package com.mwananchigo.dispatcher.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mwananchigo.dispatcher.criteria.C2BTransactionCriteria;
import com.mwananchigo.dispatcher.dao.C2BTransactionDao;
import com.mwananchigo.dispatcher.dto.*;
import com.mwananchigo.dispatcher.events.UpdateC2BTransaction;
import com.mwananchigo.dispatcher.integration.mpesa.dto.C2BRequestDTO;
import com.mwananchigo.dispatcher.integration.mpesa.dto.C2BResponseDTO;
import com.mwananchigo.dispatcher.integration.mpesa.network.MpesaRestClient;
import com.mwananchigo.dispatcher.integration.mpesa.request.C2BRequestBuilder;
import com.mwananchigo.dispatcher.integration.mpesa.response.C2BResponseBuilder;
import com.mwananchigo.dispatcher.mapper.C2BTransactionMapper;
import com.mwananchigo.dispatcher.model.C2BResultRequest;
import com.mwananchigo.dispatcher.model.C2BTransaction;
import com.mwananchigo.dispatcher.shared.constants.Constants;
import com.mwananchigo.dispatcher.shared.exceptions.BadRequestException;
import com.mwananchigo.dispatcher.shared.util.DateParser;
import com.mwananchigo.dispatcher.shared.util.PhoneNumberValidator;
import com.mwananchigo.dispatcher.specification.C2BTransactionSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.Optional;

@Service
public class C2BTransactionService {
    private final Logger log = LoggerFactory.getLogger(C2BTransactionService.class);

    private final Queue loanRepaymentResultQueue;
    private final Queue externalRepaymentQueue;
    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;
    private final MpesaRestClient mpesaRestClient;
    private final C2BRequestBuilder c2BRequestBuilder;
    private final C2BTransactionDao c2BTransactionDao;
    private final C2BResponseBuilder c2BResponseBuilder;
    private final C2BTransactionMapper c2BTransactionMapper;
    private final C2BResultRequestService c2BResultRequestService;

    public C2BTransactionService(
            Queue loanRepaymentResultQueue,
            Queue externalRepaymentQueue,
            RabbitTemplate rabbitTemplate,
            ObjectMapper objectMapper,
            MpesaRestClient mpesaRestClient,
            C2BRequestBuilder c2BRequestBuilder,
            C2BTransactionDao c2BTransactionDao,
            C2BResponseBuilder c2BResponseBuilder,
            C2BTransactionMapper c2BTransactionMapper,
            C2BResultRequestService c2BResultRequestService
            ) {
        this.loanRepaymentResultQueue = loanRepaymentResultQueue;
        this.externalRepaymentQueue = externalRepaymentQueue;
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
        this.mpesaRestClient = mpesaRestClient;
        this.c2BRequestBuilder = c2BRequestBuilder;
        this.c2BTransactionDao = c2BTransactionDao;
        this.c2BResponseBuilder = c2BResponseBuilder;
        this.c2BTransactionMapper = c2BTransactionMapper;
        this.c2BResultRequestService = c2BResultRequestService;
    }

    public C2BTransactionDTO populateFields(C2BTransactionDTO c2BTransactionDTO) throws JsonProcessingException {
        log.info("Received c2b transaction request for phone number: {}", c2BTransactionDTO.getMsisdn());

        if(c2BTransactionDTO == null
                || c2BTransactionDTO.getMsisdn() == null
                || c2BTransactionDTO.getAmount() == null
                || c2BTransactionDTO.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            log.error("Invalid b2c transaction request received: {}", c2BTransactionDTO);
            throw new BadRequestException("Invalid b2c transaction data.");
        }

        PhoneNumberValidator.ValidationResult phoneNumberResult = PhoneNumberValidator.validatePhoneNumber(c2BTransactionDTO.getMsisdn());
        if (!phoneNumberResult.isValid()) {
            log.error("Invalid phone number received: {}", phoneNumberResult);
            throw new BadRequestException("Invalid phone number.");
        }

        C2BRequestDTO requestBody = c2BRequestBuilder.build(c2BTransactionDTO);
        String requestBodyString = objectMapper.writeValueAsString(requestBody);

        c2BTransactionDTO.setRequestBody(requestBodyString);
        c2BTransactionDTO.setStatus(Constants.PENDING);
        c2BTransactionDTO.setOrigin(Constants.APP_ORIGIN);
        c2BTransactionDTO.setPaybillNumber(requestBody.getPartyA());
        c2BTransactionDTO.setCallbackReceived(false);
        c2BTransactionDTO.setDynamicsNotified(false);

        return save(c2BTransactionDTO);
    }

    public C2BTransactionDTO save(C2BTransactionDTO c2BTransactionDTO) {
        log.info("Request to save C2BTransactionDTO : {}", c2BTransactionDTO);

        C2BTransaction c2BTransaction = c2BTransactionMapper.toEntity(c2BTransactionDTO);
        c2BTransaction = c2BTransactionDao.save(c2BTransaction);

        log.info("C2BTransaction saved with id: {}", c2BTransaction.getId());
        c2BTransactionDTO = c2BTransactionMapper.toDto(c2BTransaction);

        return sendMpesaRequest(c2BTransactionDTO);
    }

    public C2BTransactionDTO sendMpesaRequest(C2BTransactionDTO c2BTransactionDTO) {
        log.info("Sending C2B transaction request to M-Pesa for phone number: {}", c2BTransactionDTO.getMsisdn());

        ObjectMapper mapper = new ObjectMapper();
        C2BRequestDTO requestBody = null;

        try {
            requestBody = mapper.readValue(c2BTransactionDTO.getRequestBody(), C2BRequestDTO.class);
            log.info("C2B request body: {}", requestBody);

        } catch (Exception e) {
            log.error("Error parsing B2C request body: {}", c2BTransactionDTO.getRequestBody(), e);
            throw new IllegalArgumentException("Error parsing request body.");
        }

        ResponseEntity<?> response = mpesaRestClient.sendPostRequest(requestBody, Constants.MPESA_C2B_ENDPOINT);
        log.debug("Received response from mpesa: {}", response);

        C2BResponseDTO transactionResponse = c2BResponseBuilder.parse(response);

        if(transactionResponse == null) {
            log.error("Failed to parse M-Pesa response for transaction: {}", c2BTransactionDTO.getId());
            throw new IllegalStateException("Failed to parse M-Pesa response.");
        }

        return processResponse(transactionResponse,c2BTransactionDTO);
    }

    public C2BTransactionDTO processResponse(C2BResponseDTO c2BResponseDTO, C2BTransactionDTO c2BTransactionDTO) {
        log.info("Processing response for transaction: {}", c2BTransactionDTO.getId());

        if(c2BResponseDTO.getResponseCode().equals("0")) {
            c2BTransactionDTO.setStatus(Constants.PROCESSING);
            c2BTransactionDTO.setMerchantRequestID(c2BResponseDTO.getMerchantRequestID());
            c2BTransactionDTO.setCheckoutRequestID(c2BResponseDTO.getCheckoutRequestID());
        }
        else {
            c2BTransactionDTO.setStatus(Constants.FAILED);
        }

        c2BTransactionDTO.setStatusDescription(c2BResponseDTO.getResponseDescription());
        c2BTransactionDTO.setResponseBody(c2BResponseDTO.toString());

        return update(c2BTransactionDTO.getId(), c2BTransactionDTO);
    }

    public C2BTransactionDTO update(Long id, C2BTransactionDTO c2BTransactionDTO) {
        log.info("Updating C2B transaction with id: {}", id);

        if(!c2BTransactionDao.existsById(id)) {
            log.info("C2B transaction with id {} does not exist", id);
            throw new IllegalArgumentException("C2B transaction not found.");
        }

        C2BTransaction entity = c2BTransactionMapper.toEntity(c2BTransactionDTO);
        entity = c2BTransactionDao.save(entity);

        log.info("C2BTransaction updated with id: {}", entity.getId());
        return c2BTransactionMapper.toDto(entity);
    }

    public void processResultCallback(C2BPaybillResultDTO callbackDTO) {
        log.info("processing C2B Transaction Result Callback: {}", callbackDTO);

        if (callbackDTO == null || callbackDTO.getBillRefNumber() == null || callbackDTO.getTransID() == null) {
            log.error("Received null or invalid C2B Transaction Result Callback");
            throw new BadRequestException("Invalid callback data.");
        }

        Optional<C2BTransaction> optionalC2BTransaction =
                c2BTransactionDao.findByTransactionReferenceAndStatus(callbackDTO.getBillRefNumber(), Constants.PROCESSING);

        if(optionalC2BTransaction.isEmpty()) {
            handleExternalRepayment(callbackDTO);
            return;
        }

        C2BTransaction c2BTransaction = optionalC2BTransaction.get();
        c2BTransaction = updateC2BTransactionFields(c2BTransaction, callbackDTO);

        c2BTransaction.setStatus(Constants.SUCCESS);

        c2BTransactionDao.save(c2BTransaction);
        c2BResultRequestService.prepareRequest(c2BTransaction);
    }

    public C2BTransaction updateC2BTransactionFields(C2BTransaction c2BTransaction, C2BPaybillResultDTO callbackDTO) {
        log.info("Updating C2B transaction fields");

        c2BTransaction.setStatusDescription("Transaction result callback received from M-Pesa.");
        c2BTransaction.setCallbackReceived(true);
        c2BTransaction.setCallbackBody(parseCallbackBody(callbackDTO));

        String dateStr = String.valueOf(callbackDTO.getTransTime());
        Date transactionDateTime = DateParser.parseMpesaTransactionDate(dateStr);

        c2BTransaction.setTransactionId(callbackDTO.getTransID());
        c2BTransaction.setTransactionCompletedAt(transactionDateTime);

        return c2BTransaction;
    }

    public void handleExternalRepayment(C2BPaybillResultDTO callbackDTO) {
        log.info("Handling external repayment for C2B Transaction Result: {}", callbackDTO.getBillRefNumber());

        C2BTransaction c2BTransaction = updateC2BTransactionFields(new C2BTransaction(), callbackDTO);

        c2BTransaction.setMsisdn(callbackDTO.getMsisdn());
        c2BTransaction.setStatus(Constants.RECONCILING);
        c2BTransaction.setOrigin(Constants.EXTERNAL_ORIGIN);
        c2BTransaction.setNationalId(callbackDTO.getBillRefNumber());
        c2BTransaction.setPaybillNumber(callbackDTO.getBusinessShortCode());
        c2BTransaction.setReceiverName(callbackDTO.getFirstName());
        c2BTransaction.setAmount(new BigDecimal(callbackDTO.getTransAmount()));
        c2BTransactionDao.save(c2BTransaction);

        HashMap<String, String> externalRepaymentRequest = new HashMap<>();
        externalRepaymentRequest.put("nationalId", c2BTransaction.getNationalId());
        externalRepaymentRequest.put("amountPaid", callbackDTO.getTransAmount());
        externalRepaymentRequest.put("msisdn", callbackDTO.getMsisdn());

        rabbitTemplate.convertAndSend(externalRepaymentQueue.getName(), externalRepaymentRequest);
    }

    public void handleExternalRepaymentResult(HashMap<String, String> externalRepaymentResult) {
        log.info("Handle external repayment result: {}", externalRepaymentResult);

        String loanContractExists = externalRepaymentResult.get("status");
        BigDecimal amountPaid = new BigDecimal(externalRepaymentResult.get("amountPaid"));
        String nationalId = externalRepaymentResult.get("nationalId");

        if(!externalRepaymentResult.isEmpty() && !loanContractExists.isEmpty() && !nationalId.isEmpty()) {
            Optional<C2BTransaction> optionalC2BTransaction =
                    c2BTransactionDao.findFirstByNationalIdAndAmountAndStatus(nationalId, amountPaid, Constants.RECONCILING);

            if(optionalC2BTransaction.isPresent()) {
                C2BTransaction c2BTransaction = optionalC2BTransaction.get();
                boolean success = Constants.SUCCESS.equals(loanContractExists);

                if(success) {
                    String phoneNumber =  externalRepaymentResult.get("phoneNumber");
                    String loanReference =  externalRepaymentResult.get("loanReference");
                    String totalOutstandingBalance =  externalRepaymentResult.get("totalOutstandingBalance");

                    c2BTransaction.setStatus(Constants.SUCCESS);
                    c2BTransaction.setBusinessReferenceNumber(loanReference);
                    c2BTransaction.setTransactionReference(generateTransactionReference(loanReference));
                    c2BTransaction.setMsisdn(phoneNumber);
                }
                else {
                    c2BTransaction.setStatus(Constants.RECONCILING_FAILED);
                    c2BTransaction.setStatusDescription("Unable to find loan contract to reconcile with.");
                }

                c2BTransactionDao.save(c2BTransaction);

                if (success) {
                    c2BResultRequestService.prepareRequest(c2BTransaction);
                }
            }
            else {
                log.error("Unable to find c2b transaction with the following parameters: {}",  externalRepaymentResult);
            }
        }

        log.error("Received invalid external repayment result");
    }

    private String generateTransactionReference(String loanReference) {
        long repaymentCount = c2BTransactionDao.countByBusinessReferenceNumber(loanReference) + 1;
        return String.format("%s_%03d", loanReference, repaymentCount);
    }

    public String parseCallbackBody(C2BPaybillResultDTO callbackDTO) {
        try {
            return objectMapper.writeValueAsString(callbackDTO);
        } catch (JsonProcessingException e) {
            log.error("Error parsing callback body: {}", callbackDTO, e);
            return null;
        }
    }

    public Page<C2BTransactionDTO> findByCriteria(C2BTransactionCriteria criteria, Pageable pageable) {
        log.debug("Finding c2b transactions by criteria: {}", criteria);
        var page = c2BTransactionDao.findAll(
                        C2BTransactionSpecification.byCriteria(criteria), pageable)
                .map(c2BTransactionMapper::toDto);
        log.info("Found {} transactions", page.getTotalElements());
        return page;
    }

    @EventListener
    public void handleUpdateC2BTransaction(UpdateC2BTransaction event) {
        log.info("Handling UpdateC2BTransaction event: {}", event);

        String refNumber = event.getRefNumber();

        if(refNumber == null || refNumber.isEmpty()) {
            log.error("Invalid loan number received in event: {}", event);
            return;
        }

        log.info("Received event to update C2B transaction for ref number: {}", refNumber);

        C2BTransaction c2BTransaction = c2BTransactionDao.findByTransactionReference(refNumber)
                .orElse(null);

        if(c2BTransaction == null) {
            log.error("No C2B transaction found for loan number: {}", refNumber);
            return;
        }

        c2BTransaction.setDynamicsNotified(true);
        update(c2BTransaction.getId(), c2BTransactionMapper.toDto(c2BTransaction));
        updateLoanRepayment(c2BTransaction);
    }

    public void updateLoanRepayment(C2BTransaction c2BTransaction) {
        HashMap<String, String> loanRepaymentResult = new HashMap<>();
        loanRepaymentResult.put("transactionReference", c2BTransaction.getTransactionId());
        loanRepaymentResult.put("loanReference", c2BTransaction.getBusinessReferenceNumber());
        loanRepaymentResult.put("repaymentReference", c2BTransaction.getTransactionReference());
        loanRepaymentResult.put("amountPaid", c2BTransaction.getAmount().toString());
        loanRepaymentResult.put("phoneNumber", c2BTransaction.getMsisdn());

        rabbitTemplate.convertAndSend(loanRepaymentResultQueue.getName(), loanRepaymentResult);
    }

    public TransactionHistoryDTO getTransactionHistory(String transactionReference) {
        log.info("Getting transaction history for transactionReference: {}", transactionReference);

        C2BTransaction c2BTransaction = c2BTransactionDao.findByTransactionReference(transactionReference)
                .orElseThrow(() -> new IllegalArgumentException("Transaction could not be found."));

        C2BResultRequest c2BResultRequest = c2BResultRequestService.findByRefNumber(transactionReference);

        TransactionHistoryDTO historyDTO = new TransactionHistoryDTO();

        TransactionHistoryDTO.Transaction transactionRequest = new TransactionHistoryDTO.Transaction();
        transactionRequest.setStatus(c2BTransaction.getStatus());
        transactionRequest.setCreatedAt(c2BTransaction.getCreatedAt());
//        transactionRequest.setRequestBody(b2CTransaction.getRequestBody());
        transactionRequest.setResponseBody(c2BTransaction.getResponseBody());
        historyDTO.setTransactionRequest(transactionRequest);

        TransactionHistoryDTO.Transaction transactionResult = new TransactionHistoryDTO.Transaction();
        transactionResult.setStatus(c2BTransaction.getCallbackReceived() ? Constants.SUCCESS : Constants.PENDING);
        transactionResult.setCreatedAt(c2BTransaction.getModifiedAt());
        transactionResult.setRequestBody(c2BTransaction.getCallbackBody());
        historyDTO.setTransactionResult(transactionResult);

        if(c2BResultRequest != null) {
            TransactionHistoryDTO.Transaction dynamicsRequest = new TransactionHistoryDTO.Transaction();
            dynamicsRequest.setStatus(c2BResultRequest.getStatus());
            dynamicsRequest.setCreatedAt(c2BResultRequest.getCreatedAt());
            dynamicsRequest.setRequestBody(c2BResultRequest.getRequestPayload());
            dynamicsRequest.setResponseBody(c2BResultRequest.getResponsePayload());
            historyDTO.setDynamicNotification(dynamicsRequest);
        }

        return historyDTO;
    }
}
