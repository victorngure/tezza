package com.mwananchigo.loanservice.criteria;

import com.mwananchigo.loanservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class LoanDetailsRequestCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private StringFilter loanApplicationReference;
    private LongFilter loanApplicationId;
    private StringFilter status;
    private LongFilter loanContractId;
    private Boolean distinct;

    public LoanDetailsRequestCriteria() {}

    public LoanDetailsRequestCriteria(LoanDetailsRequestCriteria other) {
        super(other);
        if (other == null) return;
        this.id = other.id == null ? null : other.id.copy();
        this.loanApplicationReference = other.loanApplicationReference == null ? null : other.loanApplicationReference.copy();
        this.loanApplicationId = other.loanApplicationId == null ? null : other.loanApplicationId.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.loanContractId = other.loanContractId == null ? null : other.loanContractId.copy();
        this.distinct = other.distinct;
    }

    public LongFilter getId() { return id; }
    public void setId(LongFilter id) { this.id = id; }

    public StringFilter getLoanApplicationReference() { return loanApplicationReference; }
    public void setLoanApplicationReference(StringFilter loanApplicationReference) { this.loanApplicationReference = loanApplicationReference; }

    public LongFilter getLoanApplicationId() { return loanApplicationId; }
    public void setLoanApplicationId(LongFilter loanApplicationId) { this.loanApplicationId = loanApplicationId; }

    public StringFilter getStatus() { return status; }
    public void setStatus(StringFilter status) { this.status = status; }

    public LongFilter getLoanContractId() { return loanContractId; }
    public void setLoanContractId(LongFilter loanContractId) { this.loanContractId = loanContractId; }

    public Boolean getDistinct() { return distinct; }
    public void setDistinct(Boolean distinct) { this.distinct = distinct; }

    @Override
    public LoanDetailsRequestCriteria copy() {
        return new LoanDetailsRequestCriteria(this);
    }
}
