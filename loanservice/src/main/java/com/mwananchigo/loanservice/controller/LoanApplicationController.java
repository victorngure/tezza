package com.mwananchigo.loanservice.controller;

import com.mwananchigo.loanservice.criteria.LoanApplicationCriteria;
import com.mwananchigo.loanservice.dto.LoanApplicationDTO;
import com.mwananchigo.loanservice.dto.LoanDisbursementClaimRequestDTO;
import com.mwananchigo.loanservice.service.LoanApplicationService;
import com.mwananchigo.loanservice.shared.exceptions.BadRequestException;
import com.mwananchigo.loanservice.shared.generic.GenericResponse;
import com.mwananchigo.loanservice.shared.pagination.PaginatorUtil;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/loan-applications")
public class LoanApplicationController {
    private final LoanApplicationService loanApplicationService;

    public LoanApplicationController(LoanApplicationService loanApplicationService) {
        this.loanApplicationService = loanApplicationService;
    }

    @PostMapping
    public ResponseEntity<?> createLoanApplication(@Valid @RequestBody LoanApplicationDTO loanApplicationDTO) {
        LoanApplicationDTO result = loanApplicationService.save(loanApplicationDTO);
        return ResponseEntity.ok(GenericResponse.success("Loan application saved successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateLoanApplication(
            @PathVariable Long id,
            @Valid @RequestBody LoanApplicationDTO loanApplicationDTO) {
        loanApplicationDTO.setId(id);
        LoanApplicationDTO result = loanApplicationService.update(id, loanApplicationDTO);
        return ResponseEntity.ok(GenericResponse.success("Loan application updated successfully.", result));
    }

    @GetMapping
    public ResponseEntity<?> getAllLoanApplications(
            LoanApplicationCriteria criteria,
            @PageableDefault Pageable pageable) {
        Page<LoanApplicationDTO> page = loanApplicationService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getLoanApplication(@PathVariable Long id) {
        LoanApplicationDTO loanApplicationDTO = loanApplicationService.findOne(id)
                .orElseThrow(() -> new BadRequestException("Loan application not found with id " + id));
        return ResponseEntity.ok(GenericResponse.success(null, loanApplicationDTO));
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> deleteLoanApplication(@PathVariable Long id) {
//        loanApplicationService.delete(id);
//        return ResponseEntity.ok(GenericResponse.success("Loan application deleted successfully.", null));
//    }

    @PostMapping("/claim-disbursement")
    public ResponseEntity<?> claimDisbursement(@RequestBody LoanDisbursementClaimRequestDTO request) {
        int updatedRows = loanApplicationService.claimForDisbursement(request);
        return ResponseEntity.ok(GenericResponse.success("Loan disbursement claim processed successfully.", updatedRows));
    }
}
