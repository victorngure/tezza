package com.tezza.gatewayservice.saga.loanservice.criteria;

import com.tezza.gatewayservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

import java.io.Serializable;

@ParameterObject
public class LoanContractCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private LongFilter loanApplicationId;
    private LongFilter customerId;
    private StringFilter customerName;
    private StringFilter nationalId;
    private StringFilter phoneNumber;
    private LongFilter productId;
    private StringFilter productName;
    private StringFilter productCode;
    private BigDecimalFilter principalAmount;
    private BigDecimalFilter disbursementAmount;
    private InstantFilter disbursementDate;
    private StringFilter tenure;
    private StringFilter installmentFrequency;
    private StringFilter maturityDate;
    private StringFilter status;
    private StringFilter loanReference;
    private BigDecimalFilter penaltyAmount;
    private InstantFilter dueDate;
    private IntegerFilter daysInArrears;
    private Boolean distinct;

    public LoanContractCriteria() {}

    public LoanContractCriteria(LoanContractCriteria other) {
        super(other);
        if (other == null) return;
        this.id = other.id == null ? null : other.id.copy();
        this.loanApplicationId = other.loanApplicationId == null ? null : other.loanApplicationId.copy();
        this.customerId = other.customerId == null ? null : other.customerId.copy();
        this.customerName = other.customerName == null ? null : other.customerName.copy();
        this.nationalId = other.nationalId == null ? null : other.nationalId.copy();
        this.phoneNumber = other.phoneNumber == null ? null : other.phoneNumber.copy();
        this.productId = other.productId == null ? null : other.productId.copy();
        this.productName = other.productName == null ? null : other.productName.copy();
        this.productCode = other.productCode == null ? null : other.productCode.copy();
        this.principalAmount = other.principalAmount == null ? null : other.principalAmount.copy();
        this.disbursementAmount = other.disbursementAmount == null ? null : other.disbursementAmount.copy();
        this.disbursementDate = other.disbursementDate == null ? null : other.disbursementDate.copy();
        this.tenure = other.tenure == null ? null : other.tenure.copy();
        this.installmentFrequency = other.installmentFrequency == null ? null : other.installmentFrequency.copy();
        this.maturityDate = other.maturityDate == null ? null : other.maturityDate.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.loanReference = other.loanReference == null ? null : other.loanReference.copy();
        this.penaltyAmount = other.penaltyAmount == null ? null : other.penaltyAmount.copy();
        this.dueDate = other.dueDate == null ? null : other.dueDate.copy();
        this.daysInArrears = other.daysInArrears == null ? null : other.daysInArrears.copy();
        this.distinct = other.distinct;
    }

    public LongFilter getId() { return id; }
    public void setId(LongFilter id) { this.id = id; }

    public LongFilter getLoanApplicationId() { return loanApplicationId; }
    public void setLoanApplicationId(LongFilter loanApplicationId) { this.loanApplicationId = loanApplicationId; }

    public LongFilter getCustomerId() { return customerId; }
    public void setCustomerId(LongFilter customerId) { this.customerId = customerId; }

    public StringFilter getCustomerName() { return customerName; }
    public void setCustomerName(StringFilter customerName) { this.customerName = customerName; }

    public StringFilter getNationalId() { return nationalId; }
    public void setNationalId(StringFilter nationalId) { this.nationalId = nationalId; }

    public StringFilter getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(StringFilter phoneNumber) { this.phoneNumber = phoneNumber; }

    public LongFilter getProductId() { return productId; }
    public void setProductId(LongFilter productId) { this.productId = productId; }

    public StringFilter getProductName() { return productName; }
    public void setProductName(StringFilter productName) { this.productName = productName; }

    public StringFilter getProductCode() { return productCode; }
    public void setProductCode(StringFilter productCode) { this.productCode = productCode; }

    public BigDecimalFilter getPrincipalAmount() { return principalAmount; }
    public void setPrincipalAmount(BigDecimalFilter principalAmount) { this.principalAmount = principalAmount; }

    public BigDecimalFilter getDisbursementAmount() { return disbursementAmount; }
    public void setDisbursementAmount(BigDecimalFilter disbursementAmount) { this.disbursementAmount = disbursementAmount; }

    public InstantFilter getDisbursementDate() { return disbursementDate; }
    public void setDisbursementDate(InstantFilter disbursementDate) { this.disbursementDate = disbursementDate; }

    public StringFilter getTenure() { return tenure; }
    public void setTenure(StringFilter tenure) { this.tenure = tenure; }

    public StringFilter getInstallmentFrequency() { return installmentFrequency; }
    public void setInstallmentFrequency(StringFilter installmentFrequency) { this.installmentFrequency = installmentFrequency; }

    public StringFilter getMaturityDate() { return maturityDate; }
    public void setMaturityDate(StringFilter maturityDate) { this.maturityDate = maturityDate; }

    public StringFilter getStatus() { return status; }
    public void setStatus(StringFilter status) { this.status = status; }

    public StringFilter getLoanReference() { return loanReference; }
    public void setLoanReference(StringFilter loanReference) { this.loanReference = loanReference; }

    public BigDecimalFilter getPenaltyAmount() { return penaltyAmount; }
    public void setPenaltyAmount(BigDecimalFilter penaltyAmount) { this.penaltyAmount = penaltyAmount; }

    public Boolean getDistinct() { return distinct; }
    public void setDistinct(Boolean distinct) { this.distinct = distinct; }

    public InstantFilter getDueDate() { return dueDate; }
    public void setDueDate(InstantFilter dueDate) { this.dueDate = dueDate; }

    public IntegerFilter getDaysInArrears() { return daysInArrears; }
    public void setDaysInArrears(IntegerFilter daysInArrears) { this.daysInArrears = daysInArrears; }

    @Override
    public LoanContractCriteria copy() {
        return new LoanContractCriteria(this);
    }
}
