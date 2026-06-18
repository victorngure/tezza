package com.tezza.gatewayservice.shared.constants.endpoints;

public class UserServiceEndpoints {
    public static final String AUTH = "/api/auth";
    public static final String AUTH_ADMIN = "/api/auth/admin";
    public static final String AUTH_LOGOUT = "/logout";
    public static final String AUTH_TOKEN_INTROSPECT = "/token-introspect";
    public static final String AUTH_TOTP_SETUP = "/totp/setup";
    public static final String AUTH_TOTP_ENABLE = "/totp/enable";
    public static final String AUTH_TOTP_VERIFY = "/totp/verify";
    public static final String ONBOARDING = "/api/onboarding";
    public static final String ROLES = "/api/roles";
    public static final String USERS = "/api/users";
    public static final String USER_DETAILS = "/details";
    public static final String USER_UNBLOCK = "/unblock";
    public static final String USER_LOAN_APPLICATION = "/loan-application";
    public static final String USER_ACTIVATION = "/activation";
    public static final String USER_DEACTIVATION = "/deactivation";
    public static final String USER_PASSWORD = "/password";
    public static final String OTP = "/api/otp";
    public static final String COLLATERAL_REQUEST = "/api/collateral-request";
    public static final String COLLATERALS = "/api/collaterals";
    public static final String LOAN_HISTORY_REQUEST = "/api/loan-history-request";
    public static final String LOAN_HISTORY = "/api/loan-history";
    public static final String SCORE_CARD = "/api/users/score-cards";
    public static final String USER_PROCESSING_HISTORY = "/api/user-processing-history";
    public static final String CUSTOMER_REPORTS = "/api/reports/customers";
    public static final String PERMISSIONS = "/api/permissions";
    public static final String ACCESS_RULES = "/api/access-rules";
    public static final String LEADS = "/api/leads";
    public static final String CUSTOMERS = "/api/customers";
    public static final String SECURITY_QUESTIONS = "/api/security-questions";
    public static final String USER_SECURITY_QUESTIONS = "/api/user-security-questions";
    public static final String PASSWORD_RESET_REQUESTS = "/api/password-reset-requests";

    private UserServiceEndpoints() {
    }
}
