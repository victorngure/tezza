package com.mwananchigo.loanservice.controller;

import com.mwananchigo.loanservice.criteria.LoanBookingRequestCriteria;
import com.mwananchigo.loanservice.dto.LoanBookingRequestDTO;
import com.mwananchigo.loanservice.service.LoanBookingRequestService;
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
@RequestMapping("/api/loan-booking-requests")
public class LoanBookingRequestController {

    private static final Logger log = LoggerFactory.getLogger(LoanBookingRequestController.class);

    private final LoanBookingRequestService loanBookingRequestService;

    public LoanBookingRequestController(LoanBookingRequestService loanBookingRequestService) {
        this.loanBookingRequestService = loanBookingRequestService;
    }

    @PostMapping
    public ResponseEntity<?> createLoanBookingRequest(@Valid @RequestBody LoanBookingRequestDTO dto) {
        log.debug("REST request to create LoanBookingRequest: {}", dto);
        LoanBookingRequestDTO result = loanBookingRequestService.save(dto);
        return ResponseEntity.ok(GenericResponse.success("Loan booking request created successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateLoanBookingRequest(@PathVariable Long id,
                                                      @Valid @RequestBody LoanBookingRequestDTO dto) {
        log.debug("REST request to update LoanBookingRequest id {}: {}", id, dto);
        dto.setId(id);
        LoanBookingRequestDTO result = loanBookingRequestService.update(id, dto);
        return ResponseEntity.ok(GenericResponse.success("Loan booking request updated successfully.", result));
    }

    @GetMapping
    public ResponseEntity<?> getAllLoanBookingRequests(LoanBookingRequestCriteria criteria,
                                                      @PageableDefault Pageable pageable) {
        log.debug("REST request to get LoanBookingRequests by criteria: {}", criteria);
        Page<LoanBookingRequestDTO> page = loanBookingRequestService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, page.getContent()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getLoanBookingRequest(@PathVariable Long id) {
        log.debug("REST request to get LoanBookingRequest id {}", id);
        LoanBookingRequestDTO dto = loanBookingRequestService.findOne(id)
                .orElseThrow(() -> new BadRequestException("Loan booking request not found with id " + id));
        return ResponseEntity.ok(GenericResponse.success(null, dto));
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> deleteLoanBookingRequest(@PathVariable Long id) {
//        log.debug("REST request to delete LoanBookingRequest id {}", id);
//        loanBookingRequestService.delete(id);
//        return ResponseEntity.ok(GenericResponse.success("Loan booking request deleted successfully.", null));
//    }
}

