package com.mwananchigo.dispatcher.dto;

public class C2BResultRequestDTO {
    private Long id;
    private String refNumber;
    private String transactionDate;
    private String description;
    private String amount;
    private String accountNumber;
    private String paybillNumber;
    private String mpesaReferenceNumber;
    private String requestPayload;
    private String responsePayload;
    private String status;

    public C2BResultRequestDTO() {
        // Default constructor
    }

    public C2BResultRequestDTO(Long id, String refNumber, String transactionDate, String description, String amount, String accountNumber, String paybillNumber, String mpesaReferenceNumber, String requestPayload, String responsePayload, String status) {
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

    @Override
    public String toString() {
        return "C2BResultRequestDTO{" +
                "id=" + id +
                ", refNumber='" + refNumber + '\'' +
                ", transactionDate='" + transactionDate + '\'' +
                ", description='" + description + '\'' +
                ", amount='" + amount + '\'' +
                ", accountNumber='" + accountNumber + '\'' +
                ", paybillNumber='" + paybillNumber + '\'' +
                ", mpesaReferenceNumber='" + mpesaReferenceNumber + '\'' +
                ", requestPayload='" + requestPayload + '\'' +
                ", responsePayload='" + responsePayload + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}

