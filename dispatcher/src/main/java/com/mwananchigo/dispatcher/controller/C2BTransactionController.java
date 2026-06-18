package com.mwananchigo.dispatcher.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.mwananchigo.dispatcher.criteria.B2CTransactionCriteria;
import com.mwananchigo.dispatcher.criteria.C2BTransactionCriteria;
import com.mwananchigo.dispatcher.dto.*;
import com.mwananchigo.dispatcher.service.C2BTransactionService;
import com.mwananchigo.dispatcher.shared.constants.Constants;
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
@RequestMapping("/api/c2b-transactions")
public class C2BTransactionController {
    private final Logger log = LoggerFactory.getLogger(C2BTransactionController.class);

    private final C2BTransactionService c2BTransactionService;

    public C2BTransactionController(C2BTransactionService c2BTransactionService) {
        this.c2BTransactionService = c2BTransactionService;
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody C2BTransactionDTO c2BTransactionDTO) throws BadRequestException, JsonProcessingException {
        log.info("REST request to save C2BTransaction : {}", c2BTransactionDTO);

        c2BTransactionDTO = c2BTransactionService.populateFields(c2BTransactionDTO);

        if(c2BTransactionDTO.getStatus().equals(Constants.FAILED)) {
            log.error("C2B Transaction Failed: {}", c2BTransactionDTO);
            throw new IllegalArgumentException(c2BTransactionDTO.getStatusDescription());
        }

        HashMap<String, Object> map = new HashMap<>();
        map.put("transactionReference", c2BTransactionDTO.getTransactionReference());
        map.put("status", c2BTransactionDTO.getStatus());

        return ResponseEntity.ok(GenericResponse.success("Transaction processed successfully.", map));
    }

    @PostMapping("/results")
    public ResponseEntity<?> processResultCallback(@RequestBody C2BPaybillResultDTO callbackDTO) throws BadRequestException {
        log.info("Received C2B Transaction Result Callback: {}", callbackDTO);
        c2BTransactionService.processResultCallback(callbackDTO);
        return ResponseEntity.ok(GenericResponse.success("Callback processed successfully.", null));
    }

    @GetMapping
    public ResponseEntity<?> listTransactions(
            C2BTransactionCriteria criteria,
            @PageableDefault Pageable pageable) {
        Page<C2BTransactionDTO> page = c2BTransactionService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @GetMapping("/history")
    public ResponseEntity<?> getTransactionHistory(@RequestParam String transactionReference) {
        log.info("REST request to get transaction processing history: {}", transactionReference);

        TransactionHistoryDTO response = c2BTransactionService.getTransactionHistory(transactionReference);
        return ResponseEntity.ok(GenericResponse.success("Transaction history retrieved successfully.", response));
    }
}
