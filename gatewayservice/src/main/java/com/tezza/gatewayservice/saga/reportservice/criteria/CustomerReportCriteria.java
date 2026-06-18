package com.tezza.gatewayservice.saga.reportservice.criteria;

import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.BigDecimalFilter;
import tech.jhipster.service.filter.InstantFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class CustomerReportCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter userId;
    private StringFilter externalUserId;
    private StringFilter fullNames;
    private StringFilter phoneNumber;
    private StringFilter nationalId;
    private StringFilter status;
    private InstantFilter createdAt;
    private BigDecimalFilter limitAmount;
    private InstantFilter lastRescoredAt;
    private StringFilter customerType;
    private Boolean distinct;

    public CustomerReportCriteria() {
    }

    public CustomerReportCriteria(CustomerReportCriteria other) {
        if (other == null) {
            return;
        }
        this.userId = other.userId == null ? null : other.userId.copy();
        this.externalUserId = other.externalUserId == null ? null : other.externalUserId.copy();
        this.fullNames = other.fullNames == null ? null : other.fullNames.copy();
        this.phoneNumber = other.phoneNumber == null ? null : other.phoneNumber.copy();
        this.nationalId = other.nationalId == null ? null : other.nationalId.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.createdAt = other.createdAt == null ? null : other.createdAt.copy();
        this.limitAmount = other.limitAmount == null ? null : other.limitAmount.copy();
        this.lastRescoredAt = other.lastRescoredAt == null ? null : other.lastRescoredAt.copy();
        this.customerType = other.customerType == null ? null : other.customerType.copy();
        this.distinct = other.distinct;
    }

    @Override
    public CustomerReportCriteria copy() {
        return new CustomerReportCriteria(this);
    }

    public LongFilter getUserId() {
        return userId;
    }

    public void setUserId(LongFilter userId) {
        this.userId = userId;
    }

    public StringFilter getExternalUserId() {
        return externalUserId;
    }

    public void setExternalUserId(StringFilter externalUserId) {
        this.externalUserId = externalUserId;
    }

    public StringFilter getFullNames() {
        return fullNames;
    }

    public void setFullNames(StringFilter fullNames) {
        this.fullNames = fullNames;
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

    public StringFilter getStatus() {
        return status;
    }

    public void setStatus(StringFilter status) {
        this.status = status;
    }

    public InstantFilter getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(InstantFilter createdAt) {
        this.createdAt = createdAt;
    }

    public BigDecimalFilter getLimitAmount() {
        return limitAmount;
    }

    public void setLimitAmount(BigDecimalFilter limitAmount) {
        this.limitAmount = limitAmount;
    }

    public InstantFilter getLastRescoredAt() {
        return lastRescoredAt;
    }

    public void setLastRescoredAt(InstantFilter lastRescoredAt) {
        this.lastRescoredAt = lastRescoredAt;
    }

    public StringFilter getCustomerType() {
        return customerType;
    }

    public void setCustomerType(StringFilter customerType) {
        this.customerType = customerType;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }
}
