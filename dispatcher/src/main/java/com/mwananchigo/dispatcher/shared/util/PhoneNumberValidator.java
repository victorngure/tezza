package com.mwananchigo.dispatcher.shared.util;

import org.springframework.stereotype.Component;

@Component
public class PhoneNumberValidator {
    private static final String PHONE_REGEX = "^254[17][0-9]{8}$";
    private static final int EXPECTED_LENGTH = 12;
    private static final String VALID_PREFIXES = "7[0-9]|1[0-9]";

    public static ValidationResult validatePhoneNumber(String phoneNumber) {
        // Check for null or empty phone number
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            return new ValidationResult(false, "Phone number cannot be null or empty");
        }

        // Remove any whitespace
        phoneNumber = phoneNumber.trim();

        // Check length
        if (phoneNumber.length() != EXPECTED_LENGTH) {
            return new ValidationResult(false, "Phone number must be exactly 12 digits (254XXXXXXXXX)");
        }

        // Check regex pattern
        if (!phoneNumber.matches(PHONE_REGEX)) {
            return new ValidationResult(false, "Invalid phone number format. Must start with 254 followed by 9 digits starting with 7 or 1");
        }

        // Extract local part (after 254) and verify prefix
        String localPart = phoneNumber.substring(3);
        if (!localPart.matches("^(" + VALID_PREFIXES + ")[0-9]{7}$")) {
            return new ValidationResult(false, "Invalid mobile prefix. Must start with a valid Kenyan mobile prefix (e.g., 7x or 1x)");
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
