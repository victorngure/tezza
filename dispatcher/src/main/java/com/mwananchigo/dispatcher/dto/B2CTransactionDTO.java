package com.mwananchigo.dispatcher.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.mwananchigo.dispatcher.shared.generic.GenericDTO;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class B2CTransactionDTO extends GenericDTO {
    private Long id;

    private String businessReferenceNumber;

    private String originatorConversationId;

    private String conversationId;

    @NotNull
    public BigDecimal amount;

    public String paybillNumber;

    @NotEmpty
    public String msisdn;

    public String commandId;

    public String remarks;

    public String status;

    public String statusDescription;

    public String transactionId;

    public String receiverName;

    public Date transactionCompletedAt;

    @JsonIgnore
    private String requestBody;

    @JsonIgnore
    private String responseBody;

    private Boolean callbackReceived;

    private boolean dynamicsNotified;

    @JsonIgnore
    private String callbackBody;

    public  B2CTransactionDTO() {
    }

    public B2CTransactionDTO(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                             Long id, String businessReferenceNumber, String originatorConversationId,
                             String conversationId, BigDecimal amount, String paybillNumber,
                             String msisdn, String commandId, String remarks, String status,
                             String statusDescription, String transactionId, String receiverName,
                             Date transactionCompletedAt, String requestBody, String responseBody,
                             Boolean callbackReceived, Boolean dynamicsNotified, String callbackBody) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.businessReferenceNumber = businessReferenceNumber;
        this.originatorConversationId = originatorConversationId;
        this.conversationId = conversationId;
        this.amount = amount;
        this.paybillNumber = paybillNumber;
        this.msisdn = msisdn;
        this.commandId = commandId;
        this.remarks = remarks;
        this.status = status;
        this.statusDescription = statusDescription;
        this.transactionId = transactionId;
        this.receiverName = receiverName;
        this.transactionCompletedAt = transactionCompletedAt;
        this.requestBody = requestBody;
        this.responseBody = responseBody;
        this.callbackReceived = callbackReceived;
        this.dynamicsNotified = dynamicsNotified;
        this.callbackBody = callbackBody;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBusinessReferenceNumber() {
        return businessReferenceNumber;
    }

    public void setBusinessReferenceNumber(String businessReferenceNumber) {
        this.businessReferenceNumber = businessReferenceNumber;
    }

    public String getOriginatorConversationId() {
        return originatorConversationId;
    }

    public void setOriginatorConversationId(String originatorConversationId) {
        this.originatorConversationId = originatorConversationId;
    }

    public String getConversationId() {
        return conversationId;
    }

    public void setConversationId(String conversationId) {
        this.conversationId = conversationId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getPaybillNumber() {
        return paybillNumber;
    }

    public void setPaybillNumber(String paybillNumber) {
        this.paybillNumber = paybillNumber;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getCommandId() {
        return commandId;
    }

    public void setCommandId(String commandId) {
        this.commandId = commandId;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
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

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public Date getTransactionCompletedAt() {
        return transactionCompletedAt;
    }

    public void setTransactionCompletedAt(Date transactionCompletedAt) {
        this.transactionCompletedAt = transactionCompletedAt;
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

    public Boolean getDynamicsNotified() {
        return dynamicsNotified;
    }

    public void setDynamicsNotified(Boolean dynamicsNotified) {
        this.dynamicsNotified = dynamicsNotified;
    }

    public String getCallbackBody() {
        return callbackBody;
    }

    public void setCallbackBody(String callbackBody) {
        this.callbackBody = callbackBody;
    }

    @Override
    public String toString() {
        return "B2CTransactionDTO{" +
                "id=" + id +
                ", businessReferenceNumber='" + businessReferenceNumber + '\'' +
                ", originatorConversationId='" + originatorConversationId + '\'' +
                ", conversationId='" + conversationId + '\'' +
                ", amount=" + amount +
                ", paybillNumber='" + paybillNumber + '\'' +
                ", msisdn='" + msisdn + '\'' +
                ", commandId='" + commandId + '\'' +
                ", remarks='" + remarks + '\'' +
                ", status='" + status + '\'' +
                ", statusDescription='" + statusDescription + '\'' +
                ", transactionId='" + transactionId + '\'' +
                ", receiverName='" + receiverName + '\'' +
                ", transactionCompletedAt=" + transactionCompletedAt +
                ", requestBody='" + requestBody + '\'' +
                ", responseBody='" + responseBody + '\'' +
                ", callbackReceived=" + callbackReceived +
                ", dynamicsNotified=" + dynamicsNotified +
                ", callbackBody='" + callbackBody + '\'' +
                '}';
    }
}
