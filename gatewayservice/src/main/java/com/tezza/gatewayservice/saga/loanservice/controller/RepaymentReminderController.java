package com.tezza.gatewayservice.saga.loanservice.controller;

import com.tezza.gatewayservice.saga.loanservice.criteria.RepaymentReminderCriteria;
import com.tezza.gatewayservice.saga.loanservice.dto.RepaymentReminderDTO;
import com.tezza.gatewayservice.saga.loanservice.service.RepaymentReminderService;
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
@RequestMapping("/api/repayment-reminders")
@Tag(name = "Repayment Reminder Controller", description = "Repayment Reminder operations")
public class RepaymentReminderController {

    private final RepaymentReminderService repaymentReminderService;

    public RepaymentReminderController(RepaymentReminderService repaymentReminderService) {
        this.repaymentReminderService = repaymentReminderService;
    }

    @Operation(summary = "Create a new repayment reminder configuration")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The repayment reminder creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = RepaymentReminderDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Repayment reminder created")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.REPAYMENT_REMINDER, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> create(@RequestBody RepaymentReminderDTO dto) {
        GenericResponse response = repaymentReminderService.save(dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing repayment reminder configuration")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The repayment reminder update request",
            required = true,
            content = @Content(schema = @Schema(implementation = RepaymentReminderDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Repayment reminder updated")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.REPAYMENT_REMINDER, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody RepaymentReminderDTO dto) {
        GenericResponse response = repaymentReminderService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get repayment reminders by criteria")
    @ApiResponse(responseCode = "200", description = "List of repayment reminders")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.REPAYMENT_REMINDER, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAll(
            RepaymentReminderCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        GenericResponse response = repaymentReminderService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count repayment reminders by criteria")
    @ApiResponse(responseCode = "200", description = "Number of repayment reminders")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.REPAYMENT_REMINDER, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> count(RepaymentReminderCriteria criteria) {
        GenericResponse response = repaymentReminderService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a repayment reminder by ID")
    @ApiResponse(responseCode = "200", description = "Repayment reminder found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.REPAYMENT_REMINDER, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = repaymentReminderService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a repayment reminder by ID")
    @ApiResponse(responseCode = "200", description = "Repayment reminder deleted")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.REPAYMENT_REMINDER, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = repaymentReminderService.delete(id);
        return ResponseEntity.ok(response);
    }
}
