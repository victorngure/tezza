package com.mwananchigo.loanservice.controller;

import com.mwananchigo.loanservice.criteria.LoanRepaymentCriteria;
import com.mwananchigo.loanservice.dto.LoanRepaymentDTO;
import com.mwananchigo.loanservice.service.LoanRepaymentService;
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
@RequestMapping("/api/loan-repayments")
public class LoanRepaymentController {
    private static final Logger log = LoggerFactory.getLogger(LoanRepaymentController.class);
    private final LoanRepaymentService loanRepaymentService;

    public LoanRepaymentController(LoanRepaymentService loanRepaymentService) {
        this.loanRepaymentService = loanRepaymentService;
    }

    @PostMapping
    public ResponseEntity<?> createLoanRepayment(@Valid @RequestBody LoanRepaymentDTO loanRepaymentDTO) {
        log.debug("REST request to create LoanRepayment: {}", loanRepaymentDTO);
        LoanRepaymentDTO result = loanRepaymentService.save(loanRepaymentDTO);
        return ResponseEntity.ok(GenericResponse.success("Loan repayment created successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateLoanRepayment(@PathVariable Long id,
                                                 @Valid @RequestBody LoanRepaymentDTO loanRepaymentDTO) {
        log.debug("REST request to update LoanRepayment id {}: {}", id, loanRepaymentDTO);
        loanRepaymentDTO.setId(id);
        LoanRepaymentDTO result = loanRepaymentService.update(id, loanRepaymentDTO);
        return ResponseEntity.ok(GenericResponse.success("Loan repayment updated successfully.", result));
    }

    @GetMapping
    public ResponseEntity<?> getAllLoanRepayments(LoanRepaymentCriteria criteria,
                                                  @PageableDefault Pageable pageable) {
        log.debug("REST request to get LoanRepayments by criteria: {}", criteria);
        Page<LoanRepaymentDTO> page = loanRepaymentService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getLoanRepayment(@PathVariable Long id) {
        log.debug("REST request to get LoanRepayment id {}", id);
        LoanRepaymentDTO dto = loanRepaymentService.findOne(id)
                .orElseThrow(() -> new BadRequestException("Loan repayment not found with id " + id));
        return ResponseEntity.ok(GenericResponse.success(null, dto));
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> deleteLoanRepayment(@PathVariable Long id) {
//        log.debug("REST request to delete LoanRepayment id {}", id);
//        loanRepaymentService.delete(id);
//        return ResponseEntity.ok(GenericResponse.success("Loan repayment deleted successfully.", null));
//    }
}

