package com.mwananchigo.dispatcher.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.mwananchigo.dispatcher.criteria.AccountBalanceRequestCriteria;
import com.mwananchigo.dispatcher.dto.AccountBalanceRequestDTO;
import com.mwananchigo.dispatcher.integration.mpesa.dto.BalanceResultDTO;
import com.mwananchigo.dispatcher.service.AccountBalanceRequestService;
import com.mwananchigo.dispatcher.shared.generic.GenericResponse;
import com.mwananchigo.dispatcher.shared.pagination.PaginatorUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/account-balance-requests")
public class AccountBalanceRequestController {
    private final Logger log = LoggerFactory.getLogger(AccountBalanceRequestController.class);

    private final AccountBalanceRequestService accountBalanceRequestService;

    public AccountBalanceRequestController(AccountBalanceRequestService accountBalanceRequestService) {
        this.accountBalanceRequestService = accountBalanceRequestService;
    }

    @PostMapping
    public ResponseEntity<?> createAccountBalanceRequest(@RequestBody AccountBalanceRequestDTO dto) throws JsonProcessingException {
        log.info("REST request to save AccountBalanceRequest : {}", dto);
        AccountBalanceRequestDTO result = accountBalanceRequestService.prepareRequest(dto);
        return ResponseEntity.ok(GenericResponse.success("Account balance request created successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAccountBalanceRequest(@PathVariable Long id, @RequestBody AccountBalanceRequestDTO dto) {
        log.info("REST request to update AccountBalanceRequest : {}", dto);
        AccountBalanceRequestDTO result = accountBalanceRequestService.update(id, dto);
        return ResponseEntity.ok(GenericResponse.success("Account balance request updated successfully.", result));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getAccountBalanceRequest(@PathVariable Long id) {
        log.info("REST request to get AccountBalanceRequest : {}", id);
        AccountBalanceRequestDTO result = accountBalanceRequestService.findOne(id);
        return ResponseEntity.ok(GenericResponse.success(null, result));
    }

    @GetMapping
    public ResponseEntity<?> getAllAccountBalanceRequests(
            AccountBalanceRequestCriteria criteria,
            @PageableDefault Pageable pageable
    ) {
        log.info("REST request to get AccountBalanceRequests by criteria: {}", criteria);
        Page<AccountBalanceRequestDTO> page = accountBalanceRequestService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAccountBalanceRequest(@PathVariable Long id) {
        log.info("REST request to delete AccountBalanceRequest : {}", id);
        accountBalanceRequestService.delete(id);
        return ResponseEntity.ok(GenericResponse.success("Account balance request deleted successfully.", null));
    }

    @PostMapping("/results")
    public ResponseEntity<?> results(@RequestBody String dto) {
        log.info("REST request to save AccountBalanceRequest : {}", dto);
        accountBalanceRequestService.processResultCallback(dto);
        return ResponseEntity.ok(GenericResponse.success("Account balance request updated successfully.", null));
    }
}
