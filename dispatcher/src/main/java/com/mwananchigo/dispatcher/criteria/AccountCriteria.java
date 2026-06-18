package com.mwananchigo.dispatcher.criteria;

import com.mwananchigo.dispatcher.shared.generic.GenericCriteria;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.BigDecimalFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

public class AccountCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private StringFilter accountNumber;
    private StringFilter accountName;
    private StringFilter accountType;
    private StringFilter status;
    private BigDecimalFilter workingAccountAvailable;
    private BigDecimalFilter utilityAccountAvailable;
    private BigDecimalFilter chargesPaidAccountAvailable;
    private BigDecimalFilter merchantAccountAvailable;
    private Boolean distinct;

    public AccountCriteria() {}

    public AccountCriteria(AccountCriteria other) {
        super(other);
        if (other == null) {
            return;
        }
        this.id = other.id == null ? null : other.id.copy();
        this.accountNumber = other.accountNumber == null ? null : other.accountNumber.copy();
        this.accountName = other.accountName == null ? null : other.accountName.copy();
        this.accountType = other.accountType == null ? null : other.accountType.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.workingAccountAvailable = other.workingAccountAvailable == null ? null : other.workingAccountAvailable.copy();
        this.utilityAccountAvailable = other.utilityAccountAvailable == null ? null : other.utilityAccountAvailable.copy();
        this.chargesPaidAccountAvailable = other.chargesPaidAccountAvailable == null ? null : other.chargesPaidAccountAvailable.copy();
        this.merchantAccountAvailable = other.merchantAccountAvailable == null ? null : other.merchantAccountAvailable.copy();
        this.distinct = other.distinct;
    }

    @Override
    public AccountCriteria copy() {
        return new AccountCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(StringFilter accountNumber) {
        this.accountNumber = accountNumber;
    }

    public StringFilter getAccountName() {
        return accountName;
    }

    public void setAccountName(StringFilter accountName) {
        this.accountName = accountName;
    }

    public StringFilter getAccountType() {
        return accountType;
    }

    public void setAccountType(StringFilter accountType) {
        this.accountType = accountType;
    }

    public StringFilter getStatus() {
        return status;
    }

    public void setStatus(StringFilter status) {
        this.status = status;
    }

    public BigDecimalFilter getWorkingAccountAvailable() {
        return workingAccountAvailable;
    }

    public void setWorkingAccountAvailable(BigDecimalFilter workingAccountAvailable) {
        this.workingAccountAvailable = workingAccountAvailable;
    }

    public BigDecimalFilter getUtilityAccountAvailable() {
        return utilityAccountAvailable;
    }

    public void setUtilityAccountAvailable(BigDecimalFilter utilityAccountAvailable) {
        this.utilityAccountAvailable = utilityAccountAvailable;
    }

    public BigDecimalFilter getChargesPaidAccountAvailable() {
        return chargesPaidAccountAvailable;
    }

    public void setChargesPaidAccountAvailable(BigDecimalFilter chargesPaidAccountAvailable) {
        this.chargesPaidAccountAvailable = chargesPaidAccountAvailable;
    }

    public BigDecimalFilter getMerchantAccountAvailable() {
        return merchantAccountAvailable;
    }

    public void setMerchantAccountAvailable(BigDecimalFilter merchantAccountAvailable) {
        this.merchantAccountAvailable = merchantAccountAvailable;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }
}
