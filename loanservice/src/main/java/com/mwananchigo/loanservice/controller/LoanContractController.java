package com.mwananchigo.loanservice.controller;

import com.mwananchigo.loanservice.criteria.LoanContractCriteria;
import com.mwananchigo.loanservice.dto.LoanContractDTO;
import com.mwananchigo.loanservice.service.LoanContractService;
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
@RequestMapping("/api/loan-contracts")
public class LoanContractController {

    private static final Logger log = LoggerFactory.getLogger(LoanContractController.class);

    private final LoanContractService loanContractService;

    public LoanContractController(LoanContractService loanContractService) {
        this.loanContractService = loanContractService;
    }

//    @PostMapping
//    public ResponseEntity<?> createLoanContract(@Valid @RequestBody LoanContractDTO loanContractDTO) {
//        log.debug("REST request to create LoanContract: {}", loanContractDTO);
//        LoanContractDTO result = loanContractService.save(loanContractDTO);
//        return ResponseEntity.ok(GenericResponse.success("Loan contract created successfully.", result));
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<?> updateLoanContract(@PathVariable Long id,
//                                                @Valid @RequestBody LoanContractDTO loanContractDTO) {
//        log.debug("REST request to update LoanContract id {}: {}", id, loanContractDTO);
//        loanContractDTO.setId(id);
//        LoanContractDTO result = loanContractService.update(id, loanContractDTO);
//        return ResponseEntity.ok(GenericResponse.success("Loan contract updated successfully.", result));
//    }

    @GetMapping
    public ResponseEntity<?> getAllLoanContracts(LoanContractCriteria criteria,
                                                 @PageableDefault Pageable pageable) {
        log.debug("REST request to get LoanContracts by criteria: {}", criteria);
        Page<LoanContractDTO> page = loanContractService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getLoanContract(@PathVariable Long id) {
        log.debug("REST request to get LoanContract id {}", id);
        LoanContractDTO dto = loanContractService.findOne(id)
                .orElseThrow(() -> new BadRequestException("Loan contract not found with id " + id));
        return ResponseEntity.ok(GenericResponse.success(null, dto));
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> deleteLoanContract(@PathVariable Long id) {
//        log.debug("REST request to delete LoanContract id {}", id);
//        loanContractService.delete(id);
//        return ResponseEntity.ok(GenericResponse.success("Loan contract deleted successfully.", null));
//    }
}