package com.tezza.userservice.shared.util;

public class EmailValidator {
    private static final String EMAIL_REGEX =
            "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,}$";
    private static final int MAX_LOCAL_PART_LENGTH = 64;
    private static final int MAX_DOMAIN_PART_LENGTH = 255;
    private static final int MAX_EMAIL_LENGTH = 320;

    public static ValidationResult validateEmail(String email) {
        // Check for null or empty email
        if (email == null || email.trim().isEmpty()) {
            return new ValidationResult(false, "Email cannot be null or empty");
        }

        // Check total length
        if (email.length() > MAX_EMAIL_LENGTH) {
            return new ValidationResult(false, "Email length exceeds " + MAX_EMAIL_LENGTH + " characters");
        }

        // Check regex pattern
        if (!email.matches(EMAIL_REGEX)) {
            return new ValidationResult(false, "Invalid email format");
        }

        // Split email into local part and domain
        String[] parts = email.split("@");
        if (parts.length != 2) {
            return new ValidationResult(false, "Email must contain exactly one '@' symbol");
        }

        String localPart = parts[0];
        String domainPart = parts[1];

        // Check local part length
        if (localPart.length() > MAX_LOCAL_PART_LENGTH) {
            return new ValidationResult(false, "Local part exceeds " + MAX_LOCAL_PART_LENGTH + " characters");
        }

        // Check domain part length
        if (domainPart.length() > MAX_DOMAIN_PART_LENGTH) {
            return new ValidationResult(false, "Domain part exceeds " + MAX_DOMAIN_PART_LENGTH + " characters");
        }

        // Check for valid domain (must contain at least one dot)
        if (!domainPart.contains(".")) {
            return new ValidationResult(false, "Domain must contain at least one dot");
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
