package com.mwananchigo.dispatcher.shared.util;

public class KenyaPhoneNumberUtil {

    private static final String COUNTRY_CODE = "254";

    public static String formatToInternational(String phoneNumber) {

        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be null or empty");
        }

        String number = phoneNumber.trim();

        number = number.replaceAll("[\\s-]", "");

        if (number.startsWith("+")) {
            number = number.substring(1);
        }

        if (number.startsWith(COUNTRY_CODE)) {
            return number;
        }

        if (number.startsWith("0")) {
            number = COUNTRY_CODE + number.substring(1);
            return number;
        }

        if (number.startsWith("7") || number.startsWith("1")) {
            number = COUNTRY_CODE + number;
            return number;
        }

        throw new IllegalArgumentException("Invalid Kenyan phone number format: " + phoneNumber);
    }
}

