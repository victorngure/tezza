package com.tezza.gatewayservice.saga.dispatcher.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.tezza.gatewayservice.shared.generic.GenericDTO;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.Date;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class C2BTransactionDTO extends GenericDTO {
    private Long id;

    @NotNull
    private BigDecimal amount;

    @NotEmpty
    private String msisdn;

    private String businessReferenceNumber;

    private String transactionReference;

    private String paybillNumber;

    private String checkoutRequestID;

    private String merchantRequestID;

    private String transactionId;

    private String status;

    private String statusDescription;

    private String origin;

    private String nationalId;

    private Date transactionCompletedAt;

    public String receiverName;

    @JsonIgnore
    private String requestBody;

    @JsonIgnore
    private String responseBody;

    private Boolean callbackReceived;

    @JsonIgnore
    private String callbackBody;

    private Boolean dynamicsNotified;

    public C2BTransactionDTO() {}

    public C2BTransactionDTO(Long id, BigDecimal amount, String msisdn, String businessReferenceNumber, String transactionReference, String paybillNumber, String checkoutRequestID, String merchantRequestID, String transactionId, String status, String statusDescription, String origin, String nationalId, Date transactionCompletedAt, String receiverName, String requestBody, String responseBody, Boolean callbackReceived, String callbackBody, Boolean dynamicsNotified) {
        this.id = id;
        this.amount = amount;
        this.msisdn = msisdn;
        this.businessReferenceNumber = businessReferenceNumber;
        this.transactionReference = transactionReference;
        this.paybillNumber = paybillNumber;
        this.checkoutRequestID = checkoutRequestID;
        this.merchantRequestID = merchantRequestID;
        this.transactionId = transactionId;
        this.status = status;
        this.statusDescription = statusDescription;
        this.origin = origin;
        this.nationalId = nationalId;
        this.transactionCompletedAt = transactionCompletedAt;
        this.receiverName = receiverName;
        this.requestBody = requestBody;
        this.responseBody = responseBody;
        this.callbackReceived = callbackReceived;
        this.callbackBody = callbackBody;
        this.dynamicsNotified = dynamicsNotified;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getBusinessReferenceNumber() {
        return businessReferenceNumber;
    }

    public void setBusinessReferenceNumber(String businessReferenceNumber) {
        this.businessReferenceNumber = businessReferenceNumber;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
    }

    public String getPaybillNumber() {
        return paybillNumber;
    }

    public void setPaybillNumber(String paybillNumber) {
        this.paybillNumber = paybillNumber;
    }

    public String getCheckoutRequestID() {
        return checkoutRequestID;
    }

    public void setCheckoutRequestID(String checkoutRequestID) {
        this.checkoutRequestID = checkoutRequestID;
    }

    public String getMerchantRequestID() {
        return merchantRequestID;
    }

    public void setMerchantRequestID(String merchantRequestID) {
        this.merchantRequestID = merchantRequestID;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatusDescription() {
        return statusDescription;
    }

    public void setStatusDescription(String statusDescription) {
        this.statusDescription = statusDescription;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public Date getTransactionCompletedAt() {
        return transactionCompletedAt;
    }

    public void setTransactionCompletedAt(Date transactionCompletedAt) {
        this.transactionCompletedAt = transactionCompletedAt;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public String getRequestBody() {
        return requestBody;
    }

    public void setRequestBody(String requestBody) {
        this.requestBody = requestBody;
    }

    public String getResponseBody() {
        return responseBody;
    }

    public void setResponseBody(String responseBody) {
        this.responseBody = responseBody;
    }

    public Boolean getCallbackReceived() {
        return callbackReceived;
    }

    public void setCallbackReceived(Boolean callbackReceived) {
        this.callbackReceived = callbackReceived;
    }

    public String getCallbackBody() {
        return callbackBody;
    }

    public void setCallbackBody(String callbackBody) {
        this.callbackBody = callbackBody;
    }

    public Boolean getDynamicsNotified() {
        return dynamicsNotified;
    }

    public void setDynamicsNotified(Boolean dynamicsNotified) {
        this.dynamicsNotified = dynamicsNotified;
    }

    @Override
    public String toString() {
        return "C2BTransactionDTO{" +
                "id=" + id +
                ", amount=" + amount +
                ", msisdn='" + msisdn + '\'' +
                ", businessReferenceNumber='" + businessReferenceNumber + '\'' +
                ", transactionReference='" + transactionReference + '\'' +
                ", paybillNumber='" + paybillNumber + '\'' +
                ", checkoutRequestID='" + checkoutRequestID + '\'' +
                ", merchantRequestID='" + merchantRequestID + '\'' +
                ", transactionId='" + transactionId + '\'' +
                ", status='" + status + '\'' +
                ", statusDescription='" + statusDescription + '\'' +
                ", origin='" + origin + '\'' +
                ", nationalId='" + nationalId + '\'' +
                ", transactionCompletedAt=" + transactionCompletedAt +
                ", receiverName='" + receiverName + '\'' +
                ", requestBody='" + requestBody + '\'' +
                ", responseBody='" + responseBody + '\'' +
                ", callbackReceived=" + callbackReceived +
                ", callbackBody='" + callbackBody + '\'' +
                ", dynamicsNotified=" + dynamicsNotified +
                '}';
    }
}

