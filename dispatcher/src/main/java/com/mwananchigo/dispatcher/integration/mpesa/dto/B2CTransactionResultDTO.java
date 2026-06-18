package com.mwananchigo.dispatcher.integration.mpesa.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class B2CTransactionResultDTO {
    @JsonProperty("Result")
    private Result result;

    public Result getResult() {
        return result;
    }

    public void setResult(Result result) {
        this.result = result;
    }

    public static class Result {
        @JsonProperty("ResultType")
        private int ResultType;

        @JsonProperty("ResultCode")
        private int ResultCode;

        @JsonProperty("ResultDesc")
        private String ResultDesc;

        @JsonProperty("OriginatorConversationID")
        private String OriginatorConversationID;

        @JsonProperty("ConversationID")
        private String ConversationID;

        @JsonProperty("TransactionID")
        private String TransactionID;

        @JsonProperty("ResultParameters")
        private ResultParameters ResultParameters;

        @JsonProperty("ReferenceData")
        private ReferenceData ReferenceData;

        // Getters and setters
        public int getResultType() { return ResultType; }
        public void setResultType(int resultType) { ResultType = resultType; }
        public int getResultCode() { return ResultCode; }
        public void setResultCode(int resultCode) { ResultCode = resultCode; }
        public String getResultDesc() { return ResultDesc; }
        public void setResultDesc(String resultDesc) { ResultDesc = resultDesc; }
        public String getOriginatorConversationID() { return OriginatorConversationID; }
        public void setOriginatorConversationID(String originatorConversationID) { OriginatorConversationID = originatorConversationID; }
        public String getConversationID() { return ConversationID; }
        public void setConversationID(String conversationID) { ConversationID = conversationID; }
        public String getTransactionID() { return TransactionID; }
        public void setTransactionID(String transactionID) { TransactionID = transactionID; }
        public ResultParameters getResultParameters() { return ResultParameters; }
        public void setResultParameters(ResultParameters resultParameters) { ResultParameters = resultParameters; }
        public ReferenceData getReferenceData() { return ReferenceData; }
        public void setReferenceData(ReferenceData referenceData) { ReferenceData = referenceData; }

        @Override
        public String toString() {
            return "Result{" +
                    "ResultType=" + ResultType +
                    ", ResultCode=" + ResultCode +
                    ", ResultDesc='" + ResultDesc + '\'' +
                    ", OriginatorConversationID='" + OriginatorConversationID + '\'' +
                    ", ConversationID='" + ConversationID + '\'' +
                    ", TransactionID='" + TransactionID + '\'' +
                    ", ResultParameters=" + ResultParameters +
                    ", ReferenceData=" + ReferenceData +
                    '}';
        }
    }

    public static class ResultParameters {
        @JsonProperty("ResultParameter")
        private List<ResultParameter> ResultParameter;

        public List<ResultParameter> getResultParameter() { return ResultParameter; }
        public void setResultParameter(List<ResultParameter> resultParameter) { ResultParameter = resultParameter; }

        @Override
        public String toString() {
            return "ResultParameters{" +
                    "ResultParameter=" + ResultParameter +
                    '}';
        }
    }

    public static class ResultParameter {
        @JsonProperty("Key")
        private String Key;

        @JsonProperty("Value")
        private Object Value;

        public String getKey() { return Key; }
        public void setKey(String key) { Key = key; }
        public Object getValue() { return Value; }
        public void setValue(Object value) { Value = value; }

        @Override
        public String toString() {
            return "ResultParameter{" +
                    "Key='" + Key + '\'' +
                    ", Value=" + Value +
                    '}';
        }
    }

    public static class ReferenceData {
        @JsonProperty("ReferenceItem")
        private ReferenceItem ReferenceItem;

        public ReferenceItem getReferenceItem() { return ReferenceItem; }
        public void setReferenceItem(ReferenceItem referenceItem) { ReferenceItem = referenceItem; }

        @Override
        public String toString() {
            return "ReferenceData{" +
                    "ReferenceItem=" + ReferenceItem +
                    '}';
        }
    }

    public static class ReferenceItem {
        @JsonProperty("Key")
        private String Key;

        @JsonProperty("Value")
        private String Value;

        public String getKey() { return Key; }
        public void setKey(String key) { Key = key; }
        public String getValue() { return Value; }
        public void setValue(String value) { Value = value; }

        @Override
        public String toString() {
            return "ReferenceItem{" +
                    "Key='" + Key + '\'' +
                    ", Value='" + Value + '\'' +
                    '}';
        }
    }

    @Override
    public String toString() {
        return "B2CTransactionResultDTO{" +
                "result=" + result +
                '}';
    }
}

