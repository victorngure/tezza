package com.tezza.gatewayservice.saga.userservice.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.userservice.criteria.ScoreCardCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.ScoreCardDTO;
import com.tezza.gatewayservice.shared.constants.endpoints.UserServiceEndpoints;
import com.tezza.gatewayservice.shared.exceptions.BadRequestException;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.pagination.PagedResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tech.jhipster.service.filter.LongFilter;
import java.util.Map;

import static com.tezza.gatewayservice.shared.utils.RequestUtils.getStringObjectHashMap;

@Service
public class ScoreCardService {
    private static final Logger log = LoggerFactory.getLogger(ScoreCardService.class);

    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;
    private final ObjectMapper objectMapper;

    public ScoreCardService(
            BaseUrl baseUrl,
            HttpUtility httpUtility,
            ObjectMapper objectMapper) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
        this.objectMapper = objectMapper;
    }

    public GenericResponse findByCriteria(ScoreCardCriteria criteria, Pageable pageable) {
        log.info("ScoreCardService.findByCriteria(criteria, pageable)");

        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.SCORE_CARD, queryParams, GenericResponse.class);
    }

    public ScoreCardDTO getUserScoreCard(Long userId) {
        log.info("Fetching score card for user ID: {}", userId);
        ScoreCardCriteria criteria = new ScoreCardCriteria();

        LongFilter userIdFilter = new LongFilter();
        userIdFilter.setEquals(userId);
        criteria.setUserId(userIdFilter);

        GenericResponse response = findByCriteria(criteria, PageRequest.of(0, 1));
        if(response == null || response.getData() == null) {
            log.error("No score card found for user ID: {}", userId);
            throw new BadRequestException("No score card found for user ID: " + userId);
        }

        PagedResponse<ScoreCardDTO> scoreCardDTOS = objectMapper.convertValue(
                response.getData(),
                new TypeReference<PagedResponse<ScoreCardDTO>>() {}
        );

        if(scoreCardDTOS == null || scoreCardDTOS.getContent().isEmpty()) {
            log.error("No score card found for user ID: {}", userId);
            throw new BadRequestException("No score card found for user ID: " + userId);
        }

        log.info("Score card found for user ID: {}", userId);
        return scoreCardDTOS.getContent().get(0);
    }

    public GenericResponse save(ScoreCardDTO scoreCard) {
        log.info("Saving user score card : {}", scoreCard.getUser().getId());
        return httpUtility.sendSyncPostRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.SCORE_CARD, scoreCard, GenericResponse.class);
    }
}
