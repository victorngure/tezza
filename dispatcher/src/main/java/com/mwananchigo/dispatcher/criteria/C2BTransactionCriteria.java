package com.mwananchigo.dispatcher.criteria;

import com.mwananchigo.dispatcher.shared.generic.GenericCriteria;
import tech.jhipster.service.filter.BigDecimalFilter;
import tech.jhipster.service.filter.BooleanFilter;
import tech.jhipster.service.filter.InstantFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;
import tech.jhipster.service.Criteria;
import java.io.Serializable;

public class C2BTransactionCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private BigDecimalFilter amount;
    private StringFilter msisdn;
    private StringFilter businessReferenceNumber;
    private StringFilter transactionReference;
    private StringFilter paybillNumber;
    private StringFilter checkoutRequestID;
    private StringFilter merchantRequestID;
    private StringFilter transactionId;
    private StringFilter status;
    private StringFilter statusDescription;
    private StringFilter origin;
    private StringFilter nationalId;
    private InstantFilter transactionCompletedAt;
    private StringFilter receiverName;
    private BooleanFilter callbackReceived;
    private BooleanFilter dynamicsNotified;
    private Boolean distinct;

    public C2BTransactionCriteria() {}

    public C2BTransactionCriteria(C2BTransactionCriteria other) {
        super(other);

        if (other == null) return;
        this.id = other.id == null ? null : other.id.copy();
        this.amount = other.amount == null ? null : other.amount.copy();
        this.msisdn = other.msisdn == null ? null : other.msisdn.copy();
        this.businessReferenceNumber = other.businessReferenceNumber == null ? null : other.businessReferenceNumber.copy();
        this.transactionReference = other.transactionReference == null ? null : other.transactionReference.copy();
        this.paybillNumber = other.paybillNumber == null ? null : other.paybillNumber.copy();
        this.checkoutRequestID = other.checkoutRequestID == null ? null : other.checkoutRequestID.copy();
        this.merchantRequestID = other.merchantRequestID == null ? null : other.merchantRequestID.copy();
        this.transactionId = other.transactionId == null ? null : other.transactionId.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.statusDescription = other.statusDescription == null ? null : other.statusDescription.copy();
        this.origin = other.origin == null ? null : other.origin.copy();
        this.nationalId = other.nationalId == null ? null : other.nationalId.copy();
        this.transactionCompletedAt = other.transactionCompletedAt == null ? null : other.transactionCompletedAt.copy();
        this.receiverName = other.receiverName == null ? null : other.receiverName.copy();
        this.callbackReceived = other.callbackReceived == null ? null : other.callbackReceived.copy();
        this.dynamicsNotified = other.dynamicsNotified == null ? null : other.dynamicsNotified.copy();
        this.distinct = other.distinct;
    }

    public C2BTransactionCriteria copy() { return new C2BTransactionCriteria(this); }

    public LongFilter getId() { return id; }
    public void setId(LongFilter id) { this.id = id; }
    public BigDecimalFilter getAmount() { return amount; }
    public void setAmount(BigDecimalFilter amount) { this.amount = amount; }
    public StringFilter getMsisdn() { return msisdn; }
    public void setMsisdn(StringFilter msisdn) { this.msisdn = msisdn; }
    public StringFilter getBusinessReferenceNumber() { return businessReferenceNumber; }
    public void setBusinessReferenceNumber(StringFilter businessReferenceNumber) { this.businessReferenceNumber = businessReferenceNumber; }
    public StringFilter getTransactionReference() { return transactionReference; }
    public void setTransactionReference(StringFilter transactionReference) { this.transactionReference = transactionReference; }
    public StringFilter getPaybillNumber() { return paybillNumber; }
    public void setPaybillNumber(StringFilter paybillNumber) { this.paybillNumber = paybillNumber; }
    public StringFilter getCheckoutRequestID() { return checkoutRequestID; }
    public void setCheckoutRequestID(StringFilter checkoutRequestID) { this.checkoutRequestID = checkoutRequestID; }
    public StringFilter getMerchantRequestID() { return merchantRequestID; }
    public void setMerchantRequestID(StringFilter merchantRequestID) { this.merchantRequestID = merchantRequestID; }
    public StringFilter getTransactionId() { return transactionId; }
    public void setTransactionId(StringFilter transactionId) { this.transactionId = transactionId; }
    public StringFilter getStatus() { return status; }
    public void setStatus(StringFilter status) { this.status = status; }
    public StringFilter getStatusDescription() { return statusDescription; }
    public void setStatusDescription(StringFilter statusDescription) { this.statusDescription = statusDescription; }
    public StringFilter getOrigin() { return origin; }
    public void setOrigin(StringFilter origin) { this.origin = origin; }
    public StringFilter getNationalId() { return nationalId; }
    public void setNationalId(StringFilter nationalId) { this.nationalId = nationalId; }
    public InstantFilter getTransactionCompletedAt() { return transactionCompletedAt; }
    public void setTransactionCompletedAt(InstantFilter transactionCompletedAt) { this.transactionCompletedAt = transactionCompletedAt; }
    public StringFilter getReceiverName() { return receiverName; }
    public void setReceiverName(StringFilter receiverName) { this.receiverName = receiverName; }
    public BooleanFilter getCallbackReceived() { return callbackReceived; }
    public void setCallbackReceived(BooleanFilter callbackReceived) { this.callbackReceived = callbackReceived; }
    public BooleanFilter getDynamicsNotified() { return dynamicsNotified; }
    public void setDynamicsNotified(BooleanFilter dynamicsNotified) { this.dynamicsNotified = dynamicsNotified; }
    public Boolean getDistinct() { return distinct; }
    public void setDistinct(Boolean distinct) { this.distinct = distinct; }
}

