package com.tezza.userservice.controller;

import com.tezza.userservice.criteria.LoanHistoryCriteria;
import com.tezza.userservice.dto.LoanHistoryDTO;
import com.tezza.userservice.service.LoanHistoryService;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.shared.generic.GenericResponse;
import com.tezza.userservice.shared.pagination.PaginatorUtil;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loan-history")
public class LoanHistoryController {

    private final LoanHistoryService loanHistoryService;

    public LoanHistoryController(LoanHistoryService loanHistoryService) {
        this.loanHistoryService = loanHistoryService;
    }

    @PostMapping
    public ResponseEntity<?> createLoanHistory(@Valid @RequestBody LoanHistoryDTO loanHistoryDTO) {
        LoanHistoryDTO result = loanHistoryService.save(loanHistoryDTO);
        return ResponseEntity.ok(GenericResponse.success("Loan history saved successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateLoanHistory(
            @PathVariable Long id,
            @Valid @RequestBody LoanHistoryDTO loanHistoryDTO) {
        loanHistoryDTO.setId(id);
        LoanHistoryDTO result = loanHistoryService.update(loanHistoryDTO);
        return ResponseEntity.ok(GenericResponse.success("Loan history updated successfully.", result));
    }

    @GetMapping
    public ResponseEntity<?> getAllLoanHistories(
            LoanHistoryCriteria criteria,
            @PageableDefault Pageable pageable) {
        Page<LoanHistoryDTO> page = loanHistoryService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getLoanHistory(@PathVariable Long id) {
        LoanHistoryDTO loanHistoryDTO = loanHistoryService.findOne(id)
                .orElseThrow(() -> new BadRequestException("Loan history not found with id " + id));
        return ResponseEntity.ok(GenericResponse.success(null, loanHistoryDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteLoanHistory(@PathVariable Long id) {
        loanHistoryService.delete(id);
        return ResponseEntity.ok(GenericResponse.success("Loan history deleted successfully.", null));
    }
}