package com.tezza.gatewayservice.saga.userservice.controller;

import com.tezza.gatewayservice.saga.userservice.criteria.LeadCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.LeadDTO;
import com.tezza.gatewayservice.saga.userservice.service.LeadService;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.ModulePermission;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/leads")
@Tag(name = "Lead Controller", description = "Lead operations")
public class LeadController {
    private final LeadService leadService;

    public LeadController(LeadService leadService) {
        this.leadService = leadService;
    }

    @Operation(summary = "Create a new lead", operationId = "createLead")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The lead creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = LeadDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Lead created")
    @PostMapping("")
    public ResponseEntity<?> create(@RequestBody LeadDTO leadDTO) {
        GenericResponse response = leadService.save(leadDTO);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing lead", operationId = "updateLead")
    @ApiResponse(responseCode = "200", description = "Lead updated")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LEAD, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody LeadDTO leadDTO) {
        GenericResponse response = leadService.update(id, leadDTO);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get leads by criteria", operationId = "getLeads")
    @ApiResponse(responseCode = "200", description = "List of leads")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.LEAD, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAll(LeadCriteria criteria, @ParameterObject Pageable pageable) {
        GenericResponse response = leadService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count leads by criteria", operationId = "countLeads")
    @ApiResponse(responseCode = "200", description = "Count of leads")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.LEAD, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> count(LeadCriteria criteria) {
        GenericResponse response = leadService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get lead by ID", operationId = "getLeadById")
    @ApiResponse(responseCode = "200", description = "Lead found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LEAD, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = leadService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete lead by ID", operationId = "deleteLead")
    @ApiResponse(responseCode = "200", description = "Lead deleted")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LEAD, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = leadService.delete(id);
        return ResponseEntity.ok(response);
    }
}
