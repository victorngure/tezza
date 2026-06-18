package com.tezza.gatewayservice.saga.productservice.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.tezza.gatewayservice.shared.generic.GenericDTO;

import java.math.BigDecimal;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductDTO extends GenericDTO {
    private Long id;
    private String productCode;
    private String productName;
    public String productType;
    private Integer installments;
    private BigDecimal minimumAmount;
    private BigDecimal maximumAmount;
    private BigDecimal interestRate;
    private String externalStatus;
    private Integer minimumTenure;
    private Integer maximumTenure;
    private String repaymentFrequency;
    private String interestCalculationMethod;
    private BigDecimal penaltyRate;

    public ProductDTO() {
    }

    public ProductDTO(Long id, String productCode, String productName, String productType, Integer installments, BigDecimal minimumAmount, BigDecimal maximumAmount, BigDecimal interestRate, String externalStatus, Integer minimumTenure, Integer maximumTenure, String repaymentFrequency, String interestCalculationMethod, BigDecimal penaltyRate) {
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

    // Getters and setters for all fields

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getProductCode() { return productCode; }
    public void setProductCode(String productCode) { this.productCode = productCode; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public Integer getInstallments() { return installments; }
    public void setInstallments(Integer installments) { this.installments = installments; }

    public BigDecimal getMinimumAmount() { return minimumAmount; }
    public void setMinimumAmount(BigDecimal minimumAmount) { this.minimumAmount = minimumAmount; }

    public BigDecimal getMaximumAmount() { return maximumAmount; }
    public void setMaximumAmount(BigDecimal maximumAmount) { this.maximumAmount = maximumAmount; }

    public BigDecimal getInterestRate() { return interestRate; }
    public void setInterestRate(BigDecimal interestRate) { this.interestRate = interestRate; }

    public String getExternalStatus() { return externalStatus; }
    public void setExternalStatus(String externalStatus) { this.externalStatus = externalStatus; }

    public Integer getMinimumTenure() { return minimumTenure; }
    public void setMinimumTenure(Integer minimumTenure) { this.minimumTenure = minimumTenure; }

    public Integer getMaximumTenure() { return maximumTenure; }
    public void setMaximumTenure(Integer maximumTenure) { this.maximumTenure = maximumTenure; }

    public String getRepaymentFrequency() { return repaymentFrequency; }
    public void setRepaymentFrequency(String repaymentFrequency) { this.repaymentFrequency = repaymentFrequency; }

    public String getInterestCalculationMethod() { return interestCalculationMethod; }
    public void setInterestCalculationMethod(String interestCalculationMethod) { this.interestCalculationMethod = interestCalculationMethod; }

    public BigDecimal getPenaltyRate() { return penaltyRate; }
    public void setPenaltyRate(BigDecimal penaltyRate) { this.penaltyRate = penaltyRate; }

    public String getProductType() { return productType; }
    public void setProductType(String productType) { this.productType = productType; }
}
