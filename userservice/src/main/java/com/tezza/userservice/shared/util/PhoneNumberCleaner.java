package com.tezza.userservice.shared.util;

import com.tezza.userservice.shared.exceptions.BadRequestException;

public final class PhoneNumberCleaner {
    public static String clean(String rawPhoneNumber) {
        if (rawPhoneNumber == null || rawPhoneNumber.trim().isEmpty()) {
            return null;
        }

        // Remove spaces, hyphens, parentheses, and plus sign
        String phone = rawPhoneNumber.replaceAll("[^0-9]", "");

        // Handle various cases
        if (phone.startsWith("0")) {
            // e.g. 0701969007 → 254701969007
            phone = "254" + phone.substring(1);
        } else if (phone.startsWith("7") || phone.startsWith("1")) {
            // e.g. 701969007 or 101969007 → 254701969007 / 254101969007
            phone = "254" + phone;
        } else if (phone.startsWith("254")) {
            // already in correct format
        } else if (phone.startsWith("2540")) {
            // Handle incorrect 2540 prefix (e.g. 2540701...)
            phone = "254" + phone.substring(4);
        } else {
            // Unsupported format
            return null;
        }

        // Validate length (should be 12 digits: 254 + 9 digits)
        if (phone.length() != 12) {
            throw new BadRequestException("Invalid phone number found. Please contact support.");
        }

        return phone;
    }
}
