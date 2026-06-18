package com.mwananchigo.dispatcher.model;

import com.mwananchigo.dispatcher.shared.generic.GenericModel;
import jakarta.persistence.*;
import lombok.Builder;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "b2c_transactions")
public class B2CTransaction extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "b2c_transactions_seq")
    @SequenceGenerator(
            name = "b2c_transactions_seq",
            sequenceName = "b2c_transactions_sequence",
            allocationSize = 1
    )
    private Long id;

    private String originatorConversationId;

    private String businessReferenceNumber;

    private String conversationId;

    public BigDecimal amount;

    public String paybillNumber;

    public String msisdn;

    public String commandId;

    public String remarks;

    public String status;

    public String statusDescription;

    public String transactionId;

    public String receiverName;

    public Date transactionCompletedAt;

    @Column(name = "request_body", columnDefinition = "TEXT")
    private String requestBody;

    @Column(name = "response_body", columnDefinition = "TEXT")
    private String responseBody;

    private Boolean callbackReceived = false;

    private Boolean dynamicsNotified = false;

    @Column(name = "callback_body", columnDefinition = "TEXT")
    private String callbackBody;

    public B2CTransaction() {
        super();
    }

    public B2CTransaction(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                          Long id, String originatorConversationId, String businessReferenceNumber,
                          String conversationId, BigDecimal amount, String paybillNumber,
                          String msisdn, String commandId, String remarks, String status,
                          String statusDescription, String transactionId, String receiverName,
                          Date transactionCompletedAt, String requestBody, String responseBody,
                          Boolean callbackReceived, Boolean dynamicsNotified, String callbackBody) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.originatorConversationId = originatorConversationId;
        this.businessReferenceNumber = businessReferenceNumber;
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
        this.callbackBody = callbackBody;
        this.dynamicsNotified = dynamicsNotified;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOriginatorConversationId() {
        return originatorConversationId;
    }

    public void setOriginatorConversationId(String originatorConversationId) {
        this.originatorConversationId = originatorConversationId;
    }

    public String getBusinessReferenceNumber() {
        return businessReferenceNumber;
    }

    public void setBusinessReferenceNumber(String businessReferenceNumber) {
        this.businessReferenceNumber = businessReferenceNumber;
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
}
