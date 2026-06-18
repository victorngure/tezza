package com.mwananchigo.dispatcher.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.mwananchigo.dispatcher.criteria.B2CTransactionCriteria;
import com.mwananchigo.dispatcher.dto.B2CTransactionDTO;
import com.mwananchigo.dispatcher.dto.TransactionHistoryDTO;
import com.mwananchigo.dispatcher.integration.mpesa.dto.B2CTransactionResultDTO;
import com.mwananchigo.dispatcher.service.B2CTransactionService;
import com.mwananchigo.dispatcher.shared.generic.GenericResponse;
import com.mwananchigo.dispatcher.shared.pagination.PaginatorUtil;
import org.apache.coyote.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
@RequestMapping("/api/b2c-transactions")
public class B2CTransactionController {
    private final Logger log = LoggerFactory.getLogger(B2CTransactionController.class);

    private final B2CTransactionService b2CTransactionService;

    public B2CTransactionController(B2CTransactionService b2CTransactionService) {
        this.b2CTransactionService = b2CTransactionService;
    }

//    @PostMapping
//    public ResponseEntity<?> save(@RequestBody B2CTransactionDTO b2cTransactionDTO) throws BadRequestException, JsonProcessingException {
//        log.info("REST request to save B2CTransaction : {}", b2cTransactionDTO);
//
//        B2CTransactionDTO result = b2CTransactionService.populateTransactionFields(b2cTransactionDTO);
//        log.info("Charge created with id: {}", result.getId());
//
//        HashMap<String, Object> map = new HashMap<>();
//        map.put("transactionReference", result.getOriginatorConversationId());
//        map.put("status", result.getStatus());
//
//        return ResponseEntity.ok(GenericResponse.success("Transaction processed successfully.", map));
//    }

    @PostMapping("/results")
    public ResponseEntity<?> processResultCallback(@RequestBody B2CTransactionResultDTO callbackDTO) throws BadRequestException {
        log.info("Received B2C Transaction Result Callback: {}", callbackDTO);
        b2CTransactionService.processResultCallback(callbackDTO);
        return ResponseEntity.ok(GenericResponse.success("Callback processed successfully.", null));
    }

    @GetMapping
    public ResponseEntity<?> listTransactions(
            B2CTransactionCriteria criteria,
            @PageableDefault Pageable pageable) {
        Page<B2CTransactionDTO> page = b2CTransactionService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @GetMapping("/history")
    public ResponseEntity<?> getTransactionHistory(@RequestParam String transactionReference) {
        log.info("REST request to get transaction processing history: {}", transactionReference);

        TransactionHistoryDTO response = b2CTransactionService.getTransactionHistory(transactionReference);
        return ResponseEntity.ok(GenericResponse.success("Transaction history retrieved successfully.", response));
    }
}
