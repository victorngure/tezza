package com.mwananchigo.loanservice.shared.util;

public final class FirstWordExtractor {

    private FirstWordExtractor() {
        // Utility class
    }

    public static String getFirstWord(String text) {
        if (text == null) return null;

        int len = text.length();
        int i = 0;

        // Skip leading whitespace
        while (i < len && Character.isWhitespace(text.charAt(i))) {
            i++;
        }
        if (i == len) {
            return "";
        }

        int start = i;

        // Consume until next whitespace
        while (i < len && !Character.isWhitespace(text.charAt(i))) {
            i++;
        }

        String firstWord = text.substring(start, i);

        return firstWord.substring(0, 1).toUpperCase() + firstWord.substring(1);
    }
}