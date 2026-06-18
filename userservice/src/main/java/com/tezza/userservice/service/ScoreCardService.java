package com.tezza.userservice.service;

import com.tezza.userservice.criteria.ScoreCardCriteria;
import com.tezza.userservice.dao.ScoreCardDao;
import com.tezza.userservice.dto.ScoreCardDTO;
import com.tezza.userservice.events.ScoreCardNotification;
import com.tezza.userservice.mapper.ScoreCardMapper;
import com.tezza.userservice.model.ScoreCard;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.specification.ScoreCardSpecification;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class ScoreCardService {
    private static final Logger log = LoggerFactory.getLogger(ScoreCardService.class);

    private final ScoreCardDao scoreCardDao;
    private final ScoreCardMapper scoreCardMapper;
    private final ApplicationEventPublisher eventPublisher;

    public ScoreCardService(ScoreCardDao scoreCardDao,
                            ScoreCardMapper scoreCardMapper,
                            ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
        this.scoreCardDao = scoreCardDao;
        this.scoreCardMapper = scoreCardMapper;
    }

    public ScoreCardDTO save(ScoreCardDTO scoreCardDTO) {
        log.info("ScoreCardService: save scoreCardDTO :{} ", scoreCardDTO);

        if(scoreCardDTO == null || scoreCardDTO.getUser() == null || scoreCardDTO.getUser().getId() == null) {
            log.error("User ID must be provided to save Score Card: {}", scoreCardDTO);
            throw new BadRequestException("User ID must be provided to save Score Card");
        }

        Optional<ScoreCard> existingScoreCard = scoreCardDao.findByUserId(scoreCardDTO.getUser().getId());
        if(existingScoreCard.isPresent()) {
            log.info("Score card already exists for user ID: {}, updating existing score card.", scoreCardDTO.getUser().getId());
            scoreCardDTO.setId(existingScoreCard.get().getId());
        } else {
            log.info("No existing score card found for user ID: {}, creating a new one.", scoreCardDTO.getUser().getId());
        }

        ScoreCard scoreCard = scoreCardMapper.toEntity(scoreCardDTO);
        scoreCard = scoreCardDao.save(scoreCard);

        sendScoreCardNotification(scoreCard.getUser().getId(), scoreCardDTO.getLimitAmount());
        return scoreCardMapper.toDto(scoreCard);
    }

    public void sendScoreCardNotification(Long userId, BigDecimal limitAmount) {
        log.info("Publishing ScoreCardNotification for user ID: {}", userId);

        ScoreCardNotification event = new ScoreCardNotification(userId, limitAmount);
        eventPublisher.publishEvent(event);
    }

    public Page<ScoreCardDTO> findByCriteria(ScoreCardCriteria criteria, Pageable pageable) {
        log.info("ScoreCardService: findByCriteria : {} ", criteria);

        return scoreCardDao.findAll(ScoreCardSpecification.byCriteria(criteria), pageable)
                .map(scoreCardMapper::toDto);
    }

    public ScoreCardDTO findById(Long id) {
        log.info("ScoreCardService: findById : {} ", id);

        ScoreCard scoreCard = scoreCardDao.findById(id)
                .orElseThrow(() -> {
                    log.error("Score Card not found with id: {}", id);
                    return new BadRequestException("Score Card not found with id: " + id);
                });

        return scoreCardMapper.toDto(scoreCard);
    }

    @Transactional()
    public ScoreCardDTO findByCustomerId(Long customerId) {
        log.info("ScoreCardService: findByCustomerId : {} ", customerId);

        ScoreCard scoreCard = scoreCardDao.findByUserId(customerId)
                .orElse(null);

        return scoreCardMapper.toDto(scoreCard);
    }
}
