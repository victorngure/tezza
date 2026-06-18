package com.mwananchigo.dispatcher.integration.mpesa.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class C2BTransactionResultDTO {
    @JsonProperty("Body")
    private Body body;

    public Body getBody() {
        return body;
    }

    public void setBody(Body body) {
        this.body = body;
    }

    public static class Body {
        @JsonProperty("stkCallback")
        private StkCallback stkCallback;

        public StkCallback getStkCallback() {
            return stkCallback;
        }

        public void setStkCallback(StkCallback stkCallback) {
            this.stkCallback = stkCallback;
        }

        @Override
        public String toString() {
            return "Body{" +
                    "stkCallback=" + stkCallback +
                    '}';
        }
    }

    public static class StkCallback {
        @JsonProperty("MerchantRequestID")
        private String merchantRequestID;

        @JsonProperty("CheckoutRequestID")
        private String checkoutRequestID;

        @JsonProperty("ResultCode")
        private int resultCode;

        @JsonProperty("ResultDesc")
        private String resultDesc;

        @JsonProperty("CallbackMetadata")
        private CallbackMetadata callbackMetadata;

        public String getMerchantRequestID() { return merchantRequestID; }
        public void setMerchantRequestID(String merchantRequestID) { this.merchantRequestID = merchantRequestID; }
        public String getCheckoutRequestID() { return checkoutRequestID; }
        public void setCheckoutRequestID(String checkoutRequestID) { this.checkoutRequestID = checkoutRequestID; }
        public int getResultCode() { return resultCode; }
        public void setResultCode(int resultCode) { this.resultCode = resultCode; }
        public String getResultDesc() { return resultDesc; }
        public void setResultDesc(String resultDesc) { this.resultDesc = resultDesc; }
        public CallbackMetadata getCallbackMetadata() { return callbackMetadata; }
        public void setCallbackMetadata(CallbackMetadata callbackMetadata) { this.callbackMetadata = callbackMetadata; }

        @Override
        public String toString() {
            return "StkCallback{" +
                    "merchantRequestID='" + merchantRequestID + '\'' +
                    ", checkoutRequestID='" + checkoutRequestID + '\'' +
                    ", resultCode=" + resultCode +
                    ", resultDesc='" + resultDesc + '\'' +
                    ", callbackMetadata=" + callbackMetadata +
                    '}';
        }
    }

    public static class CallbackMetadata {
        @JsonProperty("Item")
        private List<Item> item;

        public List<Item> getItem() { return item; }
        public void setItem(List<Item> item) { this.item = item; }

        @Override
        public String toString() {
            return "CallbackMetadata{" +
                    "item=" + item +
                    '}';
        }
    }

    public static class Item {
        @JsonProperty("Name")
        private String name;

        @JsonProperty("Value")
        private Object value;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public Object getValue() { return value; }
        public void setValue(Object value) { this.value = value; }

        @Override
        public String toString() {
            return "Item{" +
                    "name='" + name + '\'' +
                    ", value=" + value +
                    '}';
        }
    }

    @Override
    public String toString() {
        return "C2BTransactionResultDTO{" +
                "body=" + body +
                '}';
    }
}
