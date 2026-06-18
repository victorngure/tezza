package com.mwananchigo.communicationservice.integrations.telegram.request;

import com.mwananchigo.communicationservice.integrations.telegram.dto.TelegramRequestDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class TelegramRequestBuilder {
    @Value("${telegram.group.id}")
    private String groupId;

    public TelegramRequestDTO build(String message) {
        TelegramRequestDTO requestDTO = new TelegramRequestDTO();

        requestDTO.setText(message);
        requestDTO.setChatId(groupId);

        return requestDTO;
    }
}
