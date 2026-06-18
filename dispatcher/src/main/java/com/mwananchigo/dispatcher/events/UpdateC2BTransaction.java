package com.mwananchigo.dispatcher.events;

public class UpdateC2BTransaction {
    private final String refNumber;

    public UpdateC2BTransaction(String refNumber) {
        this.refNumber = refNumber;
    }

    public String getRefNumber() {
        return refNumber;
    }
}
