package com.tezza.gatewayservice.saga.reportservice.controller;

import com.tezza.gatewayservice.saga.reportservice.criteria.CollectionReportCriteria;
import com.tezza.gatewayservice.saga.reportservice.criteria.CustomerReportCriteria;
import com.tezza.gatewayservice.saga.reportservice.criteria.DisbursementReportCriteria;
import com.tezza.gatewayservice.saga.reportservice.criteria.LoanRegisterCriteria;
import com.tezza.gatewayservice.saga.reportservice.criteria.QualifiedTopupReportCriteria;
import com.tezza.gatewayservice.saga.reportservice.dto.CustomerReportDTO;
import com.tezza.gatewayservice.saga.reportservice.dto.LoanRegisterDTO;
import com.tezza.gatewayservice.saga.reportservice.service.ReportService;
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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
@Tag(name = "Report Controller", description = "Reporting operations")
public class ReportController {
    private static final Logger log = LoggerFactory.getLogger(ReportController.class);

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @Operation(summary = "Customer report")
    @ApiResponse(
            responseCode = "200",
            description = "Customer report generated successfully",
            content = @Content(schema = @Schema(implementation = CustomerReportDTO.class))
    )
    @GetMapping("/customers")
    @ModulePermission(module = ApplicationModules.REPORT, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getCustomerReport(CustomerReportCriteria criteria) {
        log.info("REST request to get customer report by criteria: {}", criteria);
        GenericResponse response = reportService.getCustomerReport(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Loan register report")
    @ApiResponse(
            responseCode = "200",
            description = "Loan register report generated successfully",
            content = @Content(schema = @Schema(implementation = LoanRegisterDTO.class))
    )
    @GetMapping("/loan-register")
    @ModulePermission(module = ApplicationModules.REPORT, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getLoanRegisterReport(LoanRegisterCriteria criteria) {
        log.info("REST request to get loan register report by criteria: {}", criteria);
        GenericResponse response = reportService.getLoanRegisterReport(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Disbursement report")
    @ApiResponse(
            responseCode = "200",
            description = "Disbursement report generated successfully",
            content = @Content(schema = @Schema(implementation = GenericResponse.class))
    )
    @GetMapping("/disbursement-report")
    @ModulePermission(module = ApplicationModules.REPORT, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getDisbursementReport(DisbursementReportCriteria criteria) {
        log.info("REST request to get disbursement report by criteria: {}", criteria);
        GenericResponse response = reportService.getDisbursementReport(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Collection report")
    @ApiResponse(
            responseCode = "200",
            description = "Collection report generated successfully",
            content = @Content(schema = @Schema(implementation = GenericResponse.class))
    )
    @GetMapping("/collection-report")
    @ModulePermission(module = ApplicationModules.REPORT, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getCollectionReport(CollectionReportCriteria criteria) {
        log.info("REST request to get collection report by criteria: {}", criteria);
        GenericResponse response = reportService.getCollectionReport(criteria);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Qualified topup report")
    @ApiResponse(
            responseCode = "200",
            description = "Qualified topup report generated successfully",
            content = @Content(schema = @Schema(implementation = GenericResponse.class))
    )
    @GetMapping("/qualified-topup-report")
    @ModulePermission(module = ApplicationModules.REPORT, action = ApplicationActions.READ, scopes = {ApplicationScopes.ALL_SCOPE})
    public ResponseEntity<?> getQualifiedTopupReport(QualifiedTopupReportCriteria criteria) {
        log.info("REST request to get qualified topup report by criteria: {}", criteria);
        GenericResponse response = reportService.getQualifiedTopupReport(criteria);
        return ResponseEntity.ok(response);
    }
}
