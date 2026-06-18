package com.tezza.userservice.queues;

import com.tezza.userservice.dto.ScoreCardDTO;
import com.tezza.userservice.service.ScoreCardService;
import com.tezza.userservice.shared.constants.Constants;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;

@Configuration
public class CustomerScoreCard {
    private static final Logger log = LoggerFactory.getLogger(CustomerScoreCard.class);

    private final RabbitTemplate rabbitTemplate;
    private final ScoreCardService scoreCardService;
    private final Queue customerScoreCardResultQueue;

    public CustomerScoreCard(
            RabbitTemplate rabbitTemplate,
            ScoreCardService scoreCardService, Queue customerScoreCardResultQueue) {
        this.rabbitTemplate = rabbitTemplate;
        this.scoreCardService = scoreCardService;
        this.customerScoreCardResultQueue = customerScoreCardResultQueue;
    }

    @RabbitListener(queues = Constants.SCORE_CARD_QUEUE)
    public void handleCustomerScoreCard(HashMap <String, Long> message) {
        log.info("Retrieving score card for : {}", message);

        if(message == null) {
            log.error("Invalid message received");
            throw new BadRequestException("Invalid message received");
        }

        Long customerId = message.get("customerId");
        Long loanContractId = message.get("loanContractId");

        if(customerId == null || loanContractId == null) {
            log.error("Invalid data received: {}", message);
            throw new BadRequestException("Invalid data received.");
        }

        ScoreCardDTO scoreCardDTO = scoreCardService.findByCustomerId(customerId);

        if(scoreCardDTO == null) {
            log.error("No score card found for customer ID: {}", customerId);
            throw new BadRequestException("No score card found for customer ID: " + customerId);
        }

        log.info("Retrieved score card for customer ID {}: {}", customerId, scoreCardDTO);

        sendCustomerScoreCardResult(scoreCardDTO, loanContractId);
    }

    public void sendCustomerScoreCardResult(ScoreCardDTO scoreCardDTO, Long loanContractId) {
        log.info("Sending score card result: {}", scoreCardDTO);

        //saved loan contract id in scoringId field to avoid creating a new dto to handle it :)
        scoreCardDTO.setScoringId(loanContractId);
        rabbitTemplate.convertAndSend(customerScoreCardResultQueue.getName(), scoreCardDTO);
    }
}
