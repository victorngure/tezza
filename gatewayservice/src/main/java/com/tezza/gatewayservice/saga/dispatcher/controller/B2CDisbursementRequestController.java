package com.tezza.gatewayservice.saga.dispatcher.controller;

import com.tezza.gatewayservice.saga.dispatcher.criteria.B2CDisbursementRequestCriteria;
import com.tezza.gatewayservice.saga.dispatcher.service.B2CDisbursementRequestService;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.ModulePermission;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/b2c-disbursement-requests")
public class B2CDisbursementRequestController {
    private final Logger log = LoggerFactory.getLogger(B2CDisbursementRequestController.class);

    private final B2CDisbursementRequestService b2CDisbursementRequestService;

    public B2CDisbursementRequestController(B2CDisbursementRequestService b2CDisbursementRequestService) {
        this.b2CDisbursementRequestService = b2CDisbursementRequestService;
    }

    @Operation(summary = "Get B2C disbursement request by id")
    @ApiResponse(responseCode = "200", description = "B2C disbursement request found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.B2C_TRANSACTION, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getB2CDisbursementRequest(@PathVariable Long id) {
        log.info("REST request to get B2CDisbursementRequest : {}", id);
        GenericResponse response = b2CDisbursementRequestService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Find B2C disbursement requests by criteria")
    @ApiResponse(responseCode = "200", description = "List of B2C disbursement requests")
    @GetMapping
    @ModulePermission(module = ApplicationModules.B2C_TRANSACTION, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAllB2CDisbursementRequests(
            B2CDisbursementRequestCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        log.info("REST request to find B2CDisbursementRequests by criteria: {}", criteria);
        GenericResponse response = b2CDisbursementRequestService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }
}
