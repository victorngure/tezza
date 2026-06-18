package com.mwananchigo.loanservice.model.views;

import jakarta.persistence.*;
import org.hibernate.annotations.Immutable;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Immutable
@Table(name = "qualified_topup_report_view")
public class QualifiedTopupReportView {

    @Id
    @Column(name = "loan_contract_id")
    private Long loanContractId;

    @Column(name = "loan_no")
    private String loanNo;

    @Column(name = "full_name")
    private String fullName;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "national_id")
    private String nationalId;

    @Column(name = "outstanding_balance")
    private BigDecimal outstandingBalance;

    @Column(name = "loan_limit")
    private BigDecimal loanLimit;

    @Column(name = "eligible_topup_amount")
    private BigDecimal eligibleTopupAmount;

    @Column(name = "product_name")
    private String productName;

    @Column(name = "product_code")
    private String productCode;

    @Column(name = "status")
    private String status;

    @Column(name = "loan_application_date")
    private LocalDateTime loanApplicationDate;

    // Getters and Setters

    public Long getLoanContractId() {
        return loanContractId;
    }

    public void setLoanContractId(Long loanContractId) {
        this.loanContractId = loanContractId;
    }

    public String getLoanNo() {
        return loanNo;
    }

    public void setLoanNo(String loanNo) {
        this.loanNo = loanNo;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public BigDecimal getOutstandingBalance() {
        return outstandingBalance;
    }

    public void setOutstandingBalance(BigDecimal outstandingBalance) {
        this.outstandingBalance = outstandingBalance;
    }

    public BigDecimal getLoanLimit() {
        return loanLimit;
    }

    public void setLoanLimit(BigDecimal loanLimit) {
        this.loanLimit = loanLimit;
    }

    public BigDecimal getEligibleTopupAmount() {
        return eligibleTopupAmount;
    }

    public void setEligibleTopupAmount(BigDecimal eligibleTopupAmount) {
        this.eligibleTopupAmount = eligibleTopupAmount;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getLoanApplicationDate() {
        return loanApplicationDate;
    }
}