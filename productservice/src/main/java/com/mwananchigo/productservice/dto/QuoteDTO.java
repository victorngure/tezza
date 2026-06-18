package com.mwananchigo.productservice.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QuoteDTO {
    private String productName;

    private String productCode;

    private BigDecimal amountRequested;

    private BigDecimal amountToReceive;

    private BigDecimal repaymentAmount;

    private BigDecimal monthlyRepaymentAmount;

    private BigDecimal interestRate;

    private BigDecimal interestAmount;

    private BigDecimal processingFee;

    private Integer tenure;

    private String repaymentFrequency;

    private List<QuoteCharges> charges;

    public QuoteDTO() {
    }

    public QuoteDTO(BigDecimal amountRequested, BigDecimal amountToReceive, Integer tenure,
                    String repaymentFrequency, List<QuoteCharges> charges, BigDecimal monthlyRepaymentAmount,
                    BigDecimal interestRate, BigDecimal interestAmount) {
        this.amountRequested = amountRequested;
        this.amountToReceive = amountToReceive;
        this.tenure = tenure;
        this.repaymentFrequency = repaymentFrequency;
        this.charges = charges;
        this.monthlyRepaymentAmount = monthlyRepaymentAmount;
        this.interestRate = interestRate;
        this.interestAmount = interestAmount;
    }

    public BigDecimal getAmountRequested() {
        return amountRequested;
    }
    public void setAmountRequested(BigDecimal amountRequested) {
        this.amountRequested = amountRequested;
    }

    public BigDecimal getAmountToReceive() {
        return amountToReceive;
    }
    public void setAmountToReceive(BigDecimal amountToReceive) {
        this.amountToReceive = amountToReceive;
    }

    public BigDecimal getRepaymentAmount() {
        return repaymentAmount;
    }
    public void setRepaymentAmount(BigDecimal repaymentAmount) {
        this.repaymentAmount = repaymentAmount;
    }

    public Integer getTenure() {
        return tenure;
    }
    public void setTenure(Integer tenure) {
        this.tenure = tenure;
    }

    public String getRepaymentFrequency() {
        return repaymentFrequency;
    }
    public void setRepaymentFrequency(String repaymentFrequency) {
        this.repaymentFrequency = repaymentFrequency;
    }

    public List<QuoteCharges> getCharges() {
        return charges;
    }
    public void setCharges(List<QuoteCharges> charges) {
        this.charges = charges;
    }

    public String getProductName() {
        return productName;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductCode() {
        return productCode;
    }
    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public BigDecimal getMonthlyRepaymentAmount() { return monthlyRepaymentAmount; }
    public void setMonthlyRepaymentAmount(BigDecimal monthlyRepaymentAmount) { this.monthlyRepaymentAmount = monthlyRepaymentAmount; }

    public BigDecimal getInterestRate() { return interestRate; }
    public void setInterestRate(BigDecimal interestRate) { this.interestRate = interestRate; }

    public BigDecimal getInterestAmount() { return interestAmount; }
    public void setInterestAmount(BigDecimal interestAmount) { this.interestAmount = interestAmount; }

    public BigDecimal getProcessingFee() { return processingFee; }
    public void setProcessingFee(BigDecimal processingFee) { this.processingFee = processingFee; }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class QuoteCharges {
        private String chargeName;

        private BigDecimal chargeAmount;

        private String chargeType;

        private String chargeValue;

        public QuoteCharges() {
        }

        public QuoteCharges(String chargeName, BigDecimal chargeAmount, String chargeType, String chargeValue) {
            this.chargeName = chargeName;
            this.chargeAmount = chargeAmount;
            this.chargeType = chargeType;
            this.chargeValue = chargeValue;
        }

        public String getChargeName() {
            return chargeName;
        }

        public void setChargeName(String chargeName) {
            this.chargeName = chargeName;
        }

        public BigDecimal getChargeAmount() {
            return chargeAmount;
        }

        public void setChargeAmount(BigDecimal chargeAmount) {
            this.chargeAmount = chargeAmount;
        }

        public String getChargeType() {
            return chargeType;
        }

        public void setChargeType(String chargeType) {
            this.chargeType = chargeType;
        }

        public String getChargeValue() {
            return chargeValue;
        }

        public void setChargeValue(String chargeValue) {
            this.chargeValue = chargeValue;
        }
    }
}
