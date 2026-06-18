package com.tezza.gatewayservice.shared.constants;

public class Constants {
    //status
    public static final String PENDING = "PENDING";
    public static final String SUCCESS = "SUCCESS";
    public static final String FAILED = "FAILED";
    public static final String ACTIVE = "ACTIVE";
    public static final String APPROVED = "APPROVED";
    public static final String EXECUTED = "EXECUTED";
    public static final String CANCELLED = "CANCELLED";
    public static final String REJECTED = "REJECTED";
    public static final String INACTIVE = "INACTIVE";
    public static final String REVOKED = "REVOKED";
    public static final String USED = "USED";
    public static final String PENDING_VERIFICATION = "PENDING_VERIFICATION";
    public static final String IN_PROGRESS = "IN_PROGRESS";
    public static final String IN_STORE= "In-Store";
    public static final String APPROVED_COLLATERAL_STATUS= "Approved";

    //channels
    public static final String SMS = "SMS";
    public static final String EMAIL = "EMAIL";
    public static final String APP = "APP";
    public static final String USSD = "USSD";
    public static final String FCM = "FCM";

    //queues
    public static final String SMS_QUEUE = "mwananchigo.send.sms.queue";
    public static final String NOTIFICATION_QUEUE = "mwananchigo.send.notification.queue";
    public static final String TELEGRAM_QUEUE = "mwananchigo.send.telegram.queue";
    public static final String DEVICE_LOOKUP_QUEUE = "mwananchigo.device.lookup.queue";
    public static final String AUDIT_QUEUE = "mwananchigo.audit.queue";

    //notifications
    public static final String LOAN_APPLICATION_FAILED_MESSAGE =
            "Dear Client, \nYour loan application has failed, please try again later. Mwananchi Credit, Investor in people.";
    public static final String LOAN_APPLICATION_APPROVED_MESSAGE =
            "Dear Client, \nYour loan application has been approved and is being processed. Mwananchi Credit, Investor in people.";
    public static final String LOAN_APPLICATION_REJECTED_MESSAGE =
            "Dear Client, \nYour loan application has been rejected, please try again later. Mwananchi Credit, Investor in people.";

    //user types
    public static final String CUSTOMER = "CUSTOMER";
    public static final String ADMIN = "ADMIN";
    public static final String TOKEN_TYPE_TOTP_CHALLENGE = "TOTP_CHALLENGE";

    //maker checker operation keys
    public static final String USER_CREATE_KEY = "USER_CREATE";
    public static final String USER_CREATE_ADMIN_KEY = "USER_CREATE_ADMIN";

    //http methods
    public static final String HTTP_POST = "POST";
    public static final String HTTP_PUT = "PUT";
    public static final String HTTP_PATCH = "PATCH";
    public static final String HTTP_DELETE = "DELETE";

    //downstream service
    public static final String USER_SERVICE = "USER_SERVICE";
    public static final String PRODUCT_SERVICE = "PRODUCT_SERVICE";
    public static final String COMMUNICATION_SERVICE = "COMMUNICATION_SERVICE";
    public static final String LOAN_SERVICE = "LOAN_SERVICE";
    public static final String CREDIT_SERVICE = "CREDIT_SERVICE";
    public static final String DISPATCHER_SERVICE = "DISPATCHER_SERVICE";
}
