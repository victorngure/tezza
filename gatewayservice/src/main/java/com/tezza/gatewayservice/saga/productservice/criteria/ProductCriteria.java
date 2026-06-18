package com.tezza.gatewayservice.saga.productservice.criteria;

import com.tezza.gatewayservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.BigDecimalFilter;
import tech.jhipster.service.filter.IntegerFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class ProductCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private StringFilter productCode;
    private StringFilter productName;
    private StringFilter productType;
    private IntegerFilter installments;
    private BigDecimalFilter minimumAmount;
    private BigDecimalFilter maximumAmount;
    private BigDecimalFilter interestRate;
    private StringFilter externalStatus;
    private IntegerFilter minimumTenure;
    private IntegerFilter maximumTenure;
    private StringFilter repaymentFrequency;
    private StringFilter interestCalculationMethod;
    private BigDecimalFilter penaltyRate;
    private Boolean distinct;

    public ProductCriteria() {}

    public ProductCriteria(ProductCriteria other) {
        super(other);

        if (other == null) {
            return;
        }

        this.id = other.id == null ? null : other.id.copy();
        this.productCode = other.productCode == null ? null : other.productCode.copy();
        this.productName = other.productName == null ? null : other.productName.copy();
        this.productType = other.productType == null ? null : other.productType.copy();
        this.installments = other.installments == null ? null : other.installments.copy();
        this.minimumAmount = other.minimumAmount == null ? null : other.minimumAmount.copy();
        this.maximumAmount = other.maximumAmount == null ? null : other.maximumAmount.copy();
        this.interestRate = other.interestRate == null ? null : other.interestRate.copy();
        this.externalStatus = other.externalStatus == null ? null : other.externalStatus.copy();
        this.minimumTenure = other.minimumTenure == null ? null : other.minimumTenure.copy();
        this.maximumTenure = other.maximumTenure == null ? null : other.maximumTenure.copy();
        this.repaymentFrequency = other.repaymentFrequency == null ? null : other.repaymentFrequency.copy();
        this.interestCalculationMethod = other.interestCalculationMethod == null ? null : other.interestCalculationMethod.copy();
        this.penaltyRate = other.penaltyRate == null ? null : other.penaltyRate.copy();
        this.distinct = other.distinct;
    }

    @Override
    public ProductCriteria copy() {
        return new ProductCriteria(this);
    }

    // Getters and setters for all fields

    public LongFilter getId() { return id; }
    public void setId(LongFilter id) { this.id = id; }

    public StringFilter getProductCode() { return productCode; }
    public void setProductCode(StringFilter productCode) { this.productCode = productCode; }

    public StringFilter getProductName() { return productName; }
    public void setProductName(StringFilter productName) { this.productName = productName; }

    public IntegerFilter getInstallments() { return installments; }
    public void setInstallments(IntegerFilter installments) { this.installments = installments; }

    public BigDecimalFilter getMinimumAmount() { return minimumAmount; }
    public void setMinimumAmount(BigDecimalFilter minimumAmount) { this.minimumAmount = minimumAmount; }

    public BigDecimalFilter getMaximumAmount() { return maximumAmount; }
    public void setMaximumAmount(BigDecimalFilter maximumAmount) { this.maximumAmount = maximumAmount; }

    public BigDecimalFilter getInterestRate() { return interestRate; }
    public void setInterestRate(BigDecimalFilter interestRate) { this.interestRate = interestRate; }

    public StringFilter getExternalStatus() { return externalStatus; }
    public void setExternalStatus(StringFilter externalStatus) { this.externalStatus = externalStatus; }

    public IntegerFilter getMinimumTenure() { return minimumTenure; }
    public void setMinimumTenure(IntegerFilter minimumTenure) { this.minimumTenure = minimumTenure; }

    public IntegerFilter getMaximumTenure() { return maximumTenure; }
    public void setMaximumTenure(IntegerFilter maximumTenure) { this.maximumTenure = maximumTenure; }

    public StringFilter getRepaymentFrequency() { return repaymentFrequency; }
    public void setRepaymentFrequency(StringFilter repaymentFrequency) { this.repaymentFrequency = repaymentFrequency; }

    public StringFilter getInterestCalculationMethod() { return interestCalculationMethod; }
    public void setInterestCalculationMethod(StringFilter interestCalculationMethod) { this.interestCalculationMethod = interestCalculationMethod; }

    public BigDecimalFilter getPenaltyRate() { return penaltyRate; }
    public void setPenaltyRate(BigDecimalFilter penaltyRate) { this.penaltyRate = penaltyRate; }

    public StringFilter getProductType() { return productType; }
    public void setProductType(StringFilter productType) { this.productType = productType; }

    public Boolean getDistinct() { return distinct; }
    public void setDistinct(Boolean distinct) { this.distinct = distinct; }
}
