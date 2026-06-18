package com.tezza.gatewayservice.saga.gatewayservice.controller;

import com.tezza.gatewayservice.saga.gatewayservice.criteria.MakerCheckerRequestCriteria;
import com.tezza.gatewayservice.saga.gatewayservice.dto.MakerCheckerDecisionDTO;
import com.tezza.gatewayservice.saga.gatewayservice.dto.MakerCheckerRequestDTO;
import com.tezza.gatewayservice.saga.gatewayservice.service.MakerCheckerRequestService;
import com.tezza.gatewayservice.saga.gatewayservice.service.MakerCheckerWorkflowService;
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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/maker-checker-requests")
@Tag(name = "Maker Checker Request Controller", description = "Maker checker request operations")
public class MakerCheckerRequestController {
    private static final Logger log = LoggerFactory.getLogger(MakerCheckerRequestController.class);

    private final MakerCheckerRequestService makerCheckerRequestService;
    private final MakerCheckerWorkflowService makerCheckerWorkflowService;

    public MakerCheckerRequestController(MakerCheckerRequestService makerCheckerRequestService,
                                         MakerCheckerWorkflowService makerCheckerWorkflowService) {
        this.makerCheckerRequestService = makerCheckerRequestService;
        this.makerCheckerWorkflowService = makerCheckerWorkflowService;
    }

    @Operation(summary = "Create a new maker checker request", operationId = "createMakerCheckerRequest")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The maker checker request creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = MakerCheckerRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "The maker checker request has been successfully created")
    @ApiResponse(responseCode = "400", description = "Bad Request if the provided maker checker request data is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.MAKER_CHECKER_REQUEST, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> create(@RequestBody MakerCheckerRequestDTO makerCheckerRequestDTO) {
        log.debug("REST request to save MakerCheckerRequest : {}", makerCheckerRequestDTO);
        GenericResponse response = makerCheckerRequestService.save(makerCheckerRequestDTO);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing maker checker request", operationId = "updateMakerCheckerRequest")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The maker checker request update request",
            required = true,
            content = @Content(schema = @Schema(implementation = MakerCheckerRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "The maker checker request has been successfully updated")
    @ApiResponse(responseCode = "400", description = "Bad Request if the provided maker checker request data is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @ApiResponse(responseCode = "404", description = "Not Found if the maker checker request with the given ID does not exist")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.MAKER_CHECKER_REQUEST, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody MakerCheckerRequestDTO makerCheckerRequestDTO) {
        log.debug("REST request to update MakerCheckerRequest : {}", id);
        GenericResponse response = makerCheckerRequestService.update(id, makerCheckerRequestDTO);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get maker checker requests by criteria", operationId = "getAllMakerCheckerRequests")
    @ApiResponse(responseCode = "200", description = "List of maker checker requests matching the given criteria")
    @ApiResponse(responseCode = "400", description = "Bad Request if the criteria are invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.MAKER_CHECKER_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getAll(MakerCheckerRequestCriteria criteria, @ParameterObject Pageable pageable) {
        log.debug("REST request to get MakerCheckerRequests by criteria: {}", criteria);
        GenericResponse response = makerCheckerRequestService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count maker checker requests by criteria", operationId = "countMakerCheckerRequests")
    @ApiResponse(responseCode = "200", description = "The number of maker checker requests matching the given criteria")
    @ApiResponse(responseCode = "400", description = "Bad Request if the criteria are invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.MAKER_CHECKER_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> count(MakerCheckerRequestCriteria criteria) {
        log.debug("REST request to count MakerCheckerRequests by criteria: {}", criteria);
        GenericResponse response = makerCheckerRequestService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a maker checker request by ID", operationId = "getMakerCheckerRequestById")
    @ApiResponse(responseCode = "200", description = "The maker checker request with the specified ID")
    @ApiResponse(responseCode = "400", description = "Bad Request if the ID is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @ApiResponse(responseCode = "404", description = "Not Found if the maker checker request with the given ID does not exist")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.MAKER_CHECKER_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        log.debug("REST request to get MakerCheckerRequest : {}", id);
        GenericResponse response = makerCheckerRequestService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Approve a maker checker request", operationId = "approveMakerCheckerRequest")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Approval remarks for the maker checker request",
            required = false,
            content = @Content(schema = @Schema(implementation = MakerCheckerDecisionDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "The maker checker request has been successfully approved")
    @ApiResponse(responseCode = "400", description = "Bad Request if the request cannot be approved")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @ApiResponse(responseCode = "403", description = "Forbidden if the user is not allowed to approve the request")
    @PostMapping("/{id}/approve")
    @ModulePermission(module = ApplicationModules.MAKER_CHECKER_REQUEST, action = ApplicationActions.APPROVE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> approve(@PathVariable Long id, @RequestBody(required = false) MakerCheckerDecisionDTO decision) {
        log.debug("REST request to approve MakerCheckerRequest : {}", id);
        GenericResponse response = makerCheckerWorkflowService.approveRequest(id, decision != null ? decision.getRemarks() : null);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Reject a maker checker request", operationId = "rejectMakerCheckerRequest")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Rejection remarks for the maker checker request",
            required = false,
            content = @Content(schema = @Schema(implementation = MakerCheckerDecisionDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "The maker checker request has been successfully rejected")
    @ApiResponse(responseCode = "400", description = "Bad Request if the request cannot be rejected")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @ApiResponse(responseCode = "403", description = "Forbidden if the user is not allowed to reject the request")
    @PostMapping("/{id}/reject")
    @ModulePermission(module = ApplicationModules.MAKER_CHECKER_REQUEST, action = ApplicationActions.APPROVE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> reject(@PathVariable Long id, @RequestBody(required = false) MakerCheckerDecisionDTO decision) {
        log.debug("REST request to reject MakerCheckerRequest : {}", id);
        GenericResponse response = makerCheckerWorkflowService.rejectRequest(id, decision != null ? decision.getRemarks() : null);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get approvals for a maker checker request", operationId = "getMakerCheckerRequestApprovals")
    @ApiResponse(responseCode = "200", description = "List of approvals for the specified maker checker request")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @ApiResponse(responseCode = "404", description = "Not Found if the maker checker request with the given ID does not exist")
    @GetMapping("/{id}/approvals")
    @ModulePermission(module = ApplicationModules.MAKER_CHECKER_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getApprovals(@PathVariable Long id) {
        log.debug("REST request to get approvals for MakerCheckerRequest : {}", id);
        GenericResponse response = makerCheckerWorkflowService.getApprovals(id);
        return ResponseEntity.ok(response);
    }
}
