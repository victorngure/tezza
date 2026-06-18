package com.mwananchigo.loanservice.model;

import com.mwananchigo.loanservice.shared.generic.GenericModel;
import jakarta.persistence.*;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "loan_topup_requests")
public class LoanTopupRequest extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "loan_topup_request_seq")
    @SequenceGenerator(
            name = "loan_topup_request_seq",
            sequenceName = "loan_topup_request_sequence",
            allocationSize = 1
    )
    private Long id;

    private String memberNumber;

    private BigDecimal amount;

    private String productType;

    private String loanApplicationReference;

    private String previousLoanReference;

    @ManyToOne(fetch = FetchType.LAZY)
    private LoanApplication loanApplication;

    @Column(name = "request_payload", columnDefinition = "TEXT")
    private String requestPayload;

    @Column(name = "response_payload", columnDefinition = "TEXT")
    private String responsePayload;

    private String status;

    public LoanTopupRequest() {

    }

    public LoanTopupRequest(Date createdAt, Date modifiedAt, String createdBy, String modifiedBy,
                            Long id, String memberNumber, BigDecimal amount, String productType,
                            String loanApplicationReference, String previousLoanReference,
                            LoanApplication loanApplication, String requestPayload, String responsePayload,
                            String status) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);

        this.id = id;
        this.memberNumber = memberNumber;
        this.amount = amount;
        this.productType = productType;
        this.loanApplicationReference = loanApplicationReference;
        this.previousLoanReference = previousLoanReference;
        this.loanApplication = loanApplication;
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

    public String getMemberNumber() {
        return memberNumber;
    }

    public void setMemberNumber(String memberNumber) {
        this.memberNumber = memberNumber;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public String getLoanApplicationReference() {
        return loanApplicationReference;
    }

    public void setLoanApplicationReference(String loanApplicationReference) {
        this.loanApplicationReference = loanApplicationReference;
    }

    public String getPreviousLoanReference() {
        return previousLoanReference;
    }

    public void setPreviousLoanReference(String previousLoanReference) {
        this.previousLoanReference = previousLoanReference;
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
}
