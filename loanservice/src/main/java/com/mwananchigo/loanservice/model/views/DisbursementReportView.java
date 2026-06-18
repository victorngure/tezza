package com.mwananchigo.loanservice.model.views;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import javax.annotation.concurrent.Immutable;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Immutable
@Table(name = "disbursement_report_view")
public class DisbursementReportView {
    @Id
    @Column(name = "loan_disbursement_id")
    private Long loanDisbursementId;

    @Column(name = "loan_no")
    private String loanNo;

    @Column(name = "full_name")
    private String fullName;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "national_id")
    private String nationalId;

    @Column(name = "amount_disbursed")
    private BigDecimal amountDisbursed;

    @Column(name = "disbursement_date")
    private LocalDate disbursementDate;

    @Column(name = "mpesa_reference_number")
    private String mpesaReferenceNumber;

    @Column(name = "product_name")
    private String productName;

    @Column(name = "product_code")
    private String productCode;

    protected DisbursementReportView() {
        // Required by JPA
    }

    public Long getLoanDisbursementId() {
        return loanDisbursementId;
    }

    public String getLoanNo() {
        return loanNo;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getNationalId() {
        return nationalId;
    }

    public BigDecimal getAmountDisbursed() {
        return amountDisbursed;
    }

    public LocalDate getDisbursementDate() {
        return disbursementDate;
    }

    public String getMpesaReferenceNumber() {
        return mpesaReferenceNumber;
    }

    public String getProductName() {
        return productName;
    }

    public String getProductCode() {
        return productCode;
    }
}
