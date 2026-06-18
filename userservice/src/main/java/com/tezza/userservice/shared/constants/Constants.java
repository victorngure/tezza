package com.tezza.userservice.shared.constants;

public class Constants {

    //status
    public static final String PENDING = "PENDING";
    public static final String SUCCESS = "SUCCESS";
    public static final String FAILED = "FAILED";
    public static final String ACTIVE = "ACTIVE";
    public static final String REJECTED = "REJECTED";
    public static final String INACTIVE = "INACTIVE";
    public static final String USED = "USED";
    public static final String PENDING_VERIFICATION = "PENDING_VERIFICATION";
    public static final String BLOCKED = "BLOCKED";
    public static final String OTP_SENT = "OTP_SENT";
    public static final String OTP_VERIFIED = "OTP_VERIFIED";
    public static final String QUESTIONS_VERIFIED = "QUESTIONS_VERIFIED";
    public static final String DEACTIVATED = "DEACTIVATED";
    public static final String TOTP_REQUIRED = "TOTP_REQUIRED";


    //user types
    public static final String ADMIN = "ADMIN";
    public static final String CUSTOMER = "CUSTOMER";
    public static final String USERCODE = "USR";
    public static final String ADMIN_USER_CODE =  "AD";
    public static final String CUSTOMER_USER_CODE =  "CS";

    //dynamics code units
    public static final String KYCREQUEST = "KYCREQUEST";
    public static final String COLLATERALREQUEST = "Getloancollateral";
    public static final String LOANHISTORYREQUEST = "GetloanKYC";

    //channels
    public static final String SMS = "SMS";
    public static final String EMAIL = "EMAIL";
    public static final String APP = "APP";
    public static final String USSD = "USSD";

    //queues
    public static final String SMS_QUEUE = "mwananchigo.send.sms.queue";
    public static final String TELEGRAM_QUEUE = "mwananchigo.send.telegram.queue";
    public static final String SCORE_CARD_QUEUE = "mwananchigo.customer.score.card.queue";
    public static final String SCORE_CARD_RESULT_QUEUE = "mwananchigo.customer.score.card.result.queue";

    //permission scope
    public static final String GLOBAL_SCOPE = "GLOBAL";
    public static final String OWN_SCOPE = "OWN";
    public static final String TENANT_SCOPE = "TENANT";
    public static final String ASSIGNED_SCOPE = "ASSIGNED";

    //default roles
    public static final String DEFAULT_ADMIN_ROLE = "ADMIN";
    public static final String DEFAULT_CUSTOMER_ROLE = "ROLE_CUSTOMER";

    //otp contexts
    public static final String ACTIVATION_CONTEXT = "ACCOUNT_ACTIVATION";
    public static final String PASSWORD_RESET_CONTEXT = "PASSWORD_RESET";
    public static final String TOKEN_TYPE = "tokenType";
    public static final String TOKEN_TYPE_ACCESS = "ACCESS";
    public static final String TOKEN_TYPE_TOTP_CHALLENGE = "TOTP_CHALLENGE";

    //modules
    public static final String USER_MODULE = "USER";

    //endpoints
    public static final String ONBOARDING_ENDPOINT = "KYCREQUEST";
    public static final String COLLATERAL_CHECK_ENDPOINT = "Getloancollateral";
    public static final String LOAN_HISTORY_CHECK_ENDPOINT = "GetloanKYC";
    public static final String SCORE_CARD_ENDPOINT = "/api/calculate-limit";

    //actions
    public static final String CREATE_ACTION = "CREATE";
    public static final String READ_ACTION = "READ";
    public static final String UPDATE_ACTION = "UPDATE";
    public static final String DELETE_ACTION = "DELETE";
    public static final String UPDATE_PASSWORD = "UPDATE_PASSWORD";

    public static final String SCORE_CARD_SMS =
            "Congratulations %s,\nAs our Mwananchi Credit customer, you qualify for a Mobile Loan of up to KES. %s "
            + "Repayment period is 3 months. To get a limit, register by downloading our MwananchiGo App on playstore or dial *684#."
            + "\nMwananchi Credit, Investor In People.";

    public static final String SCORE_CARD_SMS_FAILED =
            "Dear %s,\nWe regret to inform you that we are currently unable to offer you a mobile loan at this time. "
                    + "Please try again later or contact our support team for assistance."
                    + "\nMwananchi Credit, Investor In People.";

    public static final String ACCOUNT_UNBLOCK_SMS =
            "Dear %s,\nYour MwananchiGo account has been successfully unblocked. "
                    + "Your temporary password is %s Please log in and change it immediately."
                    + "\nMwananchi Credit, Investor In People.";

    public static final String PIN_RESET_SMS =
            "Dear %s,\nYour MwananchiGo PIN has been successfully reset. "
                    + "Your temporary PIN is %s Please log in and change it immediately."
                    + "\nMwananchi Credit, Investor In People.";

    public static final String ADMIN_ACCOUNT_CREATED_SMS =
            "Dear %s,\nYour MwananchiGo admin account has been created successfully. "
                    + "Your username is %s and temporary password is %s Please log in and change it immediately."
                    + "\nMwananchi Credit, Investor In People.";
}
