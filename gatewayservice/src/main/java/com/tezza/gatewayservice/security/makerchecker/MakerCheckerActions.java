package com.tezza.gatewayservice.security.makerchecker;

public final class MakerCheckerActions {
    private static final String APPROVE_PREFIX = "APPROVE_";

    private MakerCheckerActions() {
        //
    }

    public static String approveAction(String operationKey) {
        return APPROVE_PREFIX + operationKey;
    }
}
