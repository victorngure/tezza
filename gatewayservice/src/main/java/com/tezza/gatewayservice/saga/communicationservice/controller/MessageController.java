package com.tezza.gatewayservice.saga.communicationservice.controller;

import com.tezza.gatewayservice.saga.communicationservice.criteria.MessageCriteria;
import com.tezza.gatewayservice.saga.communicationservice.dto.MessageDTO;
import com.tezza.gatewayservice.saga.communicationservice.service.MessageService;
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
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/api/messages", "/api/sms-requests"})
@Tag(name = "Message Controller", description = "Message operations")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @Operation(summary = "Create a new message")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The message creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = MessageDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Message created")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.MESSAGE, action = ApplicationActions.CREATE,
            scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> create(@RequestBody MessageDTO dto) {
        GenericResponse response = messageService.save(dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing message")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The message update request",
            required = true,
            content = @Content(schema = @Schema(implementation = MessageDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Message updated")
    @PutMapping("/{id}")
    @ModulePermission(module = ApplicationModules.MESSAGE, action = ApplicationActions.UPDATE,
            scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody MessageDTO dto) {
        GenericResponse response = messageService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get messages by criteria")
    @ApiResponse(responseCode = "200", description = "List of messages")
    @GetMapping("")
    @ModulePermission(module = ApplicationModules.MESSAGE, action = ApplicationActions.READ,
            scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getAll(
            MessageCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        GenericResponse response = messageService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Count messages by criteria")
    @ApiResponse(responseCode = "200", description = "Number of messages")
    @GetMapping("/count")
    @ModulePermission(module = ApplicationModules.MESSAGE, action = ApplicationActions.READ,
            scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> count(MessageCriteria criteria) {
        GenericResponse response = messageService.countByCriteria(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a message by ID")
    @ApiResponse(responseCode = "200", description = "Message found")
    @GetMapping("/{id}")
    @ModulePermission(module = ApplicationModules.MESSAGE, action = ApplicationActions.READ,
            scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> getById(@PathVariable Long id) {
        GenericResponse response = messageService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a message by ID")
    @ApiResponse(responseCode = "200", description = "Message deleted")
    @DeleteMapping("/{id}")
    @ModulePermission(module = ApplicationModules.MESSAGE, action = ApplicationActions.DELETE,
            scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> delete(@PathVariable Long id) {
        GenericResponse response = messageService.delete(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Mark a message as read")
    @ApiResponse(responseCode = "200", description = "Message marked as read")
    @PutMapping("/{id}/read")
    @ModulePermission(module = ApplicationModules.MESSAGE, action = ApplicationActions.UPDATE,
            scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> markAsRead(@PathVariable Long id) {
        GenericResponse response = messageService.markAsRead(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Mark all messages as read by phone number")
    @ApiResponse(responseCode = "200", description = "Messages marked as read")
    @PutMapping("/read-all")
    @ModulePermission(module = ApplicationModules.MESSAGE, action = ApplicationActions.UPDATE,
            scopes = {ApplicationScopes.ALL_SCOPE, ApplicationScopes.OWN_SCOPE})
    public ResponseEntity<?> markAllAsRead(@RequestParam String phoneNumber) {
        GenericResponse response = messageService.markAllAsRead(phoneNumber);
        return ResponseEntity.ok(response);
    }
}
