package com.tezza.gatewayservice.saga.creditservice.mapper;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tezza.gatewayservice.saga.userservice.dto.ScoreCardDTO;
import com.tezza.gatewayservice.saga.userservice.dto.UserDTO;

public class ScoreCardMapper {

    private final ObjectMapper mapper = new ObjectMapper();

    public ScoreCardDTO map(String json) {
        try {
            JsonNode root = mapper.readTree(json);
            ScoreCardDTO dto = new ScoreCardDTO();

            // top-level IDs
            dto.setScoringId(root.path("scoring_id").asLong());
            dto.setComprehensiveScoringId(root.path("comprehensive_scoring_id").asLong());

            // CRB grade
            dto.setCrbGrade(root.path("crb_data").path("grade").asText(null));

            // limit calculation
            JsonNode limitCalc = root.path("limit_calculation");
            if (!limitCalc.isMissingNode()) {
                // direct fields
                if (limitCalc.has("LimitAmount")) {
                    dto.setLimitAmount(limitCalc.get("LimitAmount").decimalValue());
                }

                dto.setLimitCalculationStatus(limitCalc.path("Status").asText(null));
                dto.setLimitCalculationMessage(limitCalc.path("Message").asText(null));

                // logs → find TotalScore
                JsonNode logs = limitCalc.path("Logs");
                if (logs.isArray()) {
                    for (JsonNode log : logs) {
                        if ("TotalScore".equalsIgnoreCase(log.path("Parameter").asText())) {
                            dto.setTotalScore(log.path("Value").decimalValue());
                            break;
                        }
                    }
                }
            }

            // status (top-level)
            dto.setStatus(root.path("status").asText(null));

            // user mapping
            JsonNode userNode = root.path("original_data").path("user");
            if (!userNode.isMissingNode()) {
                UserDTO user = new UserDTO();
                user.setId(userNode.path("id").asLong());
                user.setFullNames(userNode.path("fullNames").asText());

                dto.setUser(user);
            }

            return dto;

        } catch (Exception e) {
            throw new RuntimeException("Error mapping JSON to ScoreCardDTO", e);
        }
    }
}
