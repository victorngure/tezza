package com.mwananchigo.dispatcher.controller;

import com.mwananchigo.dispatcher.service.RegisterUrlService;
import com.mwananchigo.dispatcher.shared.generic.GenericResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/register-url")
public class RegisterUrlController {
    private final Logger log = LoggerFactory.getLogger(RegisterUrlController.class);

    private final RegisterUrlService registerUrlService;

    public RegisterUrlController(RegisterUrlService registerUrlService) {
        this.registerUrlService = registerUrlService;
    }

    @GetMapping
    public ResponseEntity<?> save() {
        log.info("Saving RegisterUrlDTO");

        String response = registerUrlService.registerUrls();

        return ResponseEntity.ok(GenericResponse.success("Transaction processed successfully.", response));
    }
}
