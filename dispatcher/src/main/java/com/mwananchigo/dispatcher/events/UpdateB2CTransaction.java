package com.mwananchigo.dispatcher.events;

public class UpdateB2CTransaction {
    private final String loanNumber;

    public UpdateB2CTransaction(String loanNumber) {
        this.loanNumber = loanNumber;
    }

    public String getLoanNumber() {
        return loanNumber;
    }
}
