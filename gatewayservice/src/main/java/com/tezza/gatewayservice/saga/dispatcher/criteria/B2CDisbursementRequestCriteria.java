package com.tezza.gatewayservice.saga.dispatcher.criteria;

import com.tezza.gatewayservice.shared.generic.GenericCriteria;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.IntegerFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

public class B2CDisbursementRequestCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private StringFilter date;
    private StringFilter requestPayload;
    private StringFilter responsePayload;
    private StringFilter status;
    private IntegerFilter loansRetrieved;
    private StringFilter loanReferencesRetrieved;
    private Boolean distinct;

    public B2CDisbursementRequestCriteria() {
    }

    public B2CDisbursementRequestCriteria(B2CDisbursementRequestCriteria other) {
        super(other);
        if (other == null) {
            return;
        }
        this.id = other.id == null ? null : other.id.copy();
        this.date = other.date == null ? null : other.date.copy();
        this.requestPayload = other.requestPayload == null ? null : other.requestPayload.copy();
        this.responsePayload = other.responsePayload == null ? null : other.responsePayload.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.loansRetrieved = other.loansRetrieved == null ? null : other.loansRetrieved.copy();
        this.loanReferencesRetrieved = other.loanReferencesRetrieved == null ? null : other.loanReferencesRetrieved.copy();
        this.distinct = other.distinct;
    }

    @Override
    public B2CDisbursementRequestCriteria copy() {
        return new B2CDisbursementRequestCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getDate() {
        return date;
    }

    public void setDate(StringFilter date) {
        this.date = date;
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

    public StringFilter getStatus() {
        return status;
    }

    public void setStatus(StringFilter status) {
        this.status = status;
    }

    public IntegerFilter getLoansRetrieved() {
        return loansRetrieved;
    }

    public void setLoansRetrieved(IntegerFilter loansRetrieved) {
        this.loansRetrieved = loansRetrieved;
    }

    public StringFilter getLoanReferencesRetrieved() {
        return loanReferencesRetrieved;
    }

    public void setLoanReferencesRetrieved(StringFilter loanReferencesRetrieved) {
        this.loanReferencesRetrieved = loanReferencesRetrieved;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }
}
