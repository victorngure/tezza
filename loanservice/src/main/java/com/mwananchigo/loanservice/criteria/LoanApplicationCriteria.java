package com.mwananchigo.loanservice.criteria;

import java.io.Serializable;
import com.mwananchigo.loanservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

@ParameterObject
public class LoanApplicationCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private LongFilter customerId;
    private StringFilter customerName;
    private StringFilter nationalId;
    private LongFilter productId;
    private StringFilter productName;
    private StringFilter productCode;
    private BigDecimalFilter amount;
    private IntegerFilter loanTerm;
    private StringFilter repaymentFrequency;
    private StringFilter status;
    private StringFilter remarks;
    private StringFilter loanApplicationReference;
    private IntegerFilter statusCheckAttempts;
    private StringFilter phoneNumber;
    private LocalDateFilter loanApplicationDate;
    private StringFilter loanApplicationType;
    private Boolean distinct;

    public LoanApplicationCriteria() {}

    public LoanApplicationCriteria(LoanApplicationCriteria other) {
        super(other);
        if (other == null) return;
        this.id = other.id == null ? null : other.id.copy();
        this.customerId = other.customerId == null ? null : other.customerId.copy();
        this.customerName = other.customerName == null ? null : other.customerName.copy();
        this.nationalId = other.nationalId == null ? null : other.nationalId.copy();
        this.productId = other.productId == null ? null : other.productId.copy();
        this.productName = other.productName == null ? null : other.productName.copy();
        this.productCode = other.productCode == null ? null : other.productCode.copy();
        this.amount = other.amount == null ? null : other.amount.copy();
        this.loanTerm = other.loanTerm == null ? null : other.loanTerm.copy();
        this.repaymentFrequency = other.repaymentFrequency == null ? null : other.repaymentFrequency.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.remarks = other.remarks == null ? null : other.remarks.copy();
        this.loanApplicationReference = other.loanApplicationReference == null ? null : other.loanApplicationReference.copy();
        this.statusCheckAttempts = other.statusCheckAttempts == null ? null : other.statusCheckAttempts.copy();
        this.phoneNumber = other.phoneNumber == null ? null : other.phoneNumber.copy();
        this.loanApplicationDate = other.loanApplicationDate == null ? null : other.loanApplicationDate.copy();
        this.loanApplicationType = other.loanApplicationType == null ? null : other.loanApplicationType;
        this.distinct = other.distinct;
    }

    // Getters and setters for all fields

    public LongFilter getId() { return id; }
    public void setId(LongFilter id) { this.id = id; }

    public LongFilter getCustomerId() { return customerId; }
    public void setCustomerId(LongFilter customerId) { this.customerId = customerId; }

    public StringFilter getCustomerName() { return customerName; }
    public void setCustomerName(StringFilter customerName) { this.customerName = customerName; }

    public StringFilter getNationalId() { return nationalId; }
    public void setNationalId(StringFilter nationalId) { this.nationalId = nationalId; }

    public LongFilter getProductId() { return productId; }
    public void setProductId(LongFilter productId) { this.productId = productId; }

    public StringFilter getProductName() { return productName; }
    public void setProductName(StringFilter productName) { this.productName = productName; }

    public StringFilter getProductCode() { return productCode; }
    public void setProductCode(StringFilter productCode) { this.productCode = productCode; }

    public BigDecimalFilter getAmount() { return amount; }
    public void setAmount(BigDecimalFilter amount) { this.amount = amount; }

    public IntegerFilter getLoanTerm() { return loanTerm; }
    public void setLoanTerm(IntegerFilter loanTerm) { this.loanTerm = loanTerm; }

    public StringFilter getRepaymentFrequency() { return repaymentFrequency; }
    public void setRepaymentFrequency(StringFilter repaymentFrequency) { this.repaymentFrequency = repaymentFrequency; }

    public StringFilter getStatus() { return status; }
    public void setStatus(StringFilter status) { this.status = status; }

    public StringFilter getRemarks() { return remarks; }
    public void setRemarks(StringFilter remarks) { this.remarks = remarks; }

    public StringFilter getLoanApplicationReference() { return loanApplicationReference; }
    public void setLoanApplicationReference(StringFilter loanApplicationReference) { this.loanApplicationReference = loanApplicationReference; }

    public IntegerFilter getStatusCheckAttempts() { return statusCheckAttempts; }
    public void setStatusCheckAttempts(IntegerFilter statusCheckAttempts) { this.statusCheckAttempts = statusCheckAttempts; }

    public Boolean getDistinct() { return distinct; }

    public void setDistinct(Boolean distinct) { this.distinct = distinct; }

    public StringFilter getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(StringFilter phoneNumber) { this.phoneNumber = phoneNumber; }

    public LocalDateFilter getLoanApplicationDate() { return loanApplicationDate; }
    public void setLoanApplicationDate(LocalDateFilter loanApplicationDate) { this.loanApplicationDate = loanApplicationDate; }

    public StringFilter getLoanApplicationType() { return loanApplicationType; }
    public void setLoanApplicationType(StringFilter loanApplicationType) { this.loanApplicationType = loanApplicationType; }

    @Override
    public LoanApplicationCriteria copy() {
        return new LoanApplicationCriteria(this);
    }
}