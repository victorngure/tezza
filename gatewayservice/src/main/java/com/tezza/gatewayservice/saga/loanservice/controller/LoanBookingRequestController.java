package com.tezza.gatewayservice.saga.loanservice.controller;

import com.tezza.gatewayservice.saga.loanservice.criteria.LoanBookingRequestCriteria;
import com.tezza.gatewayservice.saga.loanservice.dto.LoanBookingRequestDTO;
import com.tezza.gatewayservice.saga.loanservice.service.LoanBookingRequestService;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.ModulePermission;

@RestController
@RequestMapping("/api/loan-booking-requests")
@Tag(name = "Loan Booking Requests Controller", description = "Loan Booking Requests operations")
public class LoanBookingRequestController {
    private static final Logger log = LoggerFactory.getLogger(LoanBookingRequestController.class);

    private final LoanBookingRequestService loanBookingRequestService;

    public LoanBookingRequestController(LoanBookingRequestService loanBookingRequestService) {
        this.loanBookingRequestService = loanBookingRequestService;
    }

    @Operation(summary = "Create a new loan booking request")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The loan booking request creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = LoanBookingRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Loan booking request created")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.LOAN_BOOKING_REQUEST, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> create(@RequestBody LoanBookingRequestDTO dto) {
        GenericResponse response = loanBookingRequestService.save(dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing loan booking request")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The loan booking request update request",
            required = true,
            content = @Content(schema = @Schema(implementation = LoanBookingRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Loan booking request updated")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_BOOKING_REQUEST, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody LoanBookingRequestDTO dto) {
        GenericResponse response = loanBookingRequestService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get loan booking requests by criteria")
    @ApiResponse(responseCode = "200", description = "List of loan booking requests")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.LOAN_BOOKING_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAll(
            LoanBookingRequestCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        GenericResponse response = loanBookingRequestService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count loan booking requests by criteria")
    @ApiResponse(responseCode = "200", description = "Number of loan booking requests")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.LOAN_BOOKING_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> count(LoanBookingRequestCriteria criteria) {
        GenericResponse response = loanBookingRequestService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a loan booking request by ID")
    @ApiResponse(responseCode = "200", description = "Loan booking request found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_BOOKING_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = loanBookingRequestService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a loan booking request by ID")
    @ApiResponse(responseCode = "200", description = "Loan booking request deleted")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.LOAN_BOOKING_REQUEST, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = loanBookingRequestService.delete(id);
        return ResponseEntity.ok(response);
    }
}
