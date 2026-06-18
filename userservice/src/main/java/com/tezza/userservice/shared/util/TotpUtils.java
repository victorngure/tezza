package com.tezza.userservice.shared.util;

import com.tezza.userservice.shared.exceptions.BadRequestException;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public final class TotpUtils {
    private static final char[] BASE32_ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567".toCharArray();
    private static final char[] RECOVERY_ALPHABET = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789".toCharArray();
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final int SECRET_SIZE_BYTES = 20;
    private static final int TIME_STEP_SECONDS = 30;
    private static final int CODE_DIGITS = 6;
    private static final int WINDOW = 1;
    private static final int RECOVERY_CODE_COUNT = 8;
    private static final int RECOVERY_CODE_LENGTH = 10;

    private TotpUtils() {
    }

    public static String generateSecret() {
        byte[] buffer = new byte[SECRET_SIZE_BYTES];
        SECURE_RANDOM.nextBytes(buffer);
        return base32Encode(buffer);
    }

    public static boolean verifyCode(String secret, String code) {
        if (secret == null || secret.isBlank()) {
            return false;
        }

        if (code == null || !code.matches("\\d{6}")) {
            return false;
        }

        byte[] secretBytes = base32Decode(secret);
        long currentCounter = Instant.now().getEpochSecond() / TIME_STEP_SECONDS;

        for (int offset = -WINDOW; offset <= WINDOW; offset++) {
            String expected = generateTotp(secretBytes, currentCounter + offset);
            if (expected.equals(code)) {
                return true;
            }
        }

        return false;
    }

    public static String buildOtpAuthUrl(String issuer, String accountName, String secret) {
        String encodedIssuer = urlEncode(issuer);
        String encodedLabel = urlEncode(issuer + ":" + accountName);

        return "otpauth://totp/" + encodedLabel
                + "?secret=" + urlEncode(secret)
                + "&issuer=" + encodedIssuer
                + "&algorithm=SHA1&digits=" + CODE_DIGITS
                + "&period=" + TIME_STEP_SECONDS;
    }

    public static List<String> generateRecoveryCodes() {
        List<String> recoveryCodes = new ArrayList<>();
        for (int i = 0; i < RECOVERY_CODE_COUNT; i++) {
            recoveryCodes.add(generateRecoveryCode());
        }
        return recoveryCodes;
    }

    private static String generateRecoveryCode() {
        StringBuilder builder = new StringBuilder(RECOVERY_CODE_LENGTH + 1);
        for (int i = 0; i < RECOVERY_CODE_LENGTH; i++) {
            if (i == 5) {
                builder.append('-');
            }
            builder.append(RECOVERY_ALPHABET[SECURE_RANDOM.nextInt(RECOVERY_ALPHABET.length)]);
        }
        return builder.toString();
    }

    private static String generateTotp(byte[] secret, long counter) {
        try {
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(new SecretKeySpec(secret, "HmacSHA1"));

            byte[] counterBytes = ByteBuffer.allocate(8).putLong(counter).array();
            byte[] hash = mac.doFinal(counterBytes);

            int offset = hash[hash.length - 1] & 0x0F;
            int binary = ((hash[offset] & 0x7F) << 24)
                    | ((hash[offset + 1] & 0xFF) << 16)
                    | ((hash[offset + 2] & 0xFF) << 8)
                    | (hash[offset + 3] & 0xFF);

            int otp = binary % 1_000_000;
            return String.format("%06d", otp);
        } catch (GeneralSecurityException e) {
            throw new BadRequestException("Unable to verify TOTP code.");
        }
    }

    private static String base32Encode(byte[] data) {
        StringBuilder result = new StringBuilder((data.length * 8 + 4) / 5);
        int buffer = 0;
        int bitsLeft = 0;

        for (byte datum : data) {
            buffer = (buffer << 8) | (datum & 0xFF);
            bitsLeft += 8;

            while (bitsLeft >= 5) {
                int index = (buffer >> (bitsLeft - 5)) & 0x1F;
                bitsLeft -= 5;
                result.append(BASE32_ALPHABET[index]);
            }
        }

        if (bitsLeft > 0) {
            int index = (buffer << (5 - bitsLeft)) & 0x1F;
            result.append(BASE32_ALPHABET[index]);
        }

        return result.toString();
    }

    private static byte[] base32Decode(String input) {
        String normalized = input.replace("=", "").replace(" ", "").toUpperCase();
        int buffer = 0;
        int bitsLeft = 0;
        ByteBuffer output = ByteBuffer.allocate(normalized.length() * 5 / 8);

        for (char c : normalized.toCharArray()) {
            int value = base32Value(c);
            buffer = (buffer << 5) | value;
            bitsLeft += 5;

            if (bitsLeft >= 8) {
                output.put((byte) ((buffer >> (bitsLeft - 8)) & 0xFF));
                bitsLeft -= 8;
            }
        }

        byte[] decoded = new byte[output.position()];
        output.flip();
        output.get(decoded);
        return decoded;
    }

    private static int base32Value(char c) {
        if (c >= 'A' && c <= 'Z') {
            return c - 'A';
        }
        if (c >= '2' && c <= '7') {
            return c - '2' + 26;
        }
        throw new BadRequestException("Invalid TOTP secret.");
    }

    private static String urlEncode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }
}
