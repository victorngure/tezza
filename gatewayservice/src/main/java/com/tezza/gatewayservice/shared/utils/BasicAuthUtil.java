package com.tezza.gatewayservice.shared.utils;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public final class BasicAuthUtil {

    private BasicAuthUtil() {}

    public static String basicAuthHeader(String username, String password) {
        String auth = username + ":" + password;
        return "Basic " + Base64.getEncoder()
                .encodeToString(auth.getBytes(StandardCharsets.UTF_8));
    }
}
