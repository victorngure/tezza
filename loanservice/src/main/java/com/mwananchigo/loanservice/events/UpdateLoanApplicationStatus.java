package com.mwananchigo.loanservice.events;

public class UpdateLoanApplicationStatus {
    private final Long loanApplicationId;
    private final String status;

    public UpdateLoanApplicationStatus(
            Long loanApplicationId,
            String status) {
        this.status = status;
        this.loanApplicationId = loanApplicationId;
    }

    public Long getLoanApplicationId() {
        return loanApplicationId;
    }

    public String getStatus() {
        return status;
    }
}
