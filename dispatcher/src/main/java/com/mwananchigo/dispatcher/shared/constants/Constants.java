package com.mwananchigo.dispatcher.shared.constants;

public class Constants {
    //status
    public static final String PENDING = "PENDING";
    public static final String SUCCESS = "SUCCESS";
    public static final String FAILED = "FAILED";
    public static final String PROCESSING = "PROCESSING";
    public static final String RECEIVED = "RECEIVED";
    public static final String UNMATCHED = "UNMATCHED";
    public static final String RECONCILING = "RECONCILING";
    public static final String RECONCILING_FAILED = "RECONCILING_FAILED";
    public static final String OVERPAYMENT = "OVERPAYMENT";
    public static final String NOT_FOUND = "NOT_FOUND";

    public static final String APP_ORIGIN = "APP";
    public static final String EXTERNAL_ORIGIN = "EXTERNAL";
    //url
    public static final String MPESA_AUTH_ENDPOINT = "/oauth/v1/generate?grant_type=client_credentials";
    public static final String MPESA_B2C_ENDPOINT = "/mpesa/b2c/v3/paymentrequest";
    public static final String MPESA_C2B_ENDPOINT = "/mpesa/stkpush/v1/processrequest";
    public static final String MPESA_REGISTER_URL = "/mpesa/c2b/v1/registerurl";
    public static final String MPESA_ACCOUNT_BALANCE_URL = "/mpesa/accountbalance/v1/query";

    //others
    public static final String MPESA_B2C_REMARKS = "Mwananchigo B2C Transaction";
    public static final String MPESA_B2C_COMMAND_ID = "BusinessPayment";

    public static final String MPESA_C2B_REMARKS = "Mwananchigo C2B Transaction";
    public static final String MPESA_C2B_COMMAND_ID = "CustomerPayBillOnline";

    public static final String MPESA_BALANCE_COMMAND_ID = "AccountBalance";
    public static final String MPESA_BALANCE_IDENTIFIER_TYPE = "4";
    public static final String MPESA_BALANCE_REMARKS = "Mwananchigo Balance Inquiry";

    //codeunits
    public static final String B2C_PAYBILL = "B2CPAYBILL";
    public static final String B2C_PAYBILL_RESULT = "UpdateB2CPAYBILL";
    public static final String C2B_PAYBILL_RESULT = "InsertPaybill";

    //queues
    public static final String LOAN_REPAYMENT_REQUEST_QUEUE = "mwananchigo.loan.repayment.request.queue";
    public static final String LOAN_REPAYMENT_RESULT_QUEUE = "mwananchigo.loan.repayment.result.queue";
    public static final String TELEGRAM_QUEUE = "mwananchigo.send.telegram.queue";
    public static final String EXTERNAL_REPAYMENT_REQUEST_QUEUE = "mwananchigo.external.repayment.request";
    public static final String EXTERNAL_REPAYMENT_RESULT_QUEUE = "mwananchigo.external.repayment.result";
}
