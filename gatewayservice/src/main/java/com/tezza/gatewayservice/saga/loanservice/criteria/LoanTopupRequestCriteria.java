package com.tezza.gatewayservice.saga.loanservice.criteria;

import com.tezza.gatewayservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.BigDecimalFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class LoanTopupRequestCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private StringFilter memberNumber;
    private BigDecimalFilter amount;
    private StringFilter productType;
    private StringFilter loanApplicationReference;
    private StringFilter previousLoanReference;
    private LongFilter loanApplicationId;
    private StringFilter status;
    private Boolean distinct;

    public LoanTopupRequestCriteria() {}
    public LoanTopupRequestCriteria(LoanTopupRequestCriteria other) {
        super(other);
        if (other == null) return;
        this.id = other.id == null ? null : other.id.copy();
        this.memberNumber = other.memberNumber == null ? null : other.memberNumber.copy();
        this.amount = other.amount == null ? null : other.amount.copy();
        this.productType = other.productType == null ? null : other.productType.copy();
        this.loanApplicationReference = other.loanApplicationReference == null ? null : other.loanApplicationReference.copy();
        this.previousLoanReference = other.previousLoanReference == null ? null : other.previousLoanReference.copy();
        this.loanApplicationId = other.loanApplicationId == null ? null : other.loanApplicationId.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.distinct = other.distinct;
    }

    public LongFilter getId() { return id; }
    public void setId(LongFilter id) { this.id = id; }
    public StringFilter getMemberNumber() { return memberNumber; }
    public void setMemberNumber(StringFilter memberNumber) { this.memberNumber = memberNumber; }
    public BigDecimalFilter getAmount() { return amount; }
    public void setAmount(BigDecimalFilter amount) { this.amount = amount; }
    public StringFilter getProductType() { return productType; }
    public void setProductType(StringFilter productType) { this.productType = productType; }
    public StringFilter getLoanApplicationReference() { return loanApplicationReference; }
    public void setLoanApplicationReference(StringFilter loanApplicationReference) { this.loanApplicationReference = loanApplicationReference; }
    public StringFilter getPreviousLoanReference() { return previousLoanReference; }
    public void setPreviousLoanReference(StringFilter previousLoanReference) { this.previousLoanReference = previousLoanReference; }
    public LongFilter getLoanApplicationId() { return loanApplicationId; }
    public void setLoanApplicationId(LongFilter loanApplicationId) { this.loanApplicationId = loanApplicationId; }
    public StringFilter getStatus() { return status; }
    public void setStatus(StringFilter status) { this.status = status; }
    public Boolean getDistinct() { return distinct; }
    public void setDistinct(Boolean distinct) { this.distinct = distinct; }

    @Override
    public LoanTopupRequestCriteria copy() {
        return new LoanTopupRequestCriteria(this);
    }
}

