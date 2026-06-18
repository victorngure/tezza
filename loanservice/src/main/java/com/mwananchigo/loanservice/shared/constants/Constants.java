package com.mwananchigo.loanservice.shared.constants;

public class Constants {
    //statuses
    public static final String PENDING = "PENDING";
    public static final String PENDING_BOOKING = "PENDING_BOOKING";
    public static final String PENDING_DISBURSEMENT = "PENDING_DISBURSEMENT";
    public static final String DISBURSED = "DISBURSED";
    public static final String POSTED = "POSTED";
    public static final String SUCCESS = "SUCCESS";
    public static final String FAILED = "FAILED";
    public static final String ACTIVE = "ACTIVE";
    public static final String REJECTED = "REJECTED";
    public static final String INACTIVE = "INACTIVE";
    public static final String OVERDUE = "OVERDUE";
    public static final String CLOSED = "CLOSED";
    public static final String PAID = "PAID";
    public static final String PARTIALLY_PAID = "PARTIALLY_PAID";
    public static final String NOT_FOUND = "NOT_FOUND";

    //code units
    public static final String LOAN_APPLICATION = "LoanAppln";
    public static final String LOAN_TOP_UP_APPLICATION = "LoanApplnTopUp";
    public static final String LOAN_DISBURSEMENT_STATUS = "GetloanKYCAfterPosting";
    public static final String POST_LOAN_DISBURSEMENT = "GetloanKYCAfterPosting_Result";
    public static final String LOAN_SCHEDULE = "GetloanKYCLoanSchedule";
    public static final String LOAN_SCHEDULE_RESULT = "GetloanKYCLoanSchedule_Result";

    //charge types
    public static final String PROCESSING_FEE = "Processing Fee";
    public static final String INTEREST = "Interest";

    //loan application types
    public static final String NEW_LOAN = "NEW_LOAN";
    public static final String TOP_UP = "TOP_UP";

    //queues
    public static final String SMS_QUEUE = "mwananchigo.send.sms.queue";
    public static final String NOTIFICATION_QUEUE = "mwananchigo.send.notification.queue";
    public static final String TELEGRAM_QUEUE = "mwananchigo.send.telegram.queue";
    public static final String DEVICE_LOOKUP_QUEUE = "mwananchigo.device.lookup.queue";
    public static final String LOAN_REPAYMENT_REQUEST_QUEUE = "mwananchigo.loan.repayment.request.queue";
    public static final String LOAN_REPAYMENT_RESULT_QUEUE = "mwananchigo.loan.repayment.result.queue";
    public static final String SCORE_CARD_QUEUE = "mwananchigo.customer.score.card.queue";
    public static final String SCORE_CARD_RESULT_QUEUE = "mwananchigo.customer.score.card.result.queue";
    public static final String EXTERNAL_REPAYMENT_REQUEST_QUEUE = "mwananchigo.external.repayment.request";
    public static final String EXTERNAL_REPAYMENT_RESULT_QUEUE = "mwananchigo.external.repayment.result";

    //sms tempaltes
    public static final String LOAN_APPROVAL_SMS = "Dear %s,\nGreat news! Your loan request has been approved. KES %s has been sent to your M-Pesa. Thank you for choosing MwananchiGo.";
    public static final String LOAN_APPLICATION_FAILED_MESSAGE =
            "Loan application failed, please try again later. Mwananchi Credit, Investor in people.";
    public static final String LOAN_REPAYMENT_SMS =
            "Dear %s,\nWe acknowledge receipt of your payment of KES %s made on %s for MwananchiGo. "
                    + "Your new outstanding balance is KES %s. "
                    + "Thank you for your commitment and for walking this journey with us.\n"
                    + "\nMwananchi Credit, Investor In People.";

    //repayment reminder template codes
    public static final String REPAYMENT_REMINDER_TEMPLATE_BEFORE_DUE_DATE = "REPAYMENT_REMINDER_TEMPLATE_BEFORE_DUE_DATE";
    public static final String REPAYMENT_REMINDER_TEMPLATE_ON_DUE_DATE = "REPAYMENT_REMINDER_TEMPLATE_ON_DUE_DATE";
    public static final String REPAYMENT_REMINDER_TEMPLATE_AFTER_DUE_DATE = "REPAYMENT_REMINDER_TEMPLATE_AFTER_DUE_DATE";

    //repayment reminder sms templates
    public static final String LOAN_REPAYMENT_REMINDER_BEFORE_DUE_DATE_SMS =
            "Dear %s,\nYour loan installment of KES %s is due on %s. "
                    + "Please repay on time to keep your loan in good standing.\n"
                    + "\nMwananchi Credit, Investor In People.";
    public static final String LOAN_REPAYMENT_REMINDER_ON_DUE_DATE_SMS =
            "Dear %s,\nYour loan installment of KES %s is due today (%s). "
                    + "Please make payment today to avoid overdue charges.\n"
                    + "\nMwananchi Credit, Investor In People.";
    public static final String LOAN_REPAYMENT_REMINDER_AFTER_DUE_DATE_SMS =
            "Dear %s,\nYour loan installment of KES %s due on %s is overdue. "
                    + "Please repay as soon as possible.\n"
                    + "\nMwananchi Credit, Investor In People.";

}
