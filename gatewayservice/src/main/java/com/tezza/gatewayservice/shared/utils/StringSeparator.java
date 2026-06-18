package com.tezza.gatewayservice.shared.utils;

public final class StringSeparator {
    private StringSeparator() {
        //
    }

    public static String[] extractFirstTwoNames(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            return null;
        }

        String[] parts = fullName.trim().split("\\s+");

        if (parts.length < 2) {
            return null;
        }

        return new String[] { parts[0], parts[1] };
    }
}