package com.mwananchigo.communicationservice.integrations.vaspro.request;

import com.mwananchigo.communicationservice.integrations.vaspro.dto.SMSRequestDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SMSRequestBuilder {
    @Value("${vas.pro.api.key}")
    private String apiKey;

    @Value("${vas.pro.sender.id}")
    private String senderId;

    @Value("${vas.pro.callback.url}")
    private String callbackUrl;

    public SMSRequestDTO build(String phoneNumber, String message) {
        SMSRequestDTO SMSRequestDTO = new SMSRequestDTO();

        SMSRequestDTO.setApiKey(apiKey);
        SMSRequestDTO.setShortCode(senderId);
        SMSRequestDTO.setMessage(message);
        SMSRequestDTO.setRecipient(phoneNumber);
        SMSRequestDTO.setCallbackURL(callbackUrl);
        SMSRequestDTO.setEnqueue(0);

        return SMSRequestDTO;
    }
}
