package com.mwananchigo.loanservice.model.views;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import javax.annotation.concurrent.Immutable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Immutable
@Table(name = "loan_register_view")
public class LoanRegisterView {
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

    @Column(name = "current_limit")
    private BigDecimal currentLimit;

    @Column(name = "principal")
    private BigDecimal principal;

    @Column(name = "outstanding_balance")
    private BigDecimal outstandingBalance;

    @Column(name = "amount_paid")
    private BigDecimal amountPaid;

    @Column(name = "application_date")
    private LocalDateTime applicationDate;

    @Column(name = "disbursement_date")
    private LocalDateTime disbursementDate;

    @Column(name = "amount_in_arrears")
    private BigDecimal amountInArrears;

    @Column(name = "days_in_arrears")
    private Integer daysInArrears;

    @Column(name = "loan_type")
    private String loanType;

    @Column(name = "loan_code")
    private String loanCode;

    @Column(name = "loan_category")
    private String loanCategory;

    @Column(name = "status")
    private String status;

    protected LoanRegisterView() {}

    public Long getLoanContractId() {
        return loanContractId;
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

    public BigDecimal getCurrentLimit() {
        return currentLimit;
    }

    public BigDecimal getPrincipal() {
        return principal;
    }

    public BigDecimal getOutstandingBalance() {
        return outstandingBalance;
    }

    public BigDecimal getAmountPaid() {
        return amountPaid;
    }

    public LocalDateTime getApplicationDate() {
        return applicationDate;
    }

    public LocalDateTime getDisbursementDate() {
        return disbursementDate;
    }

    public BigDecimal getAmountInArrears() {
        return amountInArrears;
    }

    public Integer getDaysInArrears() {
        return daysInArrears;
    }

    public String getLoanType() {
        return loanType;
    }

    public String getLoanCategory() {
        return loanCategory;
    }

    public String getStatus() {
        return status;
    }

    public String getLoanCode() { return loanCode; }
}
