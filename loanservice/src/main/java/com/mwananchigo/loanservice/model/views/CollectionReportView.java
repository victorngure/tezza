package com.mwananchigo.loanservice.model.views;

import jakarta.persistence.*;
import org.hibernate.annotations.Immutable;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Immutable
@Table(name = "collection_report_view")
public class CollectionReportView {

    @Id
    @Column(name = "loan_repayment_id")
    private Long loanRepaymentId;

    @Column(name = "loan_no")
    private String loanNo;

    @Column(name = "full_name")
    private String fullName;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "national_id")
    private String nationalId;

    @Column(name = "amount_paid")
    private BigDecimal amountPaid;

    @Column(name = "repayment_date")
    private LocalDateTime repaymentDate;

    @Column(name = "mpesa_reference_number")
    private String mpesaReferenceNumber;

    @Column(name = "product_name")
    private String productName;

    @Column(name = "product_code")
    private String productCode;

    public CollectionReportView() {
        // Default constructor
    }

    public Long getLoanRepaymentId() {
        return loanRepaymentId;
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

    public BigDecimal getAmountPaid() {
        return amountPaid;
    }

    public LocalDateTime getRepaymentDate() {
        return repaymentDate;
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
