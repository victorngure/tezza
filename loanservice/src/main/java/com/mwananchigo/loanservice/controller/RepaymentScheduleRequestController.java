package com.mwananchigo.loanservice.controller;

import com.mwananchigo.loanservice.criteria.RepaymentScheduleRequestCriteria;
import com.mwananchigo.loanservice.dto.RepaymentScheduleDTO;
import com.mwananchigo.loanservice.dto.RepaymentScheduleRequestDTO;
import com.mwananchigo.loanservice.service.RepaymentScheduleRequestService;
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

import java.util.List;

@RestController
@RequestMapping("/api/repayment-schedule-requests")
public class RepaymentScheduleRequestController {
    private static final Logger log = LoggerFactory.getLogger(RepaymentScheduleRequestController.class);
    private final RepaymentScheduleRequestService service;

    public RepaymentScheduleRequestController(RepaymentScheduleRequestService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody RepaymentScheduleRequestDTO dto) {
        log.debug("REST request to create RepaymentScheduleRequest: {}", dto);
        List<RepaymentScheduleDTO> result = service.save(dto);
        return ResponseEntity.ok(GenericResponse.success("Created successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody RepaymentScheduleRequestDTO dto) {
        log.debug("REST request to update RepaymentScheduleRequest id {}: {}", id, dto);
        dto.setId(id);
        RepaymentScheduleRequestDTO result = service.update(id, dto);
        return ResponseEntity.ok(GenericResponse.success("Updated successfully.", result));
    }

    @GetMapping
    public ResponseEntity<?> getAll(RepaymentScheduleRequestCriteria criteria, @PageableDefault Pageable pageable) {
        log.debug("REST request to get RepaymentScheduleRequests by criteria: {}", criteria);
        Page<RepaymentScheduleRequestDTO> page = service.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, page.getContent()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        log.debug("REST request to get RepaymentScheduleRequest id {}", id);
        RepaymentScheduleRequestDTO dto = service.findOne(id)
                .orElseThrow(() -> new BadRequestException("Not found with id " + id));
        return ResponseEntity.ok(GenericResponse.success(null, dto));
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> delete(@PathVariable Long id) {
//        log.debug("REST request to delete RepaymentScheduleRequest id {}", id);
//        service.delete(id);
//        return ResponseEntity.ok(GenericResponse.success("Deleted successfully.", null));
//    }
}

