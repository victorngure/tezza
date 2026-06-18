package com.tezza.gatewayservice.saga.reportservice.criteria;

import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.BigDecimalFilter;
import tech.jhipster.service.filter.InstantFilter;
import tech.jhipster.service.filter.IntegerFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class LoanRegisterCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter loanContractId;
    private StringFilter loanNo;
    private StringFilter fullName;
    private StringFilter phoneNumber;
    private StringFilter nationalId;
    private BigDecimalFilter currentLimit;
    private BigDecimalFilter principal;
    private BigDecimalFilter outstandingBalance;
    private BigDecimalFilter amountPaid;
    private InstantFilter applicationDate;
    private InstantFilter disbursementDate;
    private BigDecimalFilter amountInArrears;
    private IntegerFilter daysInArrears;
    private StringFilter loanType;
    private StringFilter loanCategory;
    private StringFilter loanCode;
    private StringFilter status;
    private Boolean distinct;

    public LoanRegisterCriteria() {
    }

    public LoanRegisterCriteria(LoanRegisterCriteria other) {
        if (other == null) {
            return;
        }
        this.loanContractId = other.loanContractId == null ? null : other.loanContractId.copy();
        this.loanNo = other.loanNo == null ? null : other.loanNo.copy();
        this.fullName = other.fullName == null ? null : other.fullName.copy();
        this.phoneNumber = other.phoneNumber == null ? null : other.phoneNumber.copy();
        this.nationalId = other.nationalId == null ? null : other.nationalId.copy();
        this.currentLimit = other.currentLimit == null ? null : other.currentLimit.copy();
        this.principal = other.principal == null ? null : other.principal.copy();
        this.outstandingBalance = other.outstandingBalance == null ? null : other.outstandingBalance.copy();
        this.amountPaid = other.amountPaid == null ? null : other.amountPaid.copy();
        this.applicationDate = other.applicationDate == null ? null : other.applicationDate.copy();
        this.disbursementDate = other.disbursementDate == null ? null : other.disbursementDate.copy();
        this.amountInArrears = other.amountInArrears == null ? null : other.amountInArrears.copy();
        this.daysInArrears = other.daysInArrears == null ? null : other.daysInArrears.copy();
        this.loanType = other.loanType == null ? null : other.loanType.copy();
        this.loanCategory = other.loanCategory == null ? null : other.loanCategory.copy();
        this.loanCode = other.loanCode == null ? null : other.loanCode.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.distinct = other.distinct;
    }

    @Override
    public LoanRegisterCriteria copy() {
        return new LoanRegisterCriteria(this);
    }

    public LongFilter getLoanContractId() {
        return loanContractId;
    }

    public void setLoanContractId(LongFilter loanContractId) {
        this.loanContractId = loanContractId;
    }

    public StringFilter getLoanNo() {
        return loanNo;
    }

    public void setLoanNo(StringFilter loanNo) {
        this.loanNo = loanNo;
    }

    public StringFilter getFullName() {
        return fullName;
    }

    public void setFullName(StringFilter fullName) {
        this.fullName = fullName;
    }

    public StringFilter getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(StringFilter phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public StringFilter getNationalId() {
        return nationalId;
    }

    public void setNationalId(StringFilter nationalId) {
        this.nationalId = nationalId;
    }

    public BigDecimalFilter getCurrentLimit() {
        return currentLimit;
    }

    public void setCurrentLimit(BigDecimalFilter currentLimit) {
        this.currentLimit = currentLimit;
    }

    public BigDecimalFilter getPrincipal() {
        return principal;
    }

    public void setPrincipal(BigDecimalFilter principal) {
        this.principal = principal;
    }

    public BigDecimalFilter getOutstandingBalance() {
        return outstandingBalance;
    }

    public void setOutstandingBalance(BigDecimalFilter outstandingBalance) {
        this.outstandingBalance = outstandingBalance;
    }

    public BigDecimalFilter getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(BigDecimalFilter amountPaid) {
        this.amountPaid = amountPaid;
    }

    public InstantFilter getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(InstantFilter applicationDate) {
        this.applicationDate = applicationDate;
    }

    public InstantFilter getDisbursementDate() {
        return disbursementDate;
    }

    public void setDisbursementDate(InstantFilter disbursementDate) {
        this.disbursementDate = disbursementDate;
    }

    public BigDecimalFilter getAmountInArrears() {
        return amountInArrears;
    }

    public void setAmountInArrears(BigDecimalFilter amountInArrears) {
        this.amountInArrears = amountInArrears;
    }

    public IntegerFilter getDaysInArrears() {
        return daysInArrears;
    }

    public void setDaysInArrears(IntegerFilter daysInArrears) {
        this.daysInArrears = daysInArrears;
    }

    public StringFilter getLoanType() {
        return loanType;
    }

    public void setLoanType(StringFilter loanType) {
        this.loanType = loanType;
    }

    public StringFilter getLoanCategory() {
        return loanCategory;
    }

    public void setLoanCategory(StringFilter loanCategory) {
        this.loanCategory = loanCategory;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    public StringFilter getStatus() {
        return status;
    }

    public void setStatus(StringFilter status) {
        this.status = status;
    }

    public StringFilter getLoanCode() {
        return loanCode;
    }

    public void setLoanCode(StringFilter loanCode) {
        this.loanCode = loanCode;
    }
}
