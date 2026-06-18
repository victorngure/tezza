package com.mwananchigo.dispatcher.model;

import com.mwananchigo.dispatcher.shared.generic.GenericModel;
import jakarta.persistence.*;
import lombok.Builder;

import java.util.Date;

@Entity
@Table(name = "b2c_disbursement_requests")
public class B2CDisbursementRequest extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "b2c_disbursement_request_seq")
    @SequenceGenerator(
            name = "b2c_disbursement_request_seq",
            sequenceName = "b2c_disbursement_request_seq",
            allocationSize = 1
    )
    private Long id;

    private String date;

    @Column(name = "request_payload", columnDefinition = "TEXT")
    private String requestPayload;

    @Column(name = "response_payload", columnDefinition = "TEXT")
    private String responsePayload;

    private String status;

    private Integer loansRetrieved;

    @Column(name = "loan_references_retrieved", columnDefinition = "TEXT")
    private String loanReferencesRetrieved;

    public B2CDisbursementRequest() {
        //
    }

    public B2CDisbursementRequest(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                                  Long id, String date, String requestPayload,
                                  String responsePayload, String status, Integer loansRetrieved,
                                  String loanReferencesRetrieved) {
        this.id = id;
        this.date = date;
        this.requestPayload = requestPayload;
        this.responsePayload = responsePayload;
        this.status = status;
        this.loansRetrieved = loansRetrieved;
        this.loanReferencesRetrieved = loanReferencesRetrieved;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getDate() {
        return date;
    }
    public void setDate(String date) {
        this.date = date;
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

    public Integer getLoansRetrieved() { return loansRetrieved; }
    public void setLoansRetrieved(Integer loansRetrieved) { this.loansRetrieved = loansRetrieved; }

    public String getLoanReferencesRetrieved() { return loanReferencesRetrieved; }
    public void setLoanReferencesRetrieved(String loanReferencesRetrieved) { this.loanReferencesRetrieved = loanReferencesRetrieved; }
}
