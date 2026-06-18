package com.mwananchigo.dispatcher.criteria;

import com.mwananchigo.dispatcher.shared.generic.GenericCriteria;
import tech.jhipster.service.filter.BigDecimalFilter;
import tech.jhipster.service.filter.BooleanFilter;
import tech.jhipster.service.filter.InstantFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;
import tech.jhipster.service.Criteria;

import java.io.Serializable;

public class B2CTransactionCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private StringFilter businessReferenceNumber;
    private StringFilter originatorConversationId;
    private StringFilter conversationId;
    private BigDecimalFilter amount;
    private StringFilter paybillNumber;
    private StringFilter msisdn;
    private StringFilter commandId;
    private StringFilter remarks;
    private StringFilter status;
    private StringFilter statusDescription;
    private StringFilter transactionId;
    private StringFilter receiverName;
    private InstantFilter transactionCompletedAt;
    private BooleanFilter callbackReceived;
    private BooleanFilter dynamicsNotified;
    private Boolean distinct;

    public B2CTransactionCriteria() {}

    public B2CTransactionCriteria(B2CTransactionCriteria other) {
        super(other);

        if (other == null) return;
        this.id = other.id == null ? null : other.id.copy();
        this.businessReferenceNumber = other.businessReferenceNumber == null ? null : other.businessReferenceNumber.copy();
        this.originatorConversationId = other.originatorConversationId == null ? null : other.originatorConversationId.copy();
        this.conversationId = other.conversationId == null ? null : other.conversationId.copy();
        this.amount = other.amount == null ? null : other.amount.copy();
        this.paybillNumber = other.paybillNumber == null ? null : other.paybillNumber.copy();
        this.msisdn = other.msisdn == null ? null : other.msisdn.copy();
        this.commandId = other.commandId == null ? null : other.commandId.copy();
        this.remarks = other.remarks == null ? null : other.remarks.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.statusDescription = other.statusDescription == null ? null : other.statusDescription.copy();
        this.transactionId = other.transactionId == null ? null : other.transactionId.copy();
        this.receiverName = other.receiverName == null ? null : other.receiverName.copy();
        this.transactionCompletedAt = other.transactionCompletedAt == null ? null : other.transactionCompletedAt.copy();
        this.callbackReceived = other.callbackReceived == null ? null : other.callbackReceived.copy();
        this.dynamicsNotified = other.dynamicsNotified == null ? null : other.dynamicsNotified.copy();
        this.distinct = other.distinct;
    }

    public B2CTransactionCriteria copy() { return new B2CTransactionCriteria(this); }

    public LongFilter getId() { return id; }
    public void setId(LongFilter id) { this.id = id; }
    public StringFilter getBusinessReferenceNumber() { return businessReferenceNumber; }
    public void setBusinessReferenceNumber(StringFilter businessReferenceNumber) { this.businessReferenceNumber = businessReferenceNumber; }
    public StringFilter getOriginatorConversationId() { return originatorConversationId; }
    public void setOriginatorConversationId(StringFilter originatorConversationId) { this.originatorConversationId = originatorConversationId; }
    public StringFilter getConversationId() { return conversationId; }
    public void setConversationId(StringFilter conversationId) { this.conversationId = conversationId; }
    public BigDecimalFilter getAmount() { return amount; }
    public void setAmount(BigDecimalFilter amount) { this.amount = amount; }
    public StringFilter getPaybillNumber() { return paybillNumber; }
    public void setPaybillNumber(StringFilter paybillNumber) { this.paybillNumber = paybillNumber; }
    public StringFilter getMsisdn() { return msisdn; }
    public void setMsisdn(StringFilter msisdn) { this.msisdn = msisdn; }
    public StringFilter getCommandId() { return commandId; }
    public void setCommandId(StringFilter commandId) { this.commandId = commandId; }
    public StringFilter getRemarks() { return remarks; }
    public void setRemarks(StringFilter remarks) { this.remarks = remarks; }
    public StringFilter getStatus() { return status; }
    public void setStatus(StringFilter status) { this.status = status; }
    public StringFilter getStatusDescription() { return statusDescription; }
    public void setStatusDescription(StringFilter statusDescription) { this.statusDescription = statusDescription; }
    public StringFilter getTransactionId() { return transactionId; }
    public void setTransactionId(StringFilter transactionId) { this.transactionId = transactionId; }
    public StringFilter getReceiverName() { return receiverName; }
    public void setReceiverName(StringFilter receiverName) { this.receiverName = receiverName; }
    public InstantFilter getTransactionCompletedAt() { return transactionCompletedAt; }
    public void setTransactionCompletedAt(InstantFilter transactionCompletedAt) { this.transactionCompletedAt = transactionCompletedAt; }
    public BooleanFilter getCallbackReceived() { return callbackReceived; }
    public void setCallbackReceived(BooleanFilter callbackReceived) { this.callbackReceived = callbackReceived; }
    public BooleanFilter getDynamicsNotified() { return dynamicsNotified; }
    public void setDynamicsNotified(BooleanFilter dynamicsNotified) { this.dynamicsNotified = dynamicsNotified; }
    public Boolean getDistinct() { return distinct; }
    public void setDistinct(Boolean distinct) { this.distinct = distinct; }
}