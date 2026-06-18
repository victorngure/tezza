package com.mwananchigo.loanservice.controller;

import com.mwananchigo.loanservice.criteria.RepaymentScheduleCriteria;
import com.mwananchigo.loanservice.dto.RepaymentScheduleDTO;
import com.mwananchigo.loanservice.service.RepaymentScheduleService;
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
@RequestMapping("/api/repayment-schedules")
public class RepaymentScheduleController {

    private static final Logger log = LoggerFactory.getLogger(RepaymentScheduleController.class);

    private final RepaymentScheduleService repaymentScheduleService;

    public RepaymentScheduleController(RepaymentScheduleService repaymentScheduleService) {
        this.repaymentScheduleService = repaymentScheduleService;
    }

    @PostMapping
    public ResponseEntity<?> createRepaymentSchedule(@Valid @RequestBody RepaymentScheduleDTO repaymentScheduleDTO) {
        log.debug("REST request to create RepaymentSchedule: {}", repaymentScheduleDTO);
        RepaymentScheduleDTO result = repaymentScheduleService.save(repaymentScheduleDTO);
        return ResponseEntity.ok(GenericResponse.success("Repayment schedule created successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateRepaymentSchedule(@PathVariable Long id,
                                                     @Valid @RequestBody RepaymentScheduleDTO repaymentScheduleDTO) {
        log.debug("REST request to update RepaymentSchedule id {}: {}", id, repaymentScheduleDTO);
        repaymentScheduleDTO.setId(id);
        RepaymentScheduleDTO result = repaymentScheduleService.update(id, repaymentScheduleDTO);
        return ResponseEntity.ok(GenericResponse.success("Repayment schedule updated successfully.", result));
    }

    @GetMapping
    public ResponseEntity<?> getAllRepaymentSchedules(RepaymentScheduleCriteria criteria,
                                                     @PageableDefault Pageable pageable) {
        log.debug("REST request to get RepaymentSchedules by criteria: {}", criteria);
        Page<RepaymentScheduleDTO> page = repaymentScheduleService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getRepaymentSchedule(@PathVariable Long id) {
        log.debug("REST request to get RepaymentSchedule id {}", id);
        RepaymentScheduleDTO dto = repaymentScheduleService.findOne(id)
                .orElseThrow(() -> new BadRequestException("Repayment schedule not found with id " + id));
        return ResponseEntity.ok(GenericResponse.success(null, dto));
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> deleteRepaymentSchedule(@PathVariable Long id) {
//        log.debug("REST request to delete RepaymentSchedule id {}", id);
//        repaymentScheduleService.delete(id);
//        return ResponseEntity.ok(GenericResponse.success("Repayment schedule deleted successfully.", null));
//    }
}

