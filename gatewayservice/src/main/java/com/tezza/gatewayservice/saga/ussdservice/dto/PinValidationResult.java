package com.tezza.gatewayservice.saga.ussdservice.dto;

public class PinValidationResult {
    private final boolean success;
    private final String message;
    private final boolean resetPassword;

    public PinValidationResult(boolean success, String message, boolean resetPassword) {
        this.success = success;
        this.message = message;
        this.resetPassword = resetPassword;
    }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public boolean isResetPassword() { return resetPassword; }
}
