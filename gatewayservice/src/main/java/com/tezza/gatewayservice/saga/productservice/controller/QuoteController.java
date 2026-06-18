package com.tezza.gatewayservice.saga.productservice.controller;

import com.tezza.gatewayservice.saga.productservice.dto.ChargeDTO;
import com.tezza.gatewayservice.saga.productservice.dto.QuoteDTO;
import com.tezza.gatewayservice.saga.productservice.service.QuoteService;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.RetrieveToken;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationActions;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationScopes;
import com.tezza.gatewayservice.security.moduleSecurity.ModulePermission;

@RestController
@RequestMapping("/api/quotes")
public class QuoteController {
    private static final Logger log = LoggerFactory.getLogger(QuoteController.class);

    private final QuoteService quoteService;

    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    @Operation(summary = "Create a new quote")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "The quote creation request",
            required = true,
            content = @Content(schema = @Schema(implementation = ChargeDTO.class))
    )
    @ApiResponse(responseCode = "200", description = "Quote created")
    @PostMapping("")
    @ModulePermission(module = ApplicationModules.QUOTE, action = ApplicationActions.CREATE, scopes = {ApplicationScopes.OWN_SCOPE, ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> create(@RequestBody QuoteDTO dto, HttpServletRequest request) {
        String token = RetrieveToken.getToken(request);

        GenericResponse response = quoteService.save(dto, token);
        return ResponseEntity.ok(response);
    }
}
