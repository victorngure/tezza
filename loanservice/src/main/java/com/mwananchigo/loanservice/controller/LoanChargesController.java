package com.mwananchigo.loanservice.controller;

import com.mwananchigo.loanservice.criteria.LoanChargesCriteria;
import com.mwananchigo.loanservice.dto.LoanChargesDTO;
import com.mwananchigo.loanservice.service.LoanChargesService;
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
@RequestMapping("/api/loan-charges")
public class LoanChargesController {

    private static final Logger log = LoggerFactory.getLogger(LoanChargesController.class);

    private final LoanChargesService loanChargesService;

    public LoanChargesController(LoanChargesService loanChargesService) {
        this.loanChargesService = loanChargesService;
    }

    @PostMapping
    public ResponseEntity<?> createLoanCharge(@Valid @RequestBody LoanChargesDTO loanChargesDTO) {
        log.debug("REST request to create LoanCharge: {}", loanChargesDTO);
        LoanChargesDTO result = loanChargesService.save(loanChargesDTO);
        return ResponseEntity.ok(GenericResponse.success("Loan charge created successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateLoanCharge(@PathVariable Long id,
                                              @Valid @RequestBody LoanChargesDTO loanChargesDTO) {
        log.debug("REST request to update LoanCharge id {}: {}", id, loanChargesDTO);
        loanChargesDTO.setId(id);
        LoanChargesDTO result = loanChargesService.update(id, loanChargesDTO);
        return ResponseEntity.ok(GenericResponse.success("Loan charge updated successfully.", result));
    }

    @GetMapping
    public ResponseEntity<?> getAllLoanCharges(LoanChargesCriteria criteria,
                                               @PageableDefault Pageable pageable) {
        log.debug("REST request to get LoanCharges by criteria: {}", criteria);
        Page<LoanChargesDTO> page = loanChargesService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getLoanCharge(@PathVariable Long id) {
        log.debug("REST request to get LoanCharge id {}", id);
        LoanChargesDTO dto = loanChargesService.findOne(id)
                .orElseThrow(() -> new BadRequestException("Loan charge not found with id " + id));
        return ResponseEntity.ok(GenericResponse.success(null, dto));
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> deleteLoanCharge(@PathVariable Long id) {
//        log.debug("REST request to delete LoanCharge id {}", id);
//        loanChargesService.delete(id);
//        return ResponseEntity.ok(GenericResponse.success("Loan charge deleted successfully.", null));
//    }
}

