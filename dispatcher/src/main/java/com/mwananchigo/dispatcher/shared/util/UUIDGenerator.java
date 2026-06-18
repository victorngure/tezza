package com.mwananchigo.dispatcher.shared.util;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class UUIDGenerator {
    private static final int MAX_LENGTH = 15;
    private static final DateTimeFormatter LOAN_REFERENCE_TIME_FORMAT = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    public static String generate(String one, String two) {
        String input = System.currentTimeMillis() + one + two;
        UUID uuid = UUID.nameUUIDFromBytes(input.getBytes(StandardCharsets.UTF_8));
        String uuidStr = uuid.toString().replace("-", "");
        return uuidStr.length() > MAX_LENGTH ? uuidStr.substring(0, MAX_LENGTH) : uuidStr;
    }

    public static String generateForLoanReference(String loanReference) {
        String safeLoanReference = normalizeLoanReference(loanReference);
        String suffix = LocalDateTime.now().format(LOAN_REFERENCE_TIME_FORMAT);
        if (safeLoanReference.isEmpty()) {
            return suffix;
        }

        return safeLoanReference + "_" + suffix;
    }

    private static String normalizeLoanReference(String loanReference) {
        if (loanReference == null || loanReference.isBlank()) {
            return "";
        }

        return loanReference.replaceAll("[^A-Za-z0-9]", "");
    }
}
