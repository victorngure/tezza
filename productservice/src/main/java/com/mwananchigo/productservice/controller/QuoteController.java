package com.mwananchigo.productservice.controller;

import com.mwananchigo.productservice.dto.QuoteDTO;
import com.mwananchigo.productservice.service.QuoteService;
import com.mwananchigo.productservice.shared.generic.GenericResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/quotes")
public class QuoteController {
    private final Logger log = LoggerFactory.getLogger(QuoteController.class);

    private final QuoteService quoteService;

    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    @PostMapping
    public ResponseEntity<?> createQuote(@RequestBody QuoteDTO quoteDTO) {
        log.info("Received quote request for productCode: {}, amount: {}", quoteDTO.getProductCode(), quoteDTO.getAmountRequested());
        QuoteDTO calculatedQuote = quoteService.calculateQuote(quoteDTO);

        return ResponseEntity.ok(GenericResponse.success("Quote created successfully.", calculatedQuote));
    }
}
