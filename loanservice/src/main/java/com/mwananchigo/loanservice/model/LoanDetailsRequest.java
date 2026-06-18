package com.mwananchigo.loanservice.model;

import com.mwananchigo.loanservice.shared.generic.GenericModel;
import jakarta.persistence.*;
import lombok.Builder;

import java.util.Date;

@Entity
@Table(name = "loan_disbursement_status_requests")
public class LoanDetailsRequest extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "loan_disbursement_status_request_seq")
    @SequenceGenerator(
            name = "loan_disbursement_status_request_seq",
            sequenceName = "loan_disbursement_status_request_sequence",
            allocationSize = 1
    )
    private Long id;

    private String loanApplicationReference;

    @ManyToOne(fetch = FetchType.LAZY)
    private LoanApplication loanApplication;

    @ManyToOne(fetch = FetchType.LAZY)
    private LoanContract loanContract;

    @Column(name = "request_payload", columnDefinition = "TEXT")
    private String requestPayload;

    @Column(name = "response_payload", columnDefinition = "TEXT")
    private String responsePayload;

    private String status;

    public LoanDetailsRequest() {
        //
    }

    public LoanDetailsRequest(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                              Long id, String loanApplicationReference, LoanApplication loanApplication,
                              LoanContract loanContract, String requestPayload, String responsePayload,
                              String status) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.loanApplicationReference = loanApplicationReference;
        this.loanApplication = loanApplication;
        this.loanContract = loanContract;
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

    public String getLoanApplicationReference() {
        return loanApplicationReference;
    }

    public void setLoanApplicationReference(String loanApplicationReference) {
        this.loanApplicationReference = loanApplicationReference;
    }

    public LoanApplication getLoanApplication() {
        return loanApplication;
    }

    public void setLoanApplication(LoanApplication loanApplication) {
        this.loanApplication = loanApplication;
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

    public LoanContract getLoanContract() {
        return loanContract;
    }

    public void setLoanContract(LoanContract loanContract) {
        this.loanContract = loanContract;
    }
}
