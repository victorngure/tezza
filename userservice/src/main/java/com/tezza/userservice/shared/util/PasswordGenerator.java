package com.tezza.userservice.shared.util;

import com.tezza.userservice.shared.constants.Constants;

import java.security.SecureRandom;

public final class PasswordGenerator {

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    // Character sets for admin password
    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";
    private static final String SPECIAL = "@#$%&*!";
    private static final String ALL_CHARS = UPPER + LOWER + DIGITS + SPECIAL;

    // Configurable lengths
    private static final int CUSTOMER_PIN_LENGTH = 4;
    private static final int ADMIN_PASSWORD_LENGTH = 8;

    private PasswordGenerator() {
        // Utility class
    }

    /**
     * Generates a credential based on user type:
     * CUSTOMER -> 4 digit PIN
     * ADMIN -> strong random password
     */
    public static String generateTemporaryCredential(String userType) {
        if (userType == null) {
            throw new IllegalArgumentException("User type cannot be null");
        }

        if (Constants.CUSTOMER.equals(userType)) {
            return generatePin(CUSTOMER_PIN_LENGTH);
        }

        if (Constants.ADMIN.equals(userType)) {
            return generateStrongPassword(ADMIN_PASSWORD_LENGTH);
        }

        // Default fallback (safe option)
        return generateStrongPassword(ADMIN_PASSWORD_LENGTH);
    }

    /**
     * Generates a secure numeric PIN (e.g. 4 digits)
     */
    private static String generatePin(int length) {
        StringBuilder pin = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            pin.append(SECURE_RANDOM.nextInt(10)); // 0-9
        }
        return pin.toString();
    }

    /**
     * Generates a strong password containing:
     * Uppercase, lowercase, digits, and special characters
     */
    private static String generateStrongPassword(int length) {
        StringBuilder password = new StringBuilder(length);

        // Ensure complexity (at least one from each group)
        password.append(randomChar(UPPER));
        password.append(randomChar(LOWER));
        password.append(randomChar(DIGITS));
        password.append(randomChar(SPECIAL));

        for (int i = 4; i < length; i++) {
            password.append(randomChar(ALL_CHARS));
        }

        return shuffle(password.toString());
    }

    private static char randomChar(String source) {
        int index = SECURE_RANDOM.nextInt(source.length());
        return source.charAt(index);
    }

    /**
     * Shuffles characters to avoid predictable pattern (e.g. first 4 fixed groups)
     */
    private static String shuffle(String input) {
        char[] array = input.toCharArray();
        for (int i = array.length - 1; i > 0; i--) {
            int j = SECURE_RANDOM.nextInt(i + 1);
            char temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
        return new String(array);
    }
}

