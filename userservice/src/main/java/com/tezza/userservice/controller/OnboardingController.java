package com.tezza.userservice.controller;

import com.tezza.userservice.criteria.OnboardingCriteria;
import com.tezza.userservice.dto.OnboardingDTO;
import com.tezza.userservice.service.OnboardingService;
import com.tezza.userservice.shared.generic.GenericResponse;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
@RequestMapping("/api/onboarding")
public class OnboardingController {
    private static final Logger log = LoggerFactory.getLogger(OnboardingController.class);

    private final OnboardingService onboardingService;

    public OnboardingController(OnboardingService onboardingService) {
        this.onboardingService = onboardingService;
    }

    @PostMapping("")
    public ResponseEntity<?> save(@Valid @RequestBody OnboardingDTO onboardingDTO) {
        log.debug("REST onboarding request for User : {}", onboardingDTO.getNationalId());

        ResponseEntity<?> response = onboardingService.save(onboardingDTO);

        if (response.getStatusCode().is2xxSuccessful()) {
            return ResponseEntity.ok(GenericResponse.success("Details saved successfully.", response.getBody()));
        }

        else {
            HttpStatus status = (HttpStatus) response.getStatusCode();
            return ResponseEntity.status(response.getStatusCode()).body(GenericResponse.error(status, response.getBody().toString(), null));
        }
    }

    @PostMapping("/validate")
    public ResponseEntity<?> validate(@Valid @RequestBody OnboardingDTO onboardingDTO) {
        log.info("Rest validate onboarding request for User : {}", onboardingDTO.getNationalId());

        HashMap<String, String> response = onboardingService.validate(onboardingDTO);
        return ResponseEntity.ok(GenericResponse.success("Onboarding request validated successfully.", response));
    }

    @GetMapping("")
    public ResponseEntity<?> list(
            OnboardingCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get Onboaroarding Requests by criteria: {}", criteria);
        Page<OnboardingDTO> requests = onboardingService.findByCriteria(criteria, pageable);

        return ResponseEntity.ok(GenericResponse.success(null, requests.getContent()));
    }
}
