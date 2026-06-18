package com.mwananchigo.dispatcher.integration.mpesa.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class B2CSuccessResponseDTO {
    @JsonProperty("ConversationID")
    private String ConversationID;

    @JsonProperty("OriginatorConversationID")
    private String OriginatorConversationID;

    @JsonProperty("ResponseCode")
    private String ResponseCode;

    @JsonProperty("ResponseDescription")
    private String ResponseDescription;

    public B2CSuccessResponseDTO() {
    }

    public B2CSuccessResponseDTO(String conversationID, String originatorConversationID, String responseCode, String responseDescription) {
        ConversationID = conversationID;
        OriginatorConversationID = originatorConversationID;
        ResponseCode = responseCode;
        ResponseDescription = responseDescription;
    }

    public String getConversationID() {
        return ConversationID;
    }

    public void setConversationID(String conversationID) {
        ConversationID = conversationID;
    }

    public String getOriginatorConversationID() {
        return OriginatorConversationID;
    }

    public void setOriginatorConversationID(String originatorConversationID) {
        OriginatorConversationID = originatorConversationID;
    }

    public String getResponseCode() {
        return ResponseCode;
    }

    public void setResponseCode(String responseCode) {
        ResponseCode = responseCode;
    }

    public String getResponseDescription() {
        return ResponseDescription;
    }

    public void setResponseDescription(String responseDescription) {
        ResponseDescription = responseDescription;
    }

    @Override
    public String toString() {
        return "MpesaSuccessResponseDTO{" +
                "ConversationID='" + ConversationID + '\'' +
                ", OriginatorConversationID='" + OriginatorConversationID + '\'' +
                ", ResponseCode='" + ResponseCode + '\'' +
                ", ResponseDescription='" + ResponseDescription + '\'' +
                '}';
    }
}
