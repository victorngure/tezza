package com.mwananchigo.communicationservice.controller;

import com.mwananchigo.communicationservice.dto.FcmNotificationRequestDTO;
import com.mwananchigo.communicationservice.dto.MessageDTO;
import com.mwananchigo.communicationservice.service.FirebaseNotificationService;
import com.mwananchigo.communicationservice.shared.generic.GenericResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/fcm-notifications")
public class FirebaseNotificationController {
    private final Logger log = LoggerFactory.getLogger(FirebaseNotificationController.class);
    private final FirebaseNotificationService firebaseNotificationService;

    public FirebaseNotificationController(FirebaseNotificationService firebaseNotificationService) {
        this.firebaseNotificationService = firebaseNotificationService;
    }

    @PostMapping
    public ResponseEntity<?> sendNotification(@RequestBody FcmNotificationRequestDTO request) {
        log.info("REST request to send FCM notification to token: {}", request.getFcmToken());
        MessageDTO result = firebaseNotificationService.sendNotification(request);
        return ResponseEntity.ok(GenericResponse.success("FCM notification sent successfully.", result));
    }
}
