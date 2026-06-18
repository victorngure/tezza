package com.mwananchigo.loanservice.model;

import com.mwananchigo.loanservice.shared.generic.GenericModel;
import jakarta.persistence.*;
import lombok.Builder;

import java.util.Date;

@Entity
@Table(name = "repayment_schedule_requests")
public class RepaymentScheduleRequest extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "repayment_schedule_request_seq")
    @SequenceGenerator(
            name = "repayment_schedule_request_seq",
            sequenceName = "repayment_schedule_request_sequence",
            allocationSize = 1
    )
    private Long id;

    private String loanApplicationReference;

    @ManyToOne(fetch = FetchType.LAZY)
    private LoanContract loanContract;

    @Column(name = "request_payload", columnDefinition = "TEXT")
    private String requestPayload;

    @Column(name = "response_payload", columnDefinition = "TEXT")
    private String responsePayload;

    private String status;

    public RepaymentScheduleRequest() {
    }

    public RepaymentScheduleRequest(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                                    Long id, String loanApplicationReference, LoanContract loanContract,
                                    String requestPayload, String responsePayload, String status) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.loanApplicationReference = loanApplicationReference;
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

    public LoanContract getLoanContract() {
        return loanContract;
    }

    public void setLoanContract(LoanContract loanContract) {
        this.loanContract = loanContract;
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
}
