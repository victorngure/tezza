package com.tezza.userservice.shared.util;

public class SanitizeStringUtil {
    public static String sanitizeString(String input) {
        if (input == null) {
            return null;
        }

        return input
                .replaceAll("[^a-zA-Z0-9\\s]", "")
                .trim();
    }
}
