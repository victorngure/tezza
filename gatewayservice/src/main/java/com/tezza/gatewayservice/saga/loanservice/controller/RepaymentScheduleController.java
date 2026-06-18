package com.tezza.gatewayservice.saga.loanservice.controller;

import com.tezza.gatewayservice.saga.loanservice.criteria.RepaymentScheduleCriteria;
import com.tezza.gatewayservice.saga.loanservice.dto.RepaymentScheduleDTO;
import com.tezza.gatewayservice.saga.loanservice.service.RepaymentScheduleService;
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
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.ModulePermission;

@RestController
@RequestMapping("/api/repayment-schedules")
@Tag(name = "Loan Repayment Schedules Controller", description = "Loan Repayment Schedules operations")
public class RepaymentScheduleController {
    private final RepaymentScheduleService service;

    public RepaymentScheduleController(RepaymentScheduleService service) {
        this.service = service;
    }

    @Operation(summary = "Create a new repayment schedule")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The repayment schedule creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = RepaymentScheduleDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Repayment schedule created")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.REPAYMENT_SCHEDULE, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> create(@RequestBody RepaymentScheduleDTO dto) {
        GenericResponse response = service.save(dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing repayment schedule")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The repayment schedule update request",
            required = true,
            content = @Content(schema = @Schema(implementation = RepaymentScheduleDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Repayment schedule updated")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.REPAYMENT_SCHEDULE, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody RepaymentScheduleDTO dto) {
        GenericResponse response = service.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get repayment schedules by criteria")
    @ApiResponse(responseCode = "200", description = "List of repayment schedules")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.REPAYMENT_SCHEDULE, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAll(
            RepaymentScheduleCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        GenericResponse response = service.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count repayment schedules by criteria")
    @ApiResponse(responseCode = "200", description = "Number of repayment schedules")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.REPAYMENT_SCHEDULE, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> count(RepaymentScheduleCriteria criteria) {
        GenericResponse response = service.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a repayment schedule by ID")
    @ApiResponse(responseCode = "200", description = "Repayment schedule found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.REPAYMENT_SCHEDULE, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = service.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a repayment schedule by ID")
    @ApiResponse(responseCode = "200", description = "Repayment schedule deleted")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.REPAYMENT_SCHEDULE, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = service.delete(id);
        return ResponseEntity.ok(response);
    }
}
