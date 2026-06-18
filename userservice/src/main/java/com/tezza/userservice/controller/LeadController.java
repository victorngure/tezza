package com.tezza.userservice.controller;

import com.tezza.userservice.criteria.LeadCriteria;
import com.tezza.userservice.dto.LeadDTO;
import com.tezza.userservice.service.LeadService;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.shared.generic.GenericResponse;
import com.tezza.userservice.shared.pagination.PaginatorUtil;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
@RequestMapping("/api/leads")
public class LeadController {
    private final LeadService leadService;

    public LeadController(LeadService leadService) {
        this.leadService = leadService;
    }

    @PostMapping("")
    public ResponseEntity<?> create(@RequestBody LeadDTO leadDTO) {
        if (leadDTO.getId() != null) {
            throw new BadRequestException("new lead cannot already have an ID");
        }

        LeadDTO result = leadService.save(leadDTO);
        return ResponseEntity.ok(GenericResponse.success("Lead saved successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody LeadDTO leadDTO) {
        if (leadDTO.getId() == null || !id.equals(leadDTO.getId())) {
            throw new BadRequestException("Invalid lead id");
        }

        LeadDTO result = leadService.update(leadDTO);
        return ResponseEntity.ok(GenericResponse.success("Lead updated successfully.", result));
    }

    @GetMapping("")
    public ResponseEntity<?> getAll(LeadCriteria criteria, @ParameterObject Pageable pageable) {
        Page<LeadDTO> page = leadService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @GetMapping("/count")
    public ResponseEntity<?> count(LeadCriteria criteria) {
        Long count = leadService.countByCriteria(criteria);
        HashMap<String, Long> response = new HashMap<>();
        response.put("count", count);
        return ResponseEntity.ok(GenericResponse.success(null, response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        LeadDTO dto = leadService.findOne(id);
        return ResponseEntity.ok(GenericResponse.success(null, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        leadService.delete(id);
        return ResponseEntity.ok(GenericResponse.success("Lead deleted successfully.", null));
    }
}
