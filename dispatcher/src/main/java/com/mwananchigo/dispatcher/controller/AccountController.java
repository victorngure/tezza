package com.mwananchigo.dispatcher.controller;

import com.mwananchigo.dispatcher.criteria.AccountCriteria;
import com.mwananchigo.dispatcher.dto.AccountDTO;
import com.mwananchigo.dispatcher.service.AccountService;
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
@RequestMapping("/api/accounts")
public class AccountController {
    private final Logger log = LoggerFactory.getLogger(AccountController.class);

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<?> createAccount(@RequestBody AccountDTO accountDTO) {
        log.info("REST request to save Account : {}", accountDTO);
        AccountDTO result = accountService.save(accountDTO);
        return ResponseEntity.ok(GenericResponse.success("Account created successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAccount(@PathVariable Long id, @RequestBody AccountDTO accountDTO) {
        log.info("REST request to update Account : {}", accountDTO);
        AccountDTO result = accountService.update(id, accountDTO);
        return ResponseEntity.ok(GenericResponse.success("Account updated successfully.", result));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getAccount(@PathVariable Long id) {
        log.info("REST request to get Account : {}", id);
        AccountDTO result = accountService.findOne(id);
        return ResponseEntity.ok(GenericResponse.success(null, result));
    }

    @GetMapping
    public ResponseEntity<?> getAllAccounts(AccountCriteria criteria, @PageableDefault Pageable pageable) {
        log.info("REST request to get Accounts by criteria: {}", criteria);
        Page<AccountDTO> page = accountService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAccount(@PathVariable Long id) {
        log.info("REST request to delete Account : {}", id);
        accountService.delete(id);
        return ResponseEntity.ok(GenericResponse.success("Account deleted successfully.", null));
    }
}
