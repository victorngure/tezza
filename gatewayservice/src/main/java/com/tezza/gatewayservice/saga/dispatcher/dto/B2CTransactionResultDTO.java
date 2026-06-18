package com.tezza.gatewayservice.saga.dispatcher.dto;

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
    }

    public static class ResultParameters {
        @JsonProperty("ResultParameter")
        private List<ResultParameter> ResultParameter;

        public List<ResultParameter> getResultParameter() { return ResultParameter; }
        public void setResultParameter(List<ResultParameter> resultParameter) { ResultParameter = resultParameter; }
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
    }

    public static class ReferenceData {
        @JsonProperty("ReferenceItem")
        private ReferenceItem ReferenceItem;

        public ReferenceItem getReferenceItem() { return ReferenceItem; }
        public void setReferenceItem(ReferenceItem referenceItem) { ReferenceItem = referenceItem; }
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
    }
}

