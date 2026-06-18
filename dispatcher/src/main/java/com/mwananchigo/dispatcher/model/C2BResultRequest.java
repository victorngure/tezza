package com.mwananchigo.dispatcher.model;

import com.mwananchigo.dispatcher.shared.generic.GenericModel;
import jakarta.persistence.*;
import lombok.Builder;

@Entity
@Table(name = "c2b_result_requests")
@Builder
public class C2BResultRequest extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "c2b_result_request_seq")
    @SequenceGenerator(
            name = "c2b_result_request_seq",
            sequenceName = "c2b_result_request_seq",
            allocationSize = 1
    )
    private Long id;

    private String refNumber;

    private String transactionDate;

    private String description;

    private String amount;

    private String accountNumber;

    private String paybillNumber;

    private String mpesaReferenceNumber;

    @Column(name = "request_payload", columnDefinition = "TEXT")
    private String requestPayload;

    @Column(name = "response_payload", columnDefinition = "TEXT")
    private String responsePayload;

    private String status;

    public C2BResultRequest() {
        //
    }

    public C2BResultRequest(Long id, String refNumber, String transactionDate, String description, String amount, String accountNumber, String paybillNumber, String mpesaReferenceNumber, String requestPayload, String responsePayload, String status) {
        this.id = id;
        this.refNumber = refNumber;
        this.transactionDate = transactionDate;
        this.description = description;
        this.amount = amount;
        this.accountNumber = accountNumber;
        this.paybillNumber = paybillNumber;
        this.mpesaReferenceNumber = mpesaReferenceNumber;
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

    public String getRefNumber() {
        return refNumber;
    }

    public void setRefNumber(String refNumber) {
        this.refNumber = refNumber;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(String transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getPaybillNumber() {
        return paybillNumber;
    }

    public void setPaybillNumber(String paybillNumber) {
        this.paybillNumber = paybillNumber;
    }

    public String getMpesaReferenceNumber() {
        return mpesaReferenceNumber;
    }

    public void setMpesaReferenceNumber(String mpesaReferenceNumber) {
        this.mpesaReferenceNumber = mpesaReferenceNumber;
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
