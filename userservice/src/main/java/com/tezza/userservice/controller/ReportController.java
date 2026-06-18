package com.tezza.userservice.controller;

import com.tezza.userservice.criteria.CustomerReportCriteria;
import com.tezza.userservice.model.views.CustomerReport;
import com.tezza.userservice.service.CustomerReportService;
import com.tezza.userservice.shared.generic.GenericResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {
    private static final Logger log = LoggerFactory.getLogger(ReportController.class);

    private final CustomerReportService customerReportService;

    public ReportController(CustomerReportService customerReportService) {
        this.customerReportService = customerReportService;
    }

    @GetMapping("customers")
    public ResponseEntity<?> getCustomerReports(CustomerReportCriteria criteria) {
        log.info("REST request to get CustomerReports by criteria: {}", criteria);

        List<CustomerReport> reports = customerReportService.findByCriteria(criteria);
        return ResponseEntity.ok(GenericResponse.success(null, reports));
    }
}
