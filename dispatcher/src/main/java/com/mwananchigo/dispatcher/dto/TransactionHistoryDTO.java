package com.mwananchigo.dispatcher.dto;

import java.util.Date;

public class TransactionHistoryDTO {
    private Transaction transactionRequest;
    private Transaction transactionResult;
    private Transaction dynamicNotification;

    public TransactionHistoryDTO() {
    }

    public TransactionHistoryDTO(Transaction transactionRequest, Transaction transactionResult, Transaction dynamicNotification) {
        this.transactionRequest = transactionRequest;
        this.transactionResult = transactionResult;
        this.dynamicNotification = dynamicNotification;
    }

    public Transaction getTransactionRequest() {
        return transactionRequest;
    }

    public void setTransactionRequest(Transaction transactionRequest) {
        this.transactionRequest = transactionRequest;
    }

    public Transaction getTransactionResult() {
        return transactionResult;
    }

    public void setTransactionResult(Transaction transactionResult) {
        this.transactionResult = transactionResult;
    }

    public Transaction getDynamicNotification() {
        return dynamicNotification;
    }

    public void setDynamicNotification(Transaction dynamicNotification) {
        this.dynamicNotification = dynamicNotification;
    }

    public static class Transaction {
        private String status;
        private Date createdAt;
        private String requestBody;
        private String responseBody;

        public Transaction() {
            //
        }

        public Transaction(String status, Date createdAt, String requestBody, String responseBody) {
            this.status = status;
            this.createdAt = createdAt;
            this.requestBody = requestBody;
            this.responseBody = responseBody;
        }

        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }

        public Date getCreatedAt() { return createdAt; }
        public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }

        public String getRequestBody() { return requestBody; }
        public void setRequestBody(String requestBody) { this.requestBody = requestBody; }

        public String getResponseBody() { return responseBody; }
        public void setResponseBody(String responseBody) { this.responseBody = responseBody; }
    }
}
