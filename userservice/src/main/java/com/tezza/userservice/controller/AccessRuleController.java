package com.tezza.userservice.controller;

import com.tezza.userservice.criteria.AccessRuleCriteria;
import com.tezza.userservice.dto.AccessRuleDTO;
import com.tezza.userservice.service.AccessRuleService;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.shared.generic.GenericResponse;
import com.tezza.userservice.shared.pagination.PaginatorUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springdoc.core.annotations.ParameterObject;

import java.util.HashMap;

@RestController
@RequestMapping("/api/access-rules")
public class AccessRuleController {
    private static final Logger log = LoggerFactory.getLogger(AccessRuleController.class);

    private final AccessRuleService accessRuleService;

    public AccessRuleController(AccessRuleService accessRuleService) {
        this.accessRuleService = accessRuleService;
    }

    @PostMapping("")
    public ResponseEntity<?> createAccessRule(@RequestBody AccessRuleDTO accessRuleDTO) {
        log.debug("REST request to save AccessRule : {}", accessRuleDTO);

        if (accessRuleDTO.getId() != null) {
            throw new BadRequestException("new access rule cannot already have an ID");
        }
        AccessRuleDTO result = accessRuleService.save(accessRuleDTO);

        return ResponseEntity.ok(GenericResponse.success("AccessRule saved successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAccessRule(
            @PathVariable Long id,
            @RequestBody AccessRuleDTO accessRuleDTO
    ) {
        log.debug("REST request to update AccessRule : {}", id);
        if (accessRuleDTO.getId() == null || !id.equals(accessRuleDTO.getId())) {
            throw new BadRequestException("Invalid access rule id");
        }

        AccessRuleDTO result = accessRuleService.update(accessRuleDTO);
        return ResponseEntity.ok(GenericResponse.success("AccessRule updated successfully.", result));
    }

    @GetMapping("")
    public ResponseEntity<?> getAllAccessRules(
            AccessRuleCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get AccessRules by criteria: {}", criteria);
        Page<AccessRuleDTO> page = accessRuleService.findByCriteria(criteria, pageable);

        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @GetMapping("/count")
    public ResponseEntity<?> countAccessRules(AccessRuleCriteria criteria) {
        log.debug("REST request to count AccessRules by criteria: {}", criteria);

        Long count = accessRuleService.countByCriteria(criteria);
        HashMap<String, Long> response = new HashMap<>();
        response.put("count", count);

        return ResponseEntity.ok(GenericResponse.success(null, response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getAccessRule(@PathVariable Long id) {
        log.debug("REST request to get AccessRule : {}", id);
        AccessRuleDTO dto = accessRuleService.findOne(id);

        return ResponseEntity.ok(GenericResponse.success(null, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAccessRule(@PathVariable Long id) {
        log.debug("REST request to delete AccessRule : {}", id);
        accessRuleService.delete(id);

        return ResponseEntity.ok(GenericResponse.success("AccessRule deleted successfully.", null));
    }
}

