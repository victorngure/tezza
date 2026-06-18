package com.tezza.gatewayservice.security.makerchecker;

public final class OperationKeys {
    private OperationKeys() {
        //
    }

    // userservice
    public static final String USER_CREATE = "USER_CREATE";
    public static final String USER_CREATE_ADMIN = "USER_CREATE_ADMIN";
    public static final String USER_UPDATE_DETAILS = "USER_UPDATE_DETAILS";
    public static final String USER_UNBLOCK = "USER_UNBLOCK";
    public static final String USER_UPDATE_LOAN_APPLICATION = "USER_UPDATE_LOAN_APPLICATION";
    public static final String USER_UPDATE_ACTIVATION = "USER_UPDATE_ACTIVATION";
    public static final String USER_UPDATE_PASSWORD = "USER_UPDATE_PASSWORD";
    public static final String USER_DELETE = "USER_DELETE";

    public static final String ROLE_CREATE = "ROLE_CREATE";
    public static final String ROLE_UPDATE = "ROLE_UPDATE";
    public static final String ROLE_DELETE = "ROLE_DELETE";

    public static final String ACCESS_RULE_CREATE = "ACCESS_RULE_CREATE";
    public static final String ACCESS_RULE_UPDATE = "ACCESS_RULE_UPDATE";
    public static final String ACCESS_RULE_DELETE = "ACCESS_RULE_DELETE";

    public static final String OTP_CREATE = "OTP_CREATE";

    public static final String AUTH_LOGIN = "AUTH_LOGIN";
    public static final String AUTH_ACTIVATE = "AUTH_ACTIVATE";
    public static final String AUTH_RESET_PASSWORD = "AUTH_RESET_PASSWORD";
    public static final String AUTH_LOGOUT = "AUTH_LOGOUT";

    public static final String ONBOARDING_CREATE = "ONBOARDING_CREATE";
    public static final String ONBOARDING_VALIDATE = "ONBOARDING_VALIDATE";

    public static final String LEAD_CREATE = "LEAD_CREATE";
    public static final String LEAD_UPDATE = "LEAD_UPDATE";
    public static final String LEAD_DELETE = "LEAD_DELETE";

    public static final String COLLATERAL_CREATE = "COLLATERAL_CREATE";
    public static final String COLLATERAL_UPDATE = "COLLATERAL_UPDATE";
    public static final String COLLATERAL_DELETE = "COLLATERAL_DELETE";

    public static final String COLLATERAL_REQUEST_CREATE = "COLLATERAL_REQUEST_CREATE";
    public static final String COLLATERAL_REQUEST_UPDATE = "COLLATERAL_REQUEST_UPDATE";
    public static final String COLLATERAL_REQUEST_DELETE = "COLLATERAL_REQUEST_DELETE";

    public static final String LOAN_HISTORY_CREATE = "LOAN_HISTORY_CREATE";
    public static final String LOAN_HISTORY_UPDATE = "LOAN_HISTORY_UPDATE";
    public static final String LOAN_HISTORY_DELETE = "LOAN_HISTORY_DELETE";

    public static final String LOAN_HISTORY_REQUEST_CREATE = "LOAN_HISTORY_REQUEST_CREATE";
    public static final String LOAN_HISTORY_REQUEST_UPDATE = "LOAN_HISTORY_REQUEST_UPDATE";
    public static final String LOAN_HISTORY_REQUEST_DELETE = "LOAN_HISTORY_REQUEST_DELETE";

    // productservice
    public static final String PRODUCT_CREATE = "PRODUCT_CREATE";
    public static final String PRODUCT_UPDATE = "PRODUCT_UPDATE";
    public static final String PRODUCT_DELETE = "PRODUCT_DELETE";

    public static final String PRODUCT_REQUEST_CREATE = "PRODUCT_REQUEST_CREATE";
    public static final String PRODUCT_REQUEST_UPDATE = "PRODUCT_REQUEST_UPDATE";
    public static final String PRODUCT_REQUEST_DELETE = "PRODUCT_REQUEST_DELETE";

    public static final String CHARGE_CREATE = "CHARGE_CREATE";
    public static final String CHARGE_UPDATE = "CHARGE_UPDATE";
    public static final String CHARGE_DELETE = "CHARGE_DELETE";

    public static final String CHARGE_REQUEST_CREATE = "CHARGE_REQUEST_CREATE";
    public static final String CHARGE_REQUEST_UPDATE = "CHARGE_REQUEST_UPDATE";
    public static final String CHARGE_REQUEST_DELETE = "CHARGE_REQUEST_DELETE";

    public static final String QUOTE_CREATE = "QUOTE_CREATE";

    // loanservice
    public static final String LOAN_APPLICATION_CREATE = "LOAN_APPLICATION_CREATE";
    public static final String LOAN_APPLICATION_UPDATE = "LOAN_APPLICATION_UPDATE";
    public static final String LOAN_APPLICATION_DELETE = "LOAN_APPLICATION_DELETE";

    public static final String LOAN_BOOKING_REQUEST_CREATE = "LOAN_BOOKING_REQUEST_CREATE";
    public static final String LOAN_BOOKING_REQUEST_UPDATE = "LOAN_BOOKING_REQUEST_UPDATE";
    public static final String LOAN_BOOKING_REQUEST_DELETE = "LOAN_BOOKING_REQUEST_DELETE";

    public static final String LOAN_CHARGES_CREATE = "LOAN_CHARGES_CREATE";
    public static final String LOAN_CHARGES_UPDATE = "LOAN_CHARGES_UPDATE";
    public static final String LOAN_CHARGES_DELETE = "LOAN_CHARGES_DELETE";

    public static final String LOAN_CONTRACT_CREATE = "LOAN_CONTRACT_CREATE";
    public static final String LOAN_CONTRACT_UPDATE = "LOAN_CONTRACT_UPDATE";
    public static final String LOAN_CONTRACT_DELETE = "LOAN_CONTRACT_DELETE";

    public static final String LOAN_DISBURSEMENT_CREATE = "LOAN_DISBURSEMENT_CREATE";
    public static final String LOAN_DISBURSEMENT_UPDATE = "LOAN_DISBURSEMENT_UPDATE";
    public static final String LOAN_DISBURSEMENT_DELETE = "LOAN_DISBURSEMENT_DELETE";

    public static final String LOAN_DISBURSEMENT_STATUS_REQUEST_CREATE = "LOAN_DISBURSEMENT_STATUS_REQUEST_CREATE";
    public static final String LOAN_DISBURSEMENT_STATUS_REQUEST_UPDATE = "LOAN_DISBURSEMENT_STATUS_REQUEST_UPDATE";
    public static final String LOAN_DISBURSEMENT_STATUS_REQUEST_DELETE = "LOAN_DISBURSEMENT_STATUS_REQUEST_DELETE";

    public static final String LOAN_REPAYMENT_CREATE = "LOAN_REPAYMENT_CREATE";
    public static final String LOAN_REPAYMENT_UPDATE = "LOAN_REPAYMENT_UPDATE";

    public static final String LOAN_TOPUP_REQUEST_CREATE = "LOAN_TOPUP_REQUEST_CREATE";
    public static final String LOAN_TOPUP_REQUEST_UPDATE = "LOAN_TOPUP_REQUEST_UPDATE";
    public static final String LOAN_TOPUP_REQUEST_DELETE = "LOAN_TOPUP_REQUEST_DELETE";

    public static final String REPAYMENT_REMINDER_CREATE = "REPAYMENT_REMINDER_CREATE";
    public static final String REPAYMENT_REMINDER_UPDATE = "REPAYMENT_REMINDER_UPDATE";
    public static final String REPAYMENT_REMINDER_DELETE = "REPAYMENT_REMINDER_DELETE";

    public static final String REPAYMENT_SCHEDULE_CREATE = "REPAYMENT_SCHEDULE_CREATE";
    public static final String REPAYMENT_SCHEDULE_UPDATE = "REPAYMENT_SCHEDULE_UPDATE";
    public static final String REPAYMENT_SCHEDULE_DELETE = "REPAYMENT_SCHEDULE_DELETE";

    public static final String REPAYMENT_SCHEDULE_REQUEST_CREATE = "REPAYMENT_SCHEDULE_REQUEST_CREATE";
    public static final String REPAYMENT_SCHEDULE_REQUEST_UPDATE = "REPAYMENT_SCHEDULE_REQUEST_UPDATE";
    public static final String REPAYMENT_SCHEDULE_REQUEST_DELETE = "REPAYMENT_SCHEDULE_REQUEST_DELETE";

    // dispatcher
    public static final String ACCOUNT_CREATE = "ACCOUNT_CREATE";
    public static final String ACCOUNT_UPDATE = "ACCOUNT_UPDATE";
    public static final String ACCOUNT_DELETE = "ACCOUNT_DELETE";

    public static final String ACCOUNT_BALANCE_REQUEST_CREATE = "ACCOUNT_BALANCE_REQUEST_CREATE";
    public static final String ACCOUNT_BALANCE_REQUEST_UPDATE = "ACCOUNT_BALANCE_REQUEST_UPDATE";
    public static final String ACCOUNT_BALANCE_REQUEST_DELETE = "ACCOUNT_BALANCE_REQUEST_DELETE";
    public static final String ACCOUNT_BALANCE_REQUEST_RESULT = "ACCOUNT_BALANCE_REQUEST_RESULT";

    public static final String B2C_TRANSACTION_CREATE = "B2C_TRANSACTION_CREATE";
    public static final String B2C_TRANSACTION_RESULT = "B2C_TRANSACTION_RESULT";

    public static final String C2B_TRANSACTION_CREATE = "C2B_TRANSACTION_CREATE";
    public static final String C2B_TRANSACTION_RESULT = "C2B_TRANSACTION_RESULT";

    // communicationservice
    public static final String MESSAGE_CREATE = "MESSAGE_CREATE";
    public static final String MESSAGE_UPDATE = "MESSAGE_UPDATE";
    public static final String MESSAGE_DELETE = "MESSAGE_DELETE";

    // ussdservice
    public static final String USSD_CREATE = "USSD_CREATE";
    public static final String USSD_TEST = "USSD_TEST";

    // gatewayservice maker checker admin endpoints
    public static final String MAKER_CHECKER_CONFIG_CREATE = "MAKER_CHECKER_CONFIG_CREATE";
    public static final String MAKER_CHECKER_CONFIG_UPDATE = "MAKER_CHECKER_CONFIG_UPDATE";

    public static final String MAKER_CHECKER_REQUEST_CREATE = "MAKER_CHECKER_REQUEST_CREATE";
    public static final String MAKER_CHECKER_REQUEST_UPDATE = "MAKER_CHECKER_REQUEST_UPDATE";
    public static final String MAKER_CHECKER_REQUEST_APPROVE = "MAKER_CHECKER_REQUEST_APPROVE";
    public static final String MAKER_CHECKER_REQUEST_REJECT = "MAKER_CHECKER_REQUEST_REJECT";

    public static final String MAKER_CHECKER_APPROVAL_CREATE = "MAKER_CHECKER_APPROVAL_CREATE";
    public static final String MAKER_CHECKER_APPROVAL_UPDATE = "MAKER_CHECKER_APPROVAL_UPDATE";
}
