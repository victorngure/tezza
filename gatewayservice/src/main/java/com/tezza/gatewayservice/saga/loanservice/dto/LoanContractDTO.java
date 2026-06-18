package com.tezza.gatewayservice.saga.loanservice.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tezza.gatewayservice.shared.generic.GenericDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

public class LoanContractDTO extends GenericDTO {
    private Long id;
    private Long loanApplicationId;

    private Long customerId;
    private String customerName;
    private String nationalId;
    private String phoneNumber;

    private Long productId;
    private String productName;
    private String productCode;

    private BigDecimal principalAmount;
    private BigDecimal disbursementAmount;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm")
    private Date disbursementDate;

    private String tenure;
    private String installmentFrequency;
    private String maturityDate;
    private String status;

    private String loanReference;

    private BigDecimal outstandingPrincipal;
    private BigDecimal outstandingInterest;
    private BigDecimal totalOutstandingBalance;
    private BigDecimal amountDue;
    private BigDecimal amountPaid;
    private BigDecimal penaltyAmount;

    private Boolean canTopup;
    private BigDecimal eligibleTopupAmount;
    private BigDecimal maxLoanLimit;

    private BigDecimal loanAmount;

    private LocalDate dueDate;
    private Integer daysInArrears;

    public LoanContractDTO() {}

    public LoanContractDTO(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                           Long id, Long loanApplicationId, Long customerId, String customerName,
                           String nationalId, String phoneNumber, Long productId, String productName, String productCode,
                           BigDecimal principalAmount, BigDecimal disbursementAmount, Date disbursementDate,
                           String tenure, String installmentFrequency, String maturityDate, String status,
                           String loanReference, BigDecimal outstandingPrincipal, BigDecimal outstandingInterest,
                           BigDecimal totalOutstandingBalance, BigDecimal amountDue, BigDecimal amountPaid,
                           BigDecimal penaltyAmount,
                           Boolean canTopup, BigDecimal eligibleTopupAmount, BigDecimal maxLoanLimit,
                           BigDecimal loanAmount, LocalDate dueDate, Integer daysInArrears) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.loanApplicationId = loanApplicationId;
        this.customerId = customerId;
        this.customerName = customerName;
        this.nationalId = nationalId;
        this.phoneNumber = phoneNumber;
        this.productId = productId;
        this.productName = productName;
        this.productCode = productCode;
        this.principalAmount = principalAmount;
        this.disbursementAmount = disbursementAmount;
        this.disbursementDate = disbursementDate;
        this.tenure = tenure;
        this.installmentFrequency = installmentFrequency;
        this.maturityDate = maturityDate;
        this.status = status;
        this.loanReference = loanReference;
        this.outstandingPrincipal = outstandingPrincipal;
        this.outstandingInterest = outstandingInterest;
        this.totalOutstandingBalance = totalOutstandingBalance;
        this.amountDue = amountDue;
        this.amountPaid = amountPaid;
        this.penaltyAmount = penaltyAmount;
        this.eligibleTopupAmount = eligibleTopupAmount;
        this.canTopup = canTopup;
        this.maxLoanLimit = maxLoanLimit;
        this.loanAmount = loanAmount;
        this.dueDate = dueDate;
        this.daysInArrears = daysInArrears;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getLoanApplicationId() { return loanApplicationId; }
    public void setLoanApplicationId(Long loanApplicationId) { this.loanApplicationId = loanApplicationId; }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getNationalId() { return nationalId; }
    public void setNationalId(String nationalId) { this.nationalId = nationalId; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getProductCode() { return productCode; }
    public void setProductCode(String productCode) { this.productCode = productCode; }

    public BigDecimal getPrincipalAmount() { return principalAmount; }
    public void setPrincipalAmount(BigDecimal principalAmount) { this.principalAmount = principalAmount; }

    public BigDecimal getDisbursementAmount() { return disbursementAmount; }
    public void setDisbursementAmount(BigDecimal disbursementAmount) { this.disbursementAmount = disbursementAmount; }

    public Date getDisbursementDate() { return disbursementDate; }
    public void setDisbursementDate(Date disbursementDate) { this.disbursementDate = disbursementDate; }

    public String getTenure() { return tenure; }
    public void setTenure(String tenure) { this.tenure = tenure; }

    public String getInstallmentFrequency() { return installmentFrequency; }
    public void setInstallmentFrequency(String installmentFrequency) { this.installmentFrequency = installmentFrequency; }

    public String getMaturityDate() { return maturityDate; }
    public void setMaturityDate(String maturityDate) { this.maturityDate = maturityDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getLoanReference() { return loanReference; }
    public void setLoanReference(String loanReference) { this.loanReference = loanReference; }

    public BigDecimal getOutstandingPrincipal() { return outstandingPrincipal; }
    public void setOutstandingPrincipal(BigDecimal outstandingPrincipal) { this.outstandingPrincipal = outstandingPrincipal; }

    public BigDecimal getOutstandingInterest() { return outstandingInterest; }
    public void setOutstandingInterest(BigDecimal outstandingInterest) { this.outstandingInterest = outstandingInterest; }

    public BigDecimal getTotalOutstandingBalance() { return totalOutstandingBalance; }
    public void setTotalOutstandingBalance(BigDecimal totalOutstandingBalance) { this.totalOutstandingBalance = totalOutstandingBalance; }

    public BigDecimal getAmountDue() { return amountDue; }
    public void setAmountDue(BigDecimal amountDue) { this.amountDue = amountDue; }

    public BigDecimal getAmountPaid() { return amountPaid; }
    public void setAmountPaid(BigDecimal amountPaid) { this.amountPaid = amountPaid; }
    public BigDecimal getPenaltyAmount() { return penaltyAmount; }
    public void setPenaltyAmount(BigDecimal penaltyAmount) { this.penaltyAmount = penaltyAmount; }

    public Boolean getCanTopup() { return canTopup; }
    public void setCanTopup(Boolean canTopup) { this.canTopup = canTopup; }

    public BigDecimal getEligibleTopupAmount() { return eligibleTopupAmount; }
    public void setEligibleTopupAmount(BigDecimal eligibleTopupAmount) { this.eligibleTopupAmount = eligibleTopupAmount; }

    public BigDecimal getMaxLoanLimit() { return maxLoanLimit; }
    public void setMaxLoanLimit(BigDecimal maxLoanLimit) { this.maxLoanLimit = maxLoanLimit; }

    public BigDecimal getLoanAmount() { return loanAmount; }
    public void setLoanAmount(BigDecimal loanAmount) { this.loanAmount = loanAmount; }

    public Integer getDaysInArrears() { return daysInArrears; }
    public void setDaysInArrears(Integer daysInArrears) { this.daysInArrears = daysInArrears; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    @Override
    public String toString() {
        return "LoanContractDTO{" +
                "id=" + id +
                ", loanApplicationId=" + loanApplicationId +
                ", customerId=" + customerId +
                ", customerName='" + customerName + '\'' +
                ", nationalId='" + nationalId + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", productId=" + productId +
                ", productName='" + productName + '\'' +
                ", productCode='" + productCode + '\'' +
                ", principalAmount=" + principalAmount +
                ", disbursementAmount=" + disbursementAmount +
                ", disbursementDate=" + disbursementDate +
                ", tenure='" + tenure + '\'' +
                ", installmentFrequency='" + installmentFrequency + '\'' +
                ", maturityDate='" + maturityDate + '\'' +
                ", status='" + status + '\'' +
                ", loanReference='" + loanReference + '\'' +
                ", outstandingPrincipal=" + outstandingPrincipal +
                ", outstandingInterest=" + outstandingInterest +
                ", totalOutstandingBalance=" + totalOutstandingBalance +
                ", amountDue=" + amountDue +
                ", amountPaid=" + amountPaid +
                ", penaltyAmount=" + penaltyAmount +
                ", canTopup=" + canTopup +
                ", eligibleTopupAmount=" + eligibleTopupAmount +
                ", maxLoanLimit=" + maxLoanLimit +
                ", loanAmount=" + loanAmount +
                ", dueDate=" + dueDate +
                ", daysInArrears=" + daysInArrears +
                '}';
    }
}
