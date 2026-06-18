package com.mwananchigo.dispatcher.criteria;

import com.mwananchigo.dispatcher.shared.generic.GenericCriteria;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.BooleanFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

public class AccountBalanceRequestCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private StringFilter accountNumber;
    private StringFilter status;
    private BooleanFilter callbackReceived;
    private StringFilter originatorConversationID;
    private StringFilter conversationID;
    private StringFilter requestPayload;
    private StringFilter responsePayload;
    private StringFilter callbackBody;
    private StringFilter responseDescription;
    private Boolean distinct;

    public AccountBalanceRequestCriteria() {}

    public AccountBalanceRequestCriteria(AccountBalanceRequestCriteria other) {
        super(other);
        if (other == null) {
            return;
        }
        this.id = other.id == null ? null : other.id.copy();
        this.accountNumber = other.accountNumber == null ? null : other.accountNumber.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.callbackReceived = other.callbackReceived == null ? null : other.callbackReceived.copy();
        this.originatorConversationID = other.originatorConversationID == null ? null : other.originatorConversationID.copy();
        this.conversationID = other.conversationID == null ? null : other.conversationID.copy();
        this.requestPayload = other.requestPayload == null ? null : other.requestPayload.copy();
        this.responsePayload = other.responsePayload == null ? null : other.responsePayload.copy();
        this.callbackBody = other.callbackBody == null ? null : other.callbackBody.copy();
        this.responseDescription = other.responseDescription == null ? null : other.responseDescription.copy();
        this.distinct = other.distinct;
    }

    @Override
    public AccountBalanceRequestCriteria copy() {
        return new AccountBalanceRequestCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(StringFilter accountNumber) {
        this.accountNumber = accountNumber;
    }

    public StringFilter getStatus() {
        return status;
    }

    public void setStatus(StringFilter status) {
        this.status = status;
    }

    public BooleanFilter getCallbackReceived() {
        return callbackReceived;
    }

    public void setCallbackReceived(BooleanFilter callbackReceived) {
        this.callbackReceived = callbackReceived;
    }

    public StringFilter getOriginatorConversationID() {
        return originatorConversationID;
    }

    public void setOriginatorConversationID(StringFilter originatorConversationID) {
        this.originatorConversationID = originatorConversationID;
    }

    public StringFilter getConversationID() {
        return conversationID;
    }

    public void setConversationID(StringFilter conversationID) {
        this.conversationID = conversationID;
    }

    public StringFilter getRequestPayload() {
        return requestPayload;
    }

    public void setRequestPayload(StringFilter requestPayload) {
        this.requestPayload = requestPayload;
    }

    public StringFilter getResponsePayload() {
        return responsePayload;
    }

    public void setResponsePayload(StringFilter responsePayload) {
        this.responsePayload = responsePayload;
    }

    public StringFilter getCallbackBody() {
        return callbackBody;
    }

    public void setCallbackBody(StringFilter callbackBody) {
        this.callbackBody = callbackBody;
    }

    public StringFilter getResponseDescription() {
        return responseDescription;
    }

    public void setResponseDescription(StringFilter responseDescription) {
        this.responseDescription = responseDescription;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }
}
