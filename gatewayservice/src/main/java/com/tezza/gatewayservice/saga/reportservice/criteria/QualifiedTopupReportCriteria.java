package com.tezza.gatewayservice.saga.reportservice.criteria;

import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.BigDecimalFilter;
import tech.jhipster.service.filter.InstantFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class QualifiedTopupReportCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter loanContractId;
    private StringFilter loanNo;
    private StringFilter fullName;
    private StringFilter phoneNumber;
    private StringFilter nationalId;
    private BigDecimalFilter outstandingBalance;
    private BigDecimalFilter loanLimit;
    private BigDecimalFilter eligibleTopupAmount;
    private StringFilter productName;
    private StringFilter productCode;
    private StringFilter status;
    private InstantFilter loanApplicationDate;
    private Boolean distinct;

    public QualifiedTopupReportCriteria() {
    }

    public QualifiedTopupReportCriteria(QualifiedTopupReportCriteria other) {
        if (other == null) {
            return;
        }
        this.loanContractId = other.loanContractId == null ? null : other.loanContractId.copy();
        this.loanNo = other.loanNo == null ? null : other.loanNo.copy();
        this.fullName = other.fullName == null ? null : other.fullName.copy();
        this.phoneNumber = other.phoneNumber == null ? null : other.phoneNumber.copy();
        this.nationalId = other.nationalId == null ? null : other.nationalId.copy();
        this.outstandingBalance = other.outstandingBalance == null ? null : other.outstandingBalance.copy();
        this.loanLimit = other.loanLimit == null ? null : other.loanLimit.copy();
        this.eligibleTopupAmount = other.eligibleTopupAmount == null ? null : other.eligibleTopupAmount.copy();
        this.productName = other.productName == null ? null : other.productName.copy();
        this.productCode = other.productCode == null ? null : other.productCode.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.loanApplicationDate = other.loanApplicationDate == null ? null : other.loanApplicationDate.copy();
        this.distinct = other.distinct;
    }

    @Override
    public QualifiedTopupReportCriteria copy() {
        return new QualifiedTopupReportCriteria(this);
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

    public BigDecimalFilter getOutstandingBalance() {
        return outstandingBalance;
    }

    public void setOutstandingBalance(BigDecimalFilter outstandingBalance) {
        this.outstandingBalance = outstandingBalance;
    }

    public BigDecimalFilter getLoanLimit() {
        return loanLimit;
    }

    public void setLoanLimit(BigDecimalFilter loanLimit) {
        this.loanLimit = loanLimit;
    }

    public BigDecimalFilter getEligibleTopupAmount() {
        return eligibleTopupAmount;
    }

    public void setEligibleTopupAmount(BigDecimalFilter eligibleTopupAmount) {
        this.eligibleTopupAmount = eligibleTopupAmount;
    }

    public StringFilter getProductName() {
        return productName;
    }

    public void setProductName(StringFilter productName) {
        this.productName = productName;
    }

    public StringFilter getProductCode() {
        return productCode;
    }

    public void setProductCode(StringFilter productCode) {
        this.productCode = productCode;
    }

    public StringFilter getStatus() {
        return status;
    }

    public void setStatus(StringFilter status) {
        this.status = status;
    }

    public InstantFilter getLoanApplicationDate() {
        return loanApplicationDate;
    }

    public void setLoanApplicationDate(InstantFilter loanApplicationDate) {
        this.loanApplicationDate = loanApplicationDate;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }
}
