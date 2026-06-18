package com.tezza.userservice.shared.util;

import com.tezza.userservice.dao.LatestIdDao;
import lombok.experimental.UtilityClass;

import java.security.SecureRandom;

@UtilityClass
public class CodeGenerator {
    private static final int NUMERIC_LENGTH = 4;

    public static synchronized <T, ID> String generateCode(LatestIdDao<T, ID> repository, String prefix) {
        Long latestId = repository.findLatestId();

        if (latestId == null) {
            latestId = 0L;
        }

        Long nextId = latestId + 1;
        String numericPart = String.format("%0" + NUMERIC_LENGTH + "d", nextId);
        return prefix + numericPart;
    }

    public static String generateOTP() {
        SecureRandom secureRandom = new SecureRandom();

        int otp = 100000 + secureRandom.nextInt(900000);
        return String.valueOf(otp);
    }
}
