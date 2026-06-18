package com.mwananchigo.loanservice.controller;

import com.mwananchigo.loanservice.criteria.LoanTopupRequestCriteria;
import com.mwananchigo.loanservice.dto.LoanTopupRequestDTO;
import com.mwananchigo.loanservice.service.LoanTopupRequestService;
import com.mwananchigo.loanservice.shared.exceptions.BadRequestException;
import com.mwananchigo.loanservice.shared.generic.GenericResponse;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loan-topup-requests")
public class LoanTopupRequestController {
    private static final Logger log = LoggerFactory.getLogger(LoanTopupRequestController.class);
    private final LoanTopupRequestService loanTopupRequestService;

    public LoanTopupRequestController(LoanTopupRequestService loanTopupRequestService) {
        this.loanTopupRequestService = loanTopupRequestService;
    }

    @PostMapping
    public ResponseEntity<?> createLoanTopupRequest(@Valid @RequestBody LoanTopupRequestDTO dto) {
        log.debug("REST request to create LoanTopupRequest: {}", dto);
        LoanTopupRequestDTO result = loanTopupRequestService.save(dto);
        return ResponseEntity.ok(GenericResponse.success("Loan topup request created successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateLoanTopupRequest(@PathVariable Long id,
                                                    @Valid @RequestBody LoanTopupRequestDTO dto) {
        log.debug("REST request to update LoanTopupRequest id {}: {}", id, dto);
        dto.setId(id);
        LoanTopupRequestDTO result = loanTopupRequestService.update(id, dto);
        return ResponseEntity.ok(GenericResponse.success("Loan topup request updated successfully.", result));
    }

    @GetMapping
    public ResponseEntity<?> getAllLoanTopupRequests(LoanTopupRequestCriteria criteria,
                                                    @PageableDefault Pageable pageable) {
        log.debug("REST request to get LoanTopupRequests by criteria: {}", criteria);
        Page<LoanTopupRequestDTO> page = loanTopupRequestService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, page.getContent()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getLoanTopupRequest(@PathVariable Long id) {
        log.debug("REST request to get LoanTopupRequest id {}", id);
        LoanTopupRequestDTO dto = loanTopupRequestService.findOne(id)
                .orElseThrow(() -> new BadRequestException("Loan topup request not found with id " + id));
        return ResponseEntity.ok(GenericResponse.success(null, dto));
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> deleteLoanTopupRequest(@PathVariable Long id) {
//        log.debug("REST request to delete LoanTopupRequest id {}", id);
//        loanTopupRequestService.delete(id);
//        return ResponseEntity.ok(GenericResponse.success("Loan topup request deleted successfully.", null));
//    }
}

