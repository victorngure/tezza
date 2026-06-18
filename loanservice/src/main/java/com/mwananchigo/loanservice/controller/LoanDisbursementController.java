package com.mwananchigo.loanservice.controller;

import com.mwananchigo.loanservice.criteria.LoanDisbursementCriteria;
import com.mwananchigo.loanservice.dto.LoanDetailsDTO;
import com.mwananchigo.loanservice.service.LoanDisbursementService;
import com.mwananchigo.loanservice.shared.exceptions.BadRequestException;
import com.mwananchigo.loanservice.shared.generic.GenericResponse;
import com.mwananchigo.loanservice.shared.pagination.PaginatorUtil;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loan-disbursements")
public class LoanDisbursementController {
    private static final Logger log = LoggerFactory.getLogger(LoanDisbursementController.class);
    private final LoanDisbursementService loanDisbursementService;

    public LoanDisbursementController(LoanDisbursementService loanDisbursementService) {
        this.loanDisbursementService = loanDisbursementService;
    }

    @PostMapping
    public ResponseEntity<?> createLoanDisbursement(@Valid @RequestBody LoanDetailsDTO loanDetailsDTO) {
        log.debug("REST request to create LoanDisbursement: {}", loanDetailsDTO);
        LoanDetailsDTO result = loanDisbursementService.save(loanDetailsDTO);
        return ResponseEntity.ok(GenericResponse.success("Loan disbursement created successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateLoanDisbursement(@PathVariable Long id,
                                                    @Valid @RequestBody LoanDetailsDTO loanDetailsDTO) {
        log.debug("REST request to update LoanDisbursement id {}: {}", id, loanDetailsDTO);
        loanDetailsDTO.setId(id);
        LoanDetailsDTO result = loanDisbursementService.update(id, loanDetailsDTO);
        return ResponseEntity.ok(GenericResponse.success("Loan disbursement updated successfully.", result));
    }

    @GetMapping
    public ResponseEntity<?> getAllLoanDisbursements(LoanDisbursementCriteria criteria,
                                                     @PageableDefault Pageable pageable) {
        log.debug("REST request to get LoanDisbursements by criteria: {}", criteria);
        Page<LoanDetailsDTO> page = loanDisbursementService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getLoanDisbursement(@PathVariable Long id) {
        log.debug("REST request to get LoanDisbursement id {}", id);
        LoanDetailsDTO dto = loanDisbursementService.findOne(id)
                .orElseThrow(() -> new BadRequestException("Loan disbursement not found with id " + id));
        return ResponseEntity.ok(GenericResponse.success(null, dto));
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> deleteLoanDisbursement(@PathVariable Long id) {
//        log.debug("REST request to delete LoanDisbursement id {}", id);
//        loanDisbursementService.delete(id);
//        return ResponseEntity.ok(GenericResponse.success("Loan disbursement deleted successfully.", null));
//    }
}

