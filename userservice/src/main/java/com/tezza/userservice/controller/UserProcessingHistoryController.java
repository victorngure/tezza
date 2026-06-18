package com.tezza.userservice.controller;

import com.tezza.userservice.dto.UserProcessingHistoryDTO;
import com.tezza.userservice.service.UserProcessingHistoryService;
import com.tezza.userservice.shared.generic.GenericResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/user-processing-history")
public class UserProcessingHistoryController {
    private static final Logger log = LoggerFactory.getLogger(UserProcessingHistoryController.class);

    private final UserProcessingHistoryService userProcessingHistoryService;

    public UserProcessingHistoryController(UserProcessingHistoryService userProcessingHistoryService) {
        this.userProcessingHistoryService = userProcessingHistoryService;
    }

    @GetMapping
    public ResponseEntity<?> get(@RequestParam String nationalId, HttpServletRequest request) {
        log.info("REST request to get user processing history");

        List<UserProcessingHistoryDTO> result = userProcessingHistoryService.get(nationalId);
        return ResponseEntity.ok(GenericResponse.success("User processing history retrieved successfully.", result));
    }
}
