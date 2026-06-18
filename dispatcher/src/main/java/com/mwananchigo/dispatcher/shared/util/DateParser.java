package com.mwananchigo.dispatcher.shared.util;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class DateParser {
    public static Date parseToDate(String input) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
        LocalDateTime ldt = LocalDateTime.parse(input, formatter);
        ZoneId zone = ZoneId.systemDefault(); // or ZoneId.of("UTC")
        return Date.from(ldt.atZone(zone).toInstant());
    }

    public static String todayIsoDate() {
        return java.time.LocalDate.now(ZoneId.systemDefault())
                .format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    public static String generateTimestamp() {
        return java.time.LocalDateTime.now(ZoneId.systemDefault())
                .format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
    }

    public static Date parseMpesaTransactionDate(String input) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        LocalDateTime ldt = LocalDateTime.parse(input, formatter);
        ZoneId zone = ZoneId.systemDefault();
        return Date.from(ldt.atZone(zone).toInstant());
    }

    public static String toDateOnly(Date input) {
        if (input == null) return null;
        java.time.LocalDate localDate = input.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
        return localDate.toString();
    }

}