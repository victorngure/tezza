package com.mwananchigo.loanservice.controller;

import com.mwananchigo.loanservice.dto.LoanProfileDTO;
import com.mwananchigo.loanservice.service.LoanProfileService;
import com.mwananchigo.loanservice.shared.generic.GenericResponse;
import com.mwananchigo.loanservice.shared.util.RetrieveToken;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loan-profile")
public class LoanProfileController {
    private static final Logger log = LoggerFactory.getLogger(LoanProfileController.class);

    public final LoanProfileService loanProfileService;

    public LoanProfileController(LoanProfileService loanProfileService) {
        this.loanProfileService = loanProfileService;
    }

    @GetMapping
    public ResponseEntity<?> getLoanProfile(HttpServletRequest request) {
        log.info("REST request to get Loan Profile");

        LoanProfileDTO result = loanProfileService.getLoanProfile(RetrieveToken.getToken(request));
        return ResponseEntity.ok(GenericResponse.success("Loan profile retrieved successfully.", result));
    }
}
