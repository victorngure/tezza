package com.mwananchigo.communicationservice.integrations.vaspro.dto;

public class SMSResponseDTO {

    private String code;
    private String statusDescription;
    private DataWrapper data;

    public SMSResponseDTO() {
    }

    public SMSResponseDTO(String code, String statusDescription, DataWrapper data) {
        this.code = code;
        this.statusDescription = statusDescription;
        this.data = data;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getStatusDescription() {
        return statusDescription;
    }

    public void setStatusDescription(String statusDescription) {
        this.statusDescription = statusDescription;
    }

    public DataWrapper getData() {
        return data;
    }

    public void setData(DataWrapper data) {
        this.data = data;
    }

    // ================== Nested Classes ==================

    public static class DataWrapper {

        private int code;
        private String message;
        private SMSDataWrapper data;

        public DataWrapper() {
        }

        public DataWrapper(int code, String message, SMSDataWrapper data) {
            this.code = code;
            this.message = message;
            this.data = data;
        }

        public int getCode() {
            return code;
        }

        public void setCode(int code) {
            this.code = code;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public SMSDataWrapper getData() {
            return data;
        }

        public void setData(SMSDataWrapper data) {
            this.data = data;
        }
    }

    public static class SMSDataWrapper {

        private String remaining_balance;
        private String remaining_bonus;
        private SmsData sms_data;
        private SmsReporting sms_reporting;

        public SMSDataWrapper() {
        }

        public SMSDataWrapper(String remaining_balance, String remaining_bonus,
                              SmsData sms_data, SmsReporting sms_reporting) {
            this.remaining_balance = remaining_balance;
            this.remaining_bonus = remaining_bonus;
            this.sms_data = sms_data;
            this.sms_reporting = sms_reporting;
        }

        public String getRemaining_balance() {
            return remaining_balance;
        }

        public void setRemaining_balance(String remaining_balance) {
            this.remaining_balance = remaining_balance;
        }

        public String getRemaining_bonus() {
            return remaining_bonus;
        }

        public void setRemaining_bonus(String remaining_bonus) {
            this.remaining_bonus = remaining_bonus;
        }

        public SmsData getSms_data() {
            return sms_data;
        }

        public void setSms_data(SmsData sms_data) {
            this.sms_data = sms_data;
        }

        public SmsReporting getSms_reporting() {
            return sms_reporting;
        }

        public void setSms_reporting(SmsReporting sms_reporting) {
            this.sms_reporting = sms_reporting;
        }
    }

    public static class SmsData {

        private String campaign_id;
        private String cost;
        private String correlators;

        public SmsData() {
        }

        public SmsData(String campaign_id, String cost, String correlators) {
            this.campaign_id = campaign_id;
            this.cost = cost;
            this.correlators = correlators;
        }

        public String getCampaign_id() {
            return campaign_id;
        }

        public void setCampaign_id(String campaign_id) {
            this.campaign_id = campaign_id;
        }

        public String getCost() {
            return cost;
        }

        public void setCost(String cost) {
            this.cost = cost;
        }

        public String getCorrelators() {
            return correlators;
        }

        public void setCorrelators(String correlators) {
            this.correlators = correlators;
        }
    }

    public static class SmsReporting {

        private int total_submitted;
        private int success;
        private int failed;

        public SmsReporting() {
        }

        public SmsReporting(int total_submitted, int success, int failed) {
            this.total_submitted = total_submitted;
            this.success = success;
            this.failed = failed;
        }

        public int getTotal_submitted() {
            return total_submitted;
        }

        public void setTotal_submitted(int total_submitted) {
            this.total_submitted = total_submitted;
        }

        public int getSuccess() {
            return success;
        }

        public void setSuccess(int success) {
            this.success = success;
        }

        public int getFailed() {
            return failed;
        }

        public void setFailed(int failed) {
            this.failed = failed;
        }
    }
}
