package com.tezza.gatewayservice.saga.userservice.controller;

import com.tezza.gatewayservice.saga.userservice.criteria.CustomerCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.CustomerDTO;
import com.tezza.gatewayservice.saga.userservice.service.CustomerService;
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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers")
@Tag(name = "Customer Controller", description = "Customer operations")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @Operation(summary = "Create a new customer", operationId = "createCustomer")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The customer creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = CustomerDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Customer created")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.CUSTOMER, action = ApplicationActions.CREATE,
            scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> create(@RequestBody CustomerDTO customerDTO) {
        GenericResponse response = customerService.save(customerDTO);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing customer", operationId = "updateCustomer")
    @ApiResponse(responseCode = "200", description = "Customer updated")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.CUSTOMER, action = ApplicationActions.UPDATE,
            scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody CustomerDTO customerDTO) {
        GenericResponse response = customerService.update(id, customerDTO);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get customers by criteria", operationId = "getCustomers")
    @ApiResponse(responseCode = "200", description = "List of customers")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.CUSTOMER, action = ApplicationActions.READ,
            scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAll(CustomerCriteria criteria, @ParameterObject Pageable pageable) {
        GenericResponse response = customerService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count customers by criteria", operationId = "countCustomers")
    @ApiResponse(responseCode = "200", description = "Count of customers")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.CUSTOMER, action = ApplicationActions.READ,
            scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> count(CustomerCriteria criteria) {
        GenericResponse response = customerService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get customer by ID", operationId = "getCustomerById")
    @ApiResponse(responseCode = "200", description = "Customer found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.CUSTOMER, action = ApplicationActions.READ,
            scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = customerService.findOne(id);
        return ResponseEntity.ok(response);
    }
}
