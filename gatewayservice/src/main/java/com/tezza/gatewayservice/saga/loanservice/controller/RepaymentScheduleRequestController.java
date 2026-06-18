package com.tezza.gatewayservice.saga.loanservice.controller;

import com.tezza.gatewayservice.saga.loanservice.criteria.RepaymentScheduleRequestCriteria;
import com.tezza.gatewayservice.saga.loanservice.dto.RepaymentScheduleRequestDTO;
import com.tezza.gatewayservice.saga.loanservice.service.RepaymentScheduleRequestService;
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
@RequestMapping("/api/repayment-schedule-requests")
@Tag(name = "Loan Repayment Schedule Requests Controller", description = "Loan Repayment Schedule Requests operations")
public class RepaymentScheduleRequestController {
    private final RepaymentScheduleRequestService service;

    public RepaymentScheduleRequestController(RepaymentScheduleRequestService service) {
        this.service = service;
    }

    @Operation(summary = "Create a new repayment schedule request")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The repayment schedule request creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = RepaymentScheduleRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Repayment schedule request created")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.REPAYMENT_SCHEDULE_REQUEST, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> create(@RequestBody RepaymentScheduleRequestDTO dto) {
        GenericResponse response = service.save(dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing repayment schedule request")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The repayment schedule request update request",
            required = true,
            content = @Content(schema = @Schema(implementation = RepaymentScheduleRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Repayment schedule request updated")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.REPAYMENT_SCHEDULE_REQUEST, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody RepaymentScheduleRequestDTO dto) {
        GenericResponse response = service.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get repayment schedule requests by criteria")
    @ApiResponse(responseCode = "200", description = "List of repayment schedule requests")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.REPAYMENT_SCHEDULE_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAll(
            RepaymentScheduleRequestCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        GenericResponse response = service.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count repayment schedule requests by criteria")
    @ApiResponse(responseCode = "200", description = "Number of repayment schedule requests")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.REPAYMENT_SCHEDULE_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> count(RepaymentScheduleRequestCriteria criteria) {
        GenericResponse response = service.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a repayment schedule request by ID")
    @ApiResponse(responseCode = "200", description = "Repayment schedule request found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.REPAYMENT_SCHEDULE_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = service.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a repayment schedule request by ID")
    @ApiResponse(responseCode = "200", description = "Repayment schedule request deleted")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.REPAYMENT_SCHEDULE_REQUEST, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = service.delete(id);
        return ResponseEntity.ok(response);
    }
}
