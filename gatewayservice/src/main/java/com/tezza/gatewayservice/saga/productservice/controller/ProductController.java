package com.tezza.gatewayservice.saga.productservice.controller;

import com.tezza.gatewayservice.saga.productservice.criteria.ProductCriteria;
import com.tezza.gatewayservice.saga.productservice.dto.ProductDTO;
import com.tezza.gatewayservice.saga.productservice.dto.ProductRequestDTO;
import com.tezza.gatewayservice.saga.productservice.service.ProductService;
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
@RequestMapping("/api/products")
public class ProductController {
    private static final Logger log = LoggerFactory.getLogger(ProductController.class);

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @Operation(summary = "Sync products from external source")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Sync products from external source",
            required = true,
            content = @Content(schema = @Schema(implementation = ProductRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Sync products from external source")
    @GetMapping("/sync")
    @ModulePermission(module = ApplicationModules.PRODUCT, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> initializeProductRequest() {
        log.info("REST request to sync products from external source");

        GenericResponse response = productService.sync();

        return ResponseEntity.ok(GenericResponse.success("Products initialized successfully.", response));
    }

    @Operation(summary = "Create a new product")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The product creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = ProductDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Product created")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.PRODUCT, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> create(@RequestBody ProductDTO dto) {
        GenericResponse response = productService.save(dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing product")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The product update request",
            required = true,
            content = @Content(schema = @Schema(implementation = ProductDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Product updated")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.PRODUCT, action = ApplicationActions.UPDATE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ProductDTO dto) {
        GenericResponse response = productService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get products by criteria")
    @ApiResponse(responseCode = "200", description = "List of products")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.PRODUCT, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getAll(
            ProductCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        GenericResponse response = productService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count products by criteria")
    @ApiResponse(responseCode = "200", description = "Number of products")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.PRODUCT, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> count(ProductCriteria criteria) {
        GenericResponse response = productService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a product by ID")
    @ApiResponse(responseCode = "200", description = "Product found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.PRODUCT, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = productService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a product by ID")
    @ApiResponse(responseCode = "200", description = "Product deleted")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.PRODUCT, action = ApplicationActions.DELETE, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = productService.delete(id);
        return ResponseEntity.ok(response);
    }
}