package com.mwananchigo.productservice.model;

import com.mwananchigo.productservice.shared.generic.GenericModel;
import jakarta.persistence.*;
import lombok.Builder;

import java.math.BigDecimal;
import java.math.BigInteger;

@Entity
@Table(name = "products")
@Builder
public class Product extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_seq")
    @SequenceGenerator(
            name = "product_seq",
            sequenceName = "product_sequence",
            allocationSize = 1
    )
    private Long id;

    public String productCode;

    public String productName;

    public String productType;

    public Integer installments;

    public BigDecimal minimumAmount;

    public BigDecimal maximumAmount;

    public BigDecimal interestRate;

    public String externalStatus;

    public Integer minimumTenure;

    public Integer maximumTenure;

    public String repaymentFrequency;

    public String interestCalculationMethod;

    public BigDecimal penaltyRate;

    public Product() {
        //
    }

    public Product(Long id, String productCode, String productName,
                   String productType, Integer installments, BigDecimal minimumAmount,
                   BigDecimal maximumAmount, BigDecimal interestRate, String externalStatus,
                   Integer minimumTenure, Integer maximumTenure, String repaymentFrequency,
                   String interestCalculationMethod, BigDecimal penaltyRate) {
        this.id = id;
        this.productCode = productCode;
        this.productName = productName;
        this.productType = productType;
        this.installments = installments;
        this.minimumAmount = minimumAmount;
        this.maximumAmount = maximumAmount;
        this.interestRate = interestRate;
        this.externalStatus = externalStatus;
        this.minimumTenure = minimumTenure;
        this.maximumTenure = maximumTenure;
        this.repaymentFrequency = repaymentFrequency;
        this.interestCalculationMethod = interestCalculationMethod;
        this.penaltyRate = penaltyRate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getInstallments() {
        return installments;
    }

    public void setInstallments(Integer installments) {
        this.installments = installments;
    }

    public BigDecimal getMinimumAmount() {
        return minimumAmount;
    }

    public void setMinimumAmount(BigDecimal minimumAmount) {
        this.minimumAmount = minimumAmount;
    }

    public BigDecimal getMaximumAmount() {
        return maximumAmount;
    }

    public void setMaximumAmount(BigDecimal maximumAmount) {
        this.maximumAmount = maximumAmount;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }

    public String getExternalStatus() {
        return externalStatus;
    }

    public void setExternalStatus(String externalStatus) {
        this.externalStatus = externalStatus;
    }

    public Integer getMinimumTenure() {
        return minimumTenure;
    }

    public void setMinimumTenure(Integer minimumTenure) {
        this.minimumTenure = minimumTenure;
    }

    public Integer getMaximumTenure() {
        return maximumTenure;
    }

    public void setMaximumTenure(Integer maximumTenure) {
        this.maximumTenure = maximumTenure;
    }

    public String getRepaymentFrequency() {
        return repaymentFrequency;
    }

    public void setRepaymentFrequency(String repaymentFrequency) {
        this.repaymentFrequency = repaymentFrequency;
    }

    public String getInterestCalculationMethod() {
        return interestCalculationMethod;
    }

    public void setInterestCalculationMethod(String interestCalculationMethod) {
        this.interestCalculationMethod = interestCalculationMethod;
    }

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public BigDecimal getPenaltyRate() {
        return penaltyRate;
    }

    public void setPenaltyRate(BigDecimal penaltyRate) {
        this.penaltyRate = penaltyRate;
    }
}
