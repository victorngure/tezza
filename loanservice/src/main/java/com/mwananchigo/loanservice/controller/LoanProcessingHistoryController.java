package com.mwananchigo.loanservice.controller;

import com.mwananchigo.loanservice.dto.LoanProcessingHistoryDTO;
import com.mwananchigo.loanservice.service.LoanProcessingHistoryService;
import com.mwananchigo.loanservice.shared.generic.GenericResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/loan-processing-history")
public class LoanProcessingHistoryController {
    private static final Logger log = LoggerFactory.getLogger(LoanProcessingHistoryController.class);

    public final LoanProcessingHistoryService loanProcessingHistoryService;

    public LoanProcessingHistoryController(LoanProcessingHistoryService loanProcessingHistoryService) {
        this.loanProcessingHistoryService = loanProcessingHistoryService;
    }

    @GetMapping
    public ResponseEntity<?> get(@RequestParam String loanReference) {
        log.info("Rest request to get loan processing history");

        LoanProcessingHistoryDTO result = loanProcessingHistoryService.get(loanReference);
        return ResponseEntity.ok(GenericResponse.success("Loan processing history retrieved successfully.", result));
    }
}
