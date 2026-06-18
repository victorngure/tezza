package com.tezza.gatewayservice.saga.ussdservice.dto;

public class LoanDTO {
    private String loanId;
    private int amount;
    private String status;
    private int outstandingAmount;

    public LoanDTO(String loanId, int amount, String status, int outstandingAmount) {
        this.loanId = loanId;
        this.amount = amount;
        this.status = status;
        this.outstandingAmount = outstandingAmount;
    }

    public String getLoanId() {
        return loanId;
    }

    public void setLoanId(String loanId) {
        this.loanId = loanId;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getOutstandingAmount() {
        return outstandingAmount;
    }

    public void setOutstandingAmount(int outstandingAmount) {
        this.outstandingAmount = outstandingAmount;
    }
}
