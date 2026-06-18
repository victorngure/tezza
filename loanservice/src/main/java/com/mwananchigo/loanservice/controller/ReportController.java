package com.mwananchigo.loanservice.controller;

import com.mwananchigo.loanservice.criteria.CollectionReportCriteria;
import com.mwananchigo.loanservice.criteria.DisbursementReportCriteria;
import com.mwananchigo.loanservice.criteria.LoanRegisterCriteria;
import com.mwananchigo.loanservice.criteria.QualifiedTopupReportCriteria;
import com.mwananchigo.loanservice.model.views.CollectionReportView;
import com.mwananchigo.loanservice.model.views.DisbursementReportView;
import com.mwananchigo.loanservice.model.views.LoanRegisterView;
import com.mwananchigo.loanservice.model.views.QualifiedTopupReportView;
import com.mwananchigo.loanservice.service.ReportService;
import com.mwananchigo.loanservice.shared.generic.GenericResponse;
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

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/loan-register")
    public ResponseEntity<?> getLoanRegister(LoanRegisterCriteria criteria) {
        log.info("REST request to get LoanRegister by criteria: {}", criteria);

        List<LoanRegisterView> result = reportService.findByCriteria(criteria);
        return ResponseEntity.ok(GenericResponse.success(null, result));
    }

    @GetMapping("/disbursement-report")
    public ResponseEntity<?> getDisbursementReport(DisbursementReportCriteria criteria) {
        log.info("REST request to get DisbursementReport by criteria: {}", criteria);

        List<DisbursementReportView> result = reportService.findDisbursementReportByCriteria(criteria);
        return ResponseEntity.ok(GenericResponse.success(null, result));
    }

    @GetMapping("/collection-report")
    public ResponseEntity<?> getCollectionReport(CollectionReportCriteria criteria) {
        log.info("REST request to get CollectionReport by criteria: {}", criteria);

        List<CollectionReportView> result = reportService.findCollectionReportByCriteria(criteria);
        return ResponseEntity.ok(GenericResponse.success(null, result));
    }

    @GetMapping("/qualified-topup-report")
    public ResponseEntity<?> getQualifiedTopupReport(QualifiedTopupReportCriteria criteria) {
        log.info("REST request to get QualifiedTopupReport by criteria: {}", criteria);

        List<QualifiedTopupReportView> result = reportService.findQualifiedTopupReportByCriteria(criteria);
        return ResponseEntity.ok(GenericResponse.success(null, result));
    }
}
