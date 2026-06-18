package com.mwananchigo.loanservice.criteria;

import com.mwananchigo.loanservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.IntegerFilter;
import tech.jhipster.service.filter.StringFilter;
import tech.jhipster.service.filter.BigDecimalFilter;
import tech.jhipster.service.filter.LocalDateFilter;

import java.io.Serializable;

@ParameterObject
public class RepaymentScheduleCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private LongFilter loanContractId;
    private IntegerFilter installmentNumber;
    private StringFilter dueDate;
    private StringFilter principalAmount;
    private StringFilter interestAmount;
    private StringFilter otherCharges;
    private StringFilter totalAmount;
    private BigDecimalFilter amountPaid;
    private LocalDateFilter datePaid;
    private StringFilter status;
    private Boolean distinct;

    public RepaymentScheduleCriteria() {}

    public RepaymentScheduleCriteria(RepaymentScheduleCriteria other) {
        super(other);
        if (other == null) return;
        this.id = other.id == null ? null : other.id.copy();
        this.loanContractId = other.loanContractId == null ? null : other.loanContractId.copy();
        this.installmentNumber = other.installmentNumber == null ? null : other.installmentNumber.copy();
        this.dueDate = other.dueDate == null ? null : other.dueDate.copy();
        this.principalAmount = other.principalAmount == null ? null : other.principalAmount.copy();
        this.interestAmount = other.interestAmount == null ? null : other.interestAmount.copy();
        this.otherCharges = other.otherCharges == null ? null : other.otherCharges.copy();
        this.totalAmount = other.totalAmount == null ? null : other.totalAmount.copy();
        this.amountPaid = other.amountPaid == null ? null : other.amountPaid.copy();
        this.datePaid = other.datePaid == null ? null : other.datePaid.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.distinct = other.distinct;
    }

    public LongFilter getId() { return id; }
    public void setId(LongFilter id) { this.id = id; }

    public LongFilter getLoanContractId() { return loanContractId; }
    public void setLoanContractId(LongFilter loanContractId) { this.loanContractId = loanContractId; }

    public IntegerFilter getInstallmentNumber() { return installmentNumber; }
    public void setInstallmentNumber(IntegerFilter installmentNumber) { this.installmentNumber = installmentNumber; }

    public StringFilter getDueDate() { return dueDate; }
    public void setDueDate(StringFilter dueDate) { this.dueDate = dueDate; }

    public StringFilter getPrincipalAmount() { return principalAmount; }
    public void setPrincipalAmount(StringFilter principalAmount) { this.principalAmount = principalAmount; }

    public StringFilter getInterestAmount() { return interestAmount; }
    public void setInterestAmount(StringFilter interestAmount) { this.interestAmount = interestAmount; }

    public StringFilter getOtherCharges() { return otherCharges; }
    public void setOtherCharges(StringFilter otherCharges) { this.otherCharges = otherCharges; }

    public StringFilter getTotalAmount() { return totalAmount; }
    public void setTotalAmount(StringFilter totalAmount) { this.totalAmount = totalAmount; }

    public BigDecimalFilter getAmountPaid() { return amountPaid; }
    public void setAmountPaid(BigDecimalFilter amountPaid) { this.amountPaid = amountPaid; }

    public LocalDateFilter getDatePaid() { return datePaid; }
    public void setDatePaid(LocalDateFilter datePaid) { this.datePaid = datePaid; }

    public StringFilter getStatus() { return status; }
    public void setStatus(StringFilter status) { this.status = status; }

    public Boolean getDistinct() { return distinct; }
    public void setDistinct(Boolean distinct) { this.distinct = distinct; }

    @Override
    public RepaymentScheduleCriteria copy() {
        return new RepaymentScheduleCriteria(this);
    }
}

