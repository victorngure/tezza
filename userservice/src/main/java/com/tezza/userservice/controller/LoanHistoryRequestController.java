package com.tezza.userservice.controller;

import com.tezza.userservice.criteria.LoanHistoryRequestCriteria;
import com.tezza.userservice.dto.LoanHistoryRequestDTO;
import com.tezza.userservice.service.LoanHistoryRequestService;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.shared.generic.GenericResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loan-history-request")
public class LoanHistoryRequestController {

    private final LoanHistoryRequestService loanHistoryRequestService;

    public LoanHistoryRequestController(LoanHistoryRequestService loanHistoryRequestService) {
        this.loanHistoryRequestService = loanHistoryRequestService;
    }

    @PostMapping
    public ResponseEntity<?> createLoanHistoryRequest(@Valid @RequestBody LoanHistoryRequestDTO loanHistoryRequestDTO) {
        ResponseEntity<?> result = loanHistoryRequestService.save(loanHistoryRequestDTO);
        return ResponseEntity.ok(GenericResponse.success("Loan history request saved successfully.", result.getBody()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateLoanHistoryRequest(
            @PathVariable Long id,
            @Valid @RequestBody LoanHistoryRequestDTO loanHistoryRequestDTO) {
        loanHistoryRequestDTO.setId(id);
        LoanHistoryRequestDTO result = loanHistoryRequestService.update(loanHistoryRequestDTO);
        return ResponseEntity.ok(GenericResponse.success("Loan history request updated successfully.", result));
    }

    @GetMapping
    public ResponseEntity<?> getAllLoanHistoryRequests(
            LoanHistoryRequestCriteria criteria,
            @PageableDefault Pageable pageable) {
        Page<LoanHistoryRequestDTO> page = loanHistoryRequestService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, page.getContent()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getLoanHistoryRequest(@PathVariable Long id) {
        LoanHistoryRequestDTO dto = loanHistoryRequestService.findOne(id)
                .orElseThrow(() -> new BadRequestException("Loan history request not found with id " + id));
        return ResponseEntity.ok(GenericResponse.success(null, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteLoanHistoryRequest(@PathVariable Long id) {
        loanHistoryRequestService.delete(id);
        return ResponseEntity.ok(GenericResponse.success("Loan history request deleted successfully.", null));
    }
}