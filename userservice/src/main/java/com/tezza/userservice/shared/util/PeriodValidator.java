package com.tezza.userservice.shared.util;

import java.util.Date;

public final class PeriodValidator {
    public static boolean olderThan24Hours(Date dateTime) {
        if (dateTime == null) {
            return false;
        }

        Date now = new Date();
        long hoursDifference = (now.getTime() - dateTime.getTime()) / (1000 * 60 * 60);
        return hoursDifference > 24;
    }

    public static boolean olderThanOneHour(Date dateTime) {
        if (dateTime == null) {
            return false;
        }

        Date now = new Date();
        long hoursDifference = (now.getTime() - dateTime.getTime()) / (1000 * 60 * 60);
        return hoursDifference > 1;
    }
}
