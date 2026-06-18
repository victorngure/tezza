package com.tezza.gatewayservice.saga.loanservice.dto;

import com.tezza.gatewayservice.shared.generic.GenericDTO;

import java.math.BigDecimal;
import java.util.Date;

public class LoanBookingRequestDTO extends GenericDTO {
    private Long id;
    private String memberNumber;
    private BigDecimal amount;
    private String productType;
    private Long loanApplicationId;
    private String loanApplicationReference;
    private String requestPayload;
    private String responsePayload;
    private String status;

    public LoanBookingRequestDTO() {
    }

    public LoanBookingRequestDTO(
            Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
            Long id, String memberNumber, BigDecimal amount, String productType,
            Long loanApplicationId, String loanApplicationReference,
            String requestPayload, String responsePayload, String status) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.memberNumber = memberNumber;
        this.amount = amount;
        this.productType = productType;
        this.loanApplicationId = loanApplicationId;
        this.loanApplicationReference = loanApplicationReference;
        this.requestPayload = requestPayload;
        this.responsePayload = responsePayload;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMemberNumber() {
        return memberNumber;
    }

    public void setMemberNumber(String memberNumber) {
        this.memberNumber = memberNumber;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public Long getLoanApplicationId() {
        return loanApplicationId;
    }

    public void setLoanApplicationId(Long loanApplicationId) {
        this.loanApplicationId = loanApplicationId;
    }

    public String getLoanApplicationReference() {
        return loanApplicationReference;
    }

    public void setLoanApplicationReference(String loanApplicationReference) {
        this.loanApplicationReference = loanApplicationReference;
    }

    public String getRequestPayload() {
        return requestPayload;
    }

    public void setRequestPayload(String requestPayload) {
        this.requestPayload = requestPayload;
    }

    public String getResponsePayload() {
        return responsePayload;
    }

    public void setResponsePayload(String responsePayload) {
        this.responsePayload = responsePayload;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "LoanBookingRequestDTO{" +
                "id=" + id +
                ", memberNumber='" + memberNumber + '\'' +
                ", amount=" + amount +
                ", productType='" + productType + '\'' +
                ", loanApplicationId=" + loanApplicationId +
                ", loanApplicationReference='" + loanApplicationReference + '\'' +
                ", requestPayload='" + requestPayload + '\'' +
                ", responsePayload='" + responsePayload + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}

