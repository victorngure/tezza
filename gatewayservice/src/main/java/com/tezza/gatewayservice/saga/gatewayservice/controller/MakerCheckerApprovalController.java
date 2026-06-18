package com.tezza.gatewayservice.saga.gatewayservice.controller;

import com.tezza.gatewayservice.saga.gatewayservice.criteria.MakerCheckerApprovalCriteria;
import com.tezza.gatewayservice.saga.gatewayservice.dto.MakerCheckerApprovalDTO;
import com.tezza.gatewayservice.saga.gatewayservice.service.MakerCheckerApprovalService;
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
@RequestMapping("/api/maker-checker-approvals")
@Tag(name = "Maker Checker Approval Controller", description = "Maker checker approval operations")
public class MakerCheckerApprovalController {
    private static final Logger log = LoggerFactory.getLogger(MakerCheckerApprovalController.class);

    private final MakerCheckerApprovalService makerCheckerApprovalService;

    public MakerCheckerApprovalController(MakerCheckerApprovalService makerCheckerApprovalService) {
        this.makerCheckerApprovalService = makerCheckerApprovalService;
    }

    @Operation(summary = "Update an existing maker checker approval", operationId = "updateMakerCheckerApproval")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The maker checker approval update request",
            required = true,
            content = @Content(schema = @Schema(implementation = MakerCheckerApprovalDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "The maker checker approval has been successfully updated")
    @ApiResponse(responseCode = "400", description = "Bad Request if the provided maker checker approval data is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @ApiResponse(responseCode = "404", description = "Not Found if the maker checker approval with the given ID does not exist")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.MAKER_CHECKER_APPROVAL, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody MakerCheckerApprovalDTO makerCheckerApprovalDTO) {
        log.debug("REST request to update MakerCheckerApproval : {}", id);
        GenericResponse response = makerCheckerApprovalService.update(id, makerCheckerApprovalDTO);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get maker checker approvals by criteria", operationId = "getAllMakerCheckerApprovals")
    @ApiResponse(responseCode = "200", description = "List of maker checker approvals matching the given criteria")
    @ApiResponse(responseCode = "400", description = "Bad Request if the criteria are invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.MAKER_CHECKER_APPROVAL, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getAll(MakerCheckerApprovalCriteria criteria, @ParameterObject Pageable pageable) {
        log.debug("REST request to get MakerCheckerApprovals by criteria: {}", criteria);
        GenericResponse response = makerCheckerApprovalService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count maker checker approvals by criteria", operationId = "countMakerCheckerApprovals")
    @ApiResponse(responseCode = "200", description = "The number of maker checker approvals matching the given criteria")
    @ApiResponse(responseCode = "400", description = "Bad Request if the criteria are invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.MAKER_CHECKER_APPROVAL, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> count(MakerCheckerApprovalCriteria criteria) {
        log.debug("REST request to count MakerCheckerApprovals by criteria: {}", criteria);
        GenericResponse response = makerCheckerApprovalService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a maker checker approval by ID", operationId = "getMakerCheckerApprovalById")
    @ApiResponse(responseCode = "200", description = "The maker checker approval with the specified ID")
    @ApiResponse(responseCode = "400", description = "Bad Request if the ID is invalid")
    @ApiResponse(responseCode = "401", description = "Unauthorized if the user is not authenticated")
    @ApiResponse(responseCode = "404", description = "Not Found if the maker checker approval with the given ID does not exist")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.MAKER_CHECKER_APPROVAL, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        log.debug("REST request to get MakerCheckerApproval : {}", id);
        GenericResponse response = makerCheckerApprovalService.findOne(id);
        return ResponseEntity.ok(response);
    }
}
