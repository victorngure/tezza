package com.mwananchigo.loanservice.controller;

import com.mwananchigo.loanservice.criteria.RepaymentReminderCriteria;
import com.mwananchigo.loanservice.dto.RepaymentReminderDTO;
import com.mwananchigo.loanservice.service.RepaymentReminderService;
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
@RequestMapping("/api/repayment-reminders")
public class RepaymentReminderController {
    private static final Logger log = LoggerFactory.getLogger(RepaymentReminderController.class);

    private final RepaymentReminderService repaymentReminderService;

    public RepaymentReminderController(RepaymentReminderService repaymentReminderService) {
        this.repaymentReminderService = repaymentReminderService;
    }

    @PostMapping
    public ResponseEntity<?> createRepaymentReminder(@Valid @RequestBody RepaymentReminderDTO repaymentReminderDTO) {
        log.debug("REST request to create repayment reminder configuration: {}", repaymentReminderDTO);
        RepaymentReminderDTO result = repaymentReminderService.save(repaymentReminderDTO);
        return ResponseEntity.ok(GenericResponse.success("Repayment reminder configuration created successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateRepaymentReminder(@PathVariable Long id,
                                                     @Valid @RequestBody RepaymentReminderDTO repaymentReminderDTO) {
        log.debug("REST request to update repayment reminder id {}: {}", id, repaymentReminderDTO);
        repaymentReminderDTO.setId(id);
        RepaymentReminderDTO result = repaymentReminderService.update(id, repaymentReminderDTO);
        return ResponseEntity.ok(GenericResponse.success("Repayment reminder configuration updated successfully.", result));
    }

    @GetMapping
    public ResponseEntity<?> getAllRepaymentReminders(RepaymentReminderCriteria criteria,
                                                      @PageableDefault Pageable pageable) {
        log.debug("REST request to get repayment reminders by criteria: {}", criteria);
        Page<RepaymentReminderDTO> page = repaymentReminderService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getRepaymentReminder(@PathVariable Long id) {
        log.debug("REST request to get repayment reminder id {}", id);
        RepaymentReminderDTO dto = repaymentReminderService.findOne(id)
                .orElseThrow(() -> new BadRequestException("Repayment reminder not found with id " + id));
        return ResponseEntity.ok(GenericResponse.success(null, dto));
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> deleteRepaymentReminder(@PathVariable Long id) {
//        log.debug("REST request to delete repayment reminder id {}", id);
//        repaymentReminderService.delete(id);
//        return ResponseEntity.ok(GenericResponse.success("Repayment reminder configuration deleted successfully.", null));
//    }
}
