package com.mwananchigo.loanservice.shared.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DateFormatter {
    public static Date parseDate(String dateStr)  {
        if (dateStr == null || dateStr.isBlank()) {
            throw new RuntimeException("Invalid date format: " + dateStr);
        }

        List<String> acceptedPatterns = List.of(
                "yyyy-MM-dd", // e.g. 2026-03-02
                "yy/MM/dd",   // legacy
                "MM/dd/yy"    // fallback for external integrations
        );

        for (String pattern : acceptedPatterns) {
            try {
                SimpleDateFormat inputFormat = new SimpleDateFormat(pattern, Locale.ENGLISH);
                inputFormat.setLenient(false);
                return inputFormat.parse(dateStr);
            } catch (ParseException ignored) {
                // try next pattern
            }
        }

        throw new RuntimeException("Invalid date format: " + dateStr);
    }

    public static Date parseToDdMmYyyy(String dateStr) {
        try {
            SimpleDateFormat inputFormat = new SimpleDateFormat("MM/dd/yy");
            inputFormat.setLenient(false);

            Date parsedDate = inputFormat.parse(dateStr);

            // Convert to dd-MM-yyyy
            SimpleDateFormat outputFormat = new SimpleDateFormat("dd-MM-yyyy");
            String formatted = outputFormat.format(parsedDate);

            // Parse again to return Date object in dd-MM-yyyy structure
            return outputFormat.parse(formatted);

        } catch (ParseException e) {
            throw new RuntimeException("Invalid date format: " + dateStr, e);
        }
    }


    public static String getDateTime()  {
        String formatted = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

        return formatted;
    }
}
