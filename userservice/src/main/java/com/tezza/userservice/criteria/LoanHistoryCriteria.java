package com.tezza.userservice.criteria;

import com.tezza.userservice.shared.generic.GenericCriteria;
import tech.jhipster.service.Criteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.BigDecimalFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class LoanHistoryCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private LongFilter userId;
    private StringFilter status;
    private LongFilter totalLoans;
    private LongFilter activeLoans;
    private BigDecimalFilter currentLoanBalance;
    private BigDecimalFilter totalLoanBalance;
    private BigDecimalFilter highestApprovedAmount;
    private LongFilter currentDaysInArrears;
    private Boolean distinct;

    public LoanHistoryCriteria(LoanHistoryCriteria other) {
        super(other);
        if (other == null) {
            return;
        }
        this.id = other.id == null ? null : other.id.copy();
        this.userId = other.userId == null ? null : other.userId.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.totalLoans = other.totalLoans == null ? null : other.totalLoans.copy();
        this.activeLoans = other.activeLoans == null ? null : other.activeLoans.copy();
        this.currentLoanBalance = other.currentLoanBalance == null ? null : other.currentLoanBalance.copy();
        this.totalLoanBalance = other.totalLoanBalance == null ? null : other.totalLoanBalance.copy();
        this.highestApprovedAmount = other.highestApprovedAmount == null ? null : other.highestApprovedAmount.copy();
        this.currentDaysInArrears = other.currentDaysInArrears == null ? null : other.currentDaysInArrears.copy();
        this.distinct = other.distinct;
    }

    public LongFilter getId() {
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public LongFilter getUserId() {
        return userId;
    }

    public void setUserId(LongFilter userId) {
        this.userId = userId;
    }

    public StringFilter getStatus() {
        return status;
    }

    public void setStatus(StringFilter status) {
        this.status = status;
    }

    public LongFilter getTotalLoans() {
        return totalLoans;
    }

    public void setTotalLoans(LongFilter totalLoans) {
        this.totalLoans = totalLoans;
    }

    public LongFilter getActiveLoans() {
        return activeLoans;
    }

    public void setActiveLoans(LongFilter activeLoans) {
        this.activeLoans = activeLoans;
    }

    public BigDecimalFilter getCurrentLoanBalance() {
        return currentLoanBalance;
    }

    public void setCurrentLoanBalance(BigDecimalFilter currentLoanBalance) {
        this.currentLoanBalance = currentLoanBalance;
    }

    public BigDecimalFilter getTotalLoanBalance() {
        return totalLoanBalance;
    }

    public void setTotalLoanBalance(BigDecimalFilter totalLoanBalance) {
        this.totalLoanBalance = totalLoanBalance;
    }

    public LongFilter getCurrentDaysInArrears() {
        return currentDaysInArrears;
    }

    public void setCurrentDaysInArrears(LongFilter currentDaysInArrears) {
        this.currentDaysInArrears = currentDaysInArrears;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    public BigDecimalFilter getHighestApprovedAmount() {
        return highestApprovedAmount;
    }

    public void setHighestApprovedAmount(BigDecimalFilter highestApprovedAmount) {
        this.highestApprovedAmount = highestApprovedAmount;
    }

    @Override
    public LoanHistoryCriteria copy() {
        return new LoanHistoryCriteria(this);
    }
}