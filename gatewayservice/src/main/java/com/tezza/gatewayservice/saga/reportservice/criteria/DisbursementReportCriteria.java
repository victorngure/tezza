package com.tezza.gatewayservice.saga.reportservice.criteria;

import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.BigDecimalFilter;
import tech.jhipster.service.filter.InstantFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class DisbursementReportCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter loanDisbursementId;
    private StringFilter loanNo;
    private StringFilter fullName;
    private StringFilter phoneNumber;
    private StringFilter nationalId;
    private BigDecimalFilter amountDisbursed;
    private InstantFilter disbursementDate;
    private StringFilter mpesaReferenceNumber;
    private StringFilter productName;
    private StringFilter productCode;
    private Boolean distinct;

    public DisbursementReportCriteria() {
    }

    public DisbursementReportCriteria(DisbursementReportCriteria other) {
        if (other == null) {
            return;
        }
        this.loanDisbursementId = other.loanDisbursementId == null ? null : other.loanDisbursementId.copy();
        this.loanNo = other.loanNo == null ? null : other.loanNo.copy();
        this.fullName = other.fullName == null ? null : other.fullName.copy();
        this.phoneNumber = other.phoneNumber == null ? null : other.phoneNumber.copy();
        this.nationalId = other.nationalId == null ? null : other.nationalId.copy();
        this.amountDisbursed = other.amountDisbursed == null ? null : other.amountDisbursed.copy();
        this.disbursementDate = other.disbursementDate == null ? null : other.disbursementDate.copy();
        this.mpesaReferenceNumber = other.mpesaReferenceNumber == null ? null : other.mpesaReferenceNumber.copy();
        this.productName = other.productName == null ? null : other.productName.copy();
        this.productCode = other.productCode == null ? null : other.productCode.copy();
        this.distinct = other.distinct;
    }

    @Override
    public DisbursementReportCriteria copy() {
        return new DisbursementReportCriteria(this);
    }

    public LongFilter getLoanDisbursementId() {
        return loanDisbursementId;
    }

    public void setLoanDisbursementId(LongFilter loanDisbursementId) {
        this.loanDisbursementId = loanDisbursementId;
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

    public BigDecimalFilter getAmountDisbursed() {
        return amountDisbursed;
    }

    public void setAmountDisbursed(BigDecimalFilter amountDisbursed) {
        this.amountDisbursed = amountDisbursed;
    }

    public InstantFilter getDisbursementDate() {
        return disbursementDate;
    }

    public void setDisbursementDate(InstantFilter disbursementDate) {
        this.disbursementDate = disbursementDate;
    }

    public StringFilter getMpesaReferenceNumber() {
        return mpesaReferenceNumber;
    }

    public void setMpesaReferenceNumber(StringFilter mpesaReferenceNumber) {
        this.mpesaReferenceNumber = mpesaReferenceNumber;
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

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }
}
