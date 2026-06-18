package com.tezza.gatewayservice.saga.loanservice.criteria;

import com.tezza.gatewayservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class LoanChargesCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private LongFilter loanContractId;
    private LongFilter chargeId;
    private StringFilter chargeName;
    private StringFilter chargeAmount;
    private StringFilter chargeValue;
    private StringFilter chargeMethod;
    private Boolean distinct;

    public LoanChargesCriteria() {}

    public LoanChargesCriteria(LoanChargesCriteria other) {
        super(other);
        if (other == null) return;
        this.id = other.id == null ? null : other.id.copy();
        this.loanContractId = other.loanContractId == null ? null : other.loanContractId.copy();
        this.chargeId = other.chargeId == null ? null : other.chargeId.copy();
        this.chargeName = other.chargeName == null ? null : other.chargeName.copy();
        this.chargeAmount = other.chargeAmount == null ? null : other.chargeAmount.copy();
        this.chargeValue = other.chargeValue == null ? null : other.chargeValue.copy();
        this.chargeMethod = other.chargeMethod == null ? null : other.chargeMethod.copy();
        this.distinct = other.distinct;
    }

    public LongFilter getId() { return id; }
    public void setId(LongFilter id) { this.id = id; }

    public LongFilter getLoanContractId() { return loanContractId; }
    public void setLoanContractId(LongFilter loanContractId) { this.loanContractId = loanContractId; }

    public LongFilter getChargeId() { return chargeId; }
    public void setChargeId(LongFilter chargeId) { this.chargeId = chargeId; }

    public StringFilter getChargeName() { return chargeName; }
    public void setChargeName(StringFilter chargeName) { this.chargeName = chargeName; }

    public StringFilter getChargeAmount() { return chargeAmount; }
    public void setChargeAmount(StringFilter chargeAmount) { this.chargeAmount = chargeAmount; }

    public StringFilter getChargeValue() { return chargeValue; }
    public void setChargeValue(StringFilter chargeValue) { this.chargeValue = chargeValue; }

    public StringFilter getChargeMethod() { return chargeMethod; }
    public void setChargeMethod(StringFilter chargeMethod) { this.chargeMethod = chargeMethod; }

    public Boolean getDistinct() { return distinct; }
    public void setDistinct(Boolean distinct) { this.distinct = distinct; }

    @Override
    public LoanChargesCriteria copy() {
        return new LoanChargesCriteria(this);
    }
}

