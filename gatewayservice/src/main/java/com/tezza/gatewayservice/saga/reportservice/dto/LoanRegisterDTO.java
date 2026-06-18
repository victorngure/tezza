package com.tezza.gatewayservice.saga.reportservice.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class LoanRegisterDTO {
    private Long loanContractId;
    private String loanNo;
    private String fullName;
    private String phoneNumber;
    private String nationalId;
    private BigDecimal currentLimit;
    private BigDecimal principal;
    private BigDecimal outstandingBalance;
    private BigDecimal amountPaid;
    private LocalDateTime applicationDate;
    private LocalDateTime disbursementDate;
    private BigDecimal amountInArrears;
    private Integer daysInArrears;
    private String loanType;
    private String loanCategory;
    private String loanCode;
    private String status;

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

    public BigDecimal getCurrentLimit() {
        return currentLimit;
    }

    public void setCurrentLimit(BigDecimal currentLimit) {
        this.currentLimit = currentLimit;
    }

    public BigDecimal getPrincipal() {
        return principal;
    }

    public void setPrincipal(BigDecimal principal) {
        this.principal = principal;
    }

    public BigDecimal getOutstandingBalance() {
        return outstandingBalance;
    }

    public void setOutstandingBalance(BigDecimal outstandingBalance) {
        this.outstandingBalance = outstandingBalance;
    }

    public BigDecimal getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(BigDecimal amountPaid) {
        this.amountPaid = amountPaid;
    }

    public LocalDateTime getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(LocalDateTime applicationDate) {
        this.applicationDate = applicationDate;
    }

    public LocalDateTime getDisbursementDate() {
        return disbursementDate;
    }

    public void setDisbursementDate(LocalDateTime disbursementDate) {
        this.disbursementDate = disbursementDate;
    }

    public BigDecimal getAmountInArrears() {
        return amountInArrears;
    }

    public void setAmountInArrears(BigDecimal amountInArrears) {
        this.amountInArrears = amountInArrears;
    }

    public Integer getDaysInArrears() {
        return daysInArrears;
    }

    public void setDaysInArrears(Integer daysInArrears) {
        this.daysInArrears = daysInArrears;
    }

    public String getLoanType() {
        return loanType;
    }

    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }

    public String getLoanCategory() {
        return loanCategory;
    }

    public void setLoanCategory(String loanCategory) {
        this.loanCategory = loanCategory;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLoanCode() {
        return loanCode;
    }

    public void setLoanCode(String loanCode) {
        this.loanCode = loanCode;
    }
}
