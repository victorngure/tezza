package com.tezza.userservice.shared.util;

import com.tezza.userservice.shared.constants.Constants;

public class PasswordValidator {

	private static final int MIN_LENGTH = 8;

	private static final String UPPERCASE_PATTERN = "(.*[A-Z].*)";

	private static final String LOWERCASE_PATTERN = "(.*[a-z].*)";

	private static final String DIGIT_PATTERN = "(.*\\d.*)";

	private static final String SPECIAL_CHAR_PATTERN = "(.*[@#$%^&+=!].*)";

    public static String isPasswordSecure(String password) {
        if (password == null) {
            return "Password cannot be null.";
        }

        if (password.length() < MIN_LENGTH) {
            return "Password must be at least " + MIN_LENGTH + " characters long.";
        }

        if (!password.matches(UPPERCASE_PATTERN)) {
            return "Password must contain at least one uppercase letter.";
        }

        if (!password.matches(LOWERCASE_PATTERN)) {
            return "Password must contain at least one lowercase letter.";
        }

        if (!password.matches(DIGIT_PATTERN) && !password.matches(SPECIAL_CHAR_PATTERN)) {
            return "Password must contain at least one digit or special character.";
        }

        return Constants.SUCCESS;
    }
}
