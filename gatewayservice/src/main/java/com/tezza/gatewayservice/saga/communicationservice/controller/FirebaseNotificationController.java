package com.tezza.gatewayservice.saga.communicationservice.controller;

import com.tezza.gatewayservice.saga.communicationservice.dto.FcmNotificationRequestDTO;
import com.tezza.gatewayservice.saga.communicationservice.service.FirebaseNotificationService;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/fcm-notifications")
@Tag(name = "Firebase Notification Controller", description = "Firebase notification operations")
public class FirebaseNotificationController {

    private final FirebaseNotificationService firebaseNotificationService;

    public FirebaseNotificationController(FirebaseNotificationService firebaseNotificationService) {
        this.firebaseNotificationService = firebaseNotificationService;
    }

    @Operation(summary = "Send a push notification to a device")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The Firebase notification request",
            required = true,
            content = @Content(schema = @Schema(implementation = FcmNotificationRequestDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Notification sent")
    @PostMapping("")
    public ResponseEntity<?> sendNotification(@RequestBody FcmNotificationRequestDTO request) {
        GenericResponse response = firebaseNotificationService.sendNotification(request);
        return ResponseEntity.ok(response);
    }
}
