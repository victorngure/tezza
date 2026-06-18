package com.mwananchigo.loanservice.shared.util;

import org.junit.jupiter.api.Test;

import java.text.SimpleDateFormat;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DateFormatterTest {

    private static final SimpleDateFormat ISO_DATE = new SimpleDateFormat("yyyy-MM-dd");

    @Test
    void parseDate_acceptsIsoFormat() {
        Date parsed = DateFormatter.parseDate("2026-03-02");
        assertEquals("2026-03-02", ISO_DATE.format(parsed));
    }

    @Test
    void parseDate_acceptsLegacySlashFormat() {
        Date parsed = DateFormatter.parseDate("26/03/02");
        assertEquals("2026-03-02", ISO_DATE.format(parsed));
    }

    @Test
    void parseDate_rejectsInvalidFormat() {
        assertThrows(RuntimeException.class, () -> DateFormatter.parseDate("2026/03/02"));
    }
}
