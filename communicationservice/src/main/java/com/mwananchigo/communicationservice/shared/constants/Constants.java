package com.mwananchigo.communicationservice.shared.constants;

public class Constants {

    public static final String PENDING = "PENDING";
    public static final String DELIVERED = "DELIVERED";
    public static final String FAILED = "FAILED";
    public static final String PROCESSING = "PROCESSING";
    public static final String UNREAD = "UNREAD";

    //queues
    public static final String SMS_QUEUE = "mwananchigo.send.sms.queue";
    public static final String TELEGRAM_QUEUE = "mwananchigo.send.telegram.queue";
    public static final String FIREBASE_QUEUE = "mwananchigo.send.notification.queue";

    //channels
    public static final String SMS_CHANNEL = "SMS";
    public static final String TELEGRAM_CHANNEL = "TELEGRAM";
    public static final String FCM_CHANNEL = "FCM";

    public static final String MANUAL = "MANUAL";
    public static final String AUTO = "AUTO";

    public static final String SMS_ENDPOINT = "/v3/BulkSMS/api/create";
    public static final String TELEGRAM_ENDPOINT = "/sendMessage";
    public static final String FIREBASE_SCOPE = "https://www.googleapis.com/auth/firebase.messaging";
    public static final String FIREBASE_BASE_URL = "https://fcm.googleapis.com/v1/projects/";
}
