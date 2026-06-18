package com.tezza.gatewayservice.saga.productservice.controller;

import com.tezza.gatewayservice.saga.productservice.criteria.ProductRequestCriteria;
import com.tezza.gatewayservice.saga.productservice.dto.ProductRequestDTO;
import com.tezza.gatewayservice.saga.productservice.service.ProductRequestService;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.ModulePermission;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/product-requests")
public class ProductRequestController {
    private static final Logger log = LoggerFactory.getLogger(ProductRequestController.class);

    private final ProductRequestService productRequestService;

    public ProductRequestController(ProductRequestService productRequestService) {
        this.productRequestService = productRequestService;
    }

    @Operation(summary = "Create a new product request")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The product request creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = ProductRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Product request created")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.PRODUCT_REQUEST, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> create(@RequestBody ProductRequestDTO dto) {
        GenericResponse response = productRequestService.save(dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing product request")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The product request update request",
            required = true,
            content = @Content(schema = @Schema(implementation = ProductRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Product request updated")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.PRODUCT_REQUEST, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ProductRequestDTO dto) {
        GenericResponse response = productRequestService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get product requests by criteria")
    @ApiResponse(responseCode = "200", description = "List of product requests")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.PRODUCT_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getAll(
            ProductRequestCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        GenericResponse response = productRequestService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count product requests by criteria")
    @ApiResponse(responseCode = "200", description = "Number of product requests")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.PRODUCT_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> count(ProductRequestCriteria criteria) {
        GenericResponse response = productRequestService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a product request by ID")
    @ApiResponse(responseCode = "200", description = "Product request found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.PRODUCT_REQUEST, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = productRequestService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a product request by ID")
    @ApiResponse(responseCode = "200", description = "Product request deleted")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.PRODUCT_REQUEST, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = productRequestService.delete(id);
        return ResponseEntity.ok(response);
    }
}