package com.mwananchigo.loanservice.controller;

import com.mwananchigo.loanservice.criteria.LoanDetailsRequestCriteria;
import com.mwananchigo.loanservice.dto.LoanDetailsRequestDTO;
import com.mwananchigo.loanservice.service.LoanDetailsRequestService;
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
@RequestMapping("/api/loan-disbursement-status-requests")
public class LoanDetailsRequestController {
    private static final Logger log = LoggerFactory.getLogger(LoanDetailsRequestController.class);
    private final LoanDetailsRequestService service;

    public LoanDetailsRequestController(LoanDetailsRequestService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody LoanDetailsRequestDTO dto) {
        log.debug("REST request to create LoanDisbursementStatusRequest: {}", dto);
        LoanDetailsRequestDTO result = service.save(dto);
        return ResponseEntity.ok(GenericResponse.success("Created successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody LoanDetailsRequestDTO dto) {
        log.debug("REST request to update LoanDisbursementStatusRequest id {}: {}", id, dto);
        dto.setId(id);
        LoanDetailsRequestDTO result = service.update(id, dto);
        return ResponseEntity.ok(GenericResponse.success("Updated successfully.", result));
    }

    @GetMapping
    public ResponseEntity<?> getAll(LoanDetailsRequestCriteria criteria, @PageableDefault Pageable pageable) {
        log.debug("REST request to get LoanDisbursementStatusRequests by criteria: {}", criteria);
        Page<LoanDetailsRequestDTO> page = service.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, page.getContent()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        log.debug("REST request to get LoanDisbursementStatusRequest id {}", id);
        LoanDetailsRequestDTO dto = service.findOne(id)
                .orElseThrow(() -> new BadRequestException("Not found with id " + id));
        return ResponseEntity.ok(GenericResponse.success(null, dto));
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> delete(@PathVariable Long id) {
//        log.debug("REST request to delete LoanDisbursementStatusRequest id {}", id);
//        service.delete(id);
//        return ResponseEntity.ok(GenericResponse.success("Deleted successfully.", null));
//    }
}

