package com.mwananchigo.dispatcher.dto;

import com.mwananchigo.dispatcher.shared.generic.GenericDTO;

import java.util.Date;

public class B2CDisbursementRequestDTO extends GenericDTO {
    private Long id;

    private String date;

    private String requestPayload;

    private String responsePayload;

    private String status;

    private Integer loansRetrieved;

    private String loanReferencesRetrieved;

    public B2CDisbursementRequestDTO() {
        //
    }

    public B2CDisbursementRequestDTO(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                                     Long id, String date, String requestPayload, String responsePayload, String status,
                                     Integer loansRetrieved, String loanReferencesRetrieved) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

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

    public Integer getLoansRetrieved() {
        return loansRetrieved;
    }

    public void setLoansRetrieved(Integer loansRetrieved) {
        this.loansRetrieved = loansRetrieved;
    }

    public String getLoanReferencesRetrieved() {
        return loanReferencesRetrieved;
    }

    public void setLoanReferencesRetrieved(String loanReferencesRetrieved) {
        this.loanReferencesRetrieved = loanReferencesRetrieved;
    }

    @Override
    public String toString() {
        return "B2CDisbursementRequestDTO{" +
                "id=" + id +
                ", date='" + date + '\'' +
                ", requestPayload='" + requestPayload + '\'' +
                ", responsePayload='" + responsePayload + '\'' +
                ", status='" + status + '\'' +
                ", loansRetrieved=" + loansRetrieved +
                ", loanReferencesRetrieved='" + loanReferencesRetrieved + '\'' +
                '}';
    }
}
