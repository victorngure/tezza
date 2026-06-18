package com.tezza.gatewayservice.saga.reportservice.criteria;

import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.BigDecimalFilter;
import tech.jhipster.service.filter.InstantFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class CollectionReportCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter loanRepaymentId;
    private StringFilter loanNo;
    private StringFilter fullName;
    private StringFilter phoneNumber;
    private StringFilter nationalId;
    private BigDecimalFilter amountPaid;
    private InstantFilter repaymentDate;
    private StringFilter mpesaReferenceNumber;
    private StringFilter productName;
    private StringFilter productCode;
    private Boolean distinct;

    public CollectionReportCriteria() {
    }

    public CollectionReportCriteria(CollectionReportCriteria other) {
        if (other == null) {
            return;
        }
        this.loanRepaymentId = other.loanRepaymentId == null ? null : other.loanRepaymentId.copy();
        this.loanNo = other.loanNo == null ? null : other.loanNo.copy();
        this.fullName = other.fullName == null ? null : other.fullName.copy();
        this.phoneNumber = other.phoneNumber == null ? null : other.phoneNumber.copy();
        this.nationalId = other.nationalId == null ? null : other.nationalId.copy();
        this.amountPaid = other.amountPaid == null ? null : other.amountPaid.copy();
        this.repaymentDate = other.repaymentDate == null ? null : other.repaymentDate.copy();
        this.mpesaReferenceNumber = other.mpesaReferenceNumber == null ? null : other.mpesaReferenceNumber.copy();
        this.productName = other.productName == null ? null : other.productName.copy();
        this.productCode = other.productCode == null ? null : other.productCode.copy();
        this.distinct = other.distinct;
    }

    @Override
    public CollectionReportCriteria copy() {
        return new CollectionReportCriteria(this);
    }

    public LongFilter getLoanRepaymentId() {
        return loanRepaymentId;
    }

    public void setLoanRepaymentId(LongFilter loanRepaymentId) {
        this.loanRepaymentId = loanRepaymentId;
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

    public BigDecimalFilter getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(BigDecimalFilter amountPaid) {
        this.amountPaid = amountPaid;
    }

    public InstantFilter getRepaymentDate() {
        return repaymentDate;
    }

    public void setRepaymentDate(InstantFilter repaymentDate) {
        this.repaymentDate = repaymentDate;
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
