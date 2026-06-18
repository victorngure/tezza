package com.mwananchigo.dispatcher.shared.util;

public final class StringMasker {
    public static String mask(String input, int frontVisible, int backVisible) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        int length = input.length();

        // If total visible chars exceed or equal to string length, return original
        if (frontVisible + backVisible >= length) {
            return input;
        }

        String front = input.substring(0, frontVisible);
        String back = input.substring(length - backVisible);
        int maskLength = length - (frontVisible + backVisible);

        String masked = "*".repeat(maskLength);
        return front + masked + back;
    }
}
