package com.mwananchigo.loanservice.events;

import com.mwananchigo.loanservice.model.LoanContract;

public class CreateLoanRepayment {
    private final LoanContract loanContract;
    private final String amountPaid;

    public CreateLoanRepayment(LoanContract loanContract, String amountPaid) {
        this.loanContract = loanContract;
        this.amountPaid = amountPaid;
    }

    public LoanContract getLoanContract() { return loanContract; }

    public String getAmountPaid() { return amountPaid; }

    @Override
    public String toString() {
        return "CreateLoanRepayment{" +
                "loanContract=" + loanContract +
                ", amountPaid='" + amountPaid + '\'' +
                '}';
    }
}
