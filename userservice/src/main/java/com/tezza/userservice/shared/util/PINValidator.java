package com.tezza.userservice.shared.util;

public class PINValidator {
    private static final String PIN_REGEX = "^\\d{4}$"; // exactly 4 digits

    public static ValidationResult validatePin(String pin) {
        // Check for null or empty PIN
        if (pin == null || pin.trim().isEmpty()) {
            return new ValidationResult(false, "PIN cannot be null or empty");
        }

        // Check length
        if (pin.length() != 4) {
            return new ValidationResult(false, "PIN must be exactly 4 digits long");
        }

        // Check regex pattern
        if (!pin.matches(PIN_REGEX)) {
            return new ValidationResult(false, "PIN must contain only numeric digits");
        }

        // All checks passed
        return new ValidationResult(true, null);
    }

    public static class ValidationResult {
        private final boolean isValid;
        private final String failureReason;

        public ValidationResult(boolean isValid, String failureReason) {
            this.isValid = isValid;
            this.failureReason = failureReason;
        }

        public boolean isValid() {
            return isValid;
        }

        public String getFailureReason() {
            return failureReason;
        }
    }
}
