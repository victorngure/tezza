package com.mwananchigo.dispatcher.integration.mpesa.response;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mwananchigo.dispatcher.integration.mpesa.dto.BalanceCallbackDTO;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class BalanceResponseBuilder {

    private static final DateTimeFormatter MPESA_TIME_FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    public BalanceCallbackDTO build(String jsonResponse) {

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(jsonResponse);
            JsonNode resultNode = root.path("Result");

            BalanceCallbackDTO dto = new BalanceCallbackDTO();

            // Top level mappings
            dto.setTransactionID(resultNode.path("TransactionID").asText());
            dto.setResultCode(resultNode.path("ResultCode").asInt());
            dto.setOriginatorConversationID(resultNode.path("OriginatorConversationID").asText());
            dto.setConversationID(resultNode.path("ConversationID").asText());
            dto.setResultDesc(resultNode.path("ResultDesc").asText());

            // Extract ResultParameters
            JsonNode parameters = resultNode
                    .path("ResultParameters")
                    .path("ResultParameter");

            for (JsonNode param : parameters) {
                String key = param.path("Key").asText();
                String value = param.path("Value").asText();

                if ("BOCompletedTime".equals(key)) {
                    dto.setCompletedTime(
                            LocalDateTime.parse(value, MPESA_TIME_FORMAT)
                    );
                }

                if ("AccountBalance".equals(key)) {
                    parseAccountBalances(value, dto);
                }
            }

            return dto;

        } catch (Exception e) {
            throw new RuntimeException("Failed to parse balance response", e);
        }
    }

    private void parseAccountBalances(String balanceString, BalanceCallbackDTO dto) {

        // Accounts separated by &
        String[] accounts = balanceString.split("&");

        for (String account : accounts) {

            // Format: AccountName|Currency|Available|Uncleared|Reserved|Extra
            String[] parts = account.split("\\|");

            if (parts.length < 3) continue;

            String accountName = parts[0];
            BigDecimal available = new BigDecimal(parts[2]);

            switch (accountName) {
                case "Working Account":
                    dto.setWorkingAccountAvailable(available);
                    break;
                case "Utility Account":
                    dto.setUtilityAccountAvailable(available);
                    break;
                case "Charges Paid Account":
                    dto.setChargesPaidAccountAvailable(available);
                    break;
                case "Merchant Account":
                    dto.setMerchantAccountAvailable(available);
                    break;
                default:
                    break;
            }
        }
    }
}

