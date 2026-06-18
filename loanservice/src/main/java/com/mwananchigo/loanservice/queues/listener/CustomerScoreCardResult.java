package com.mwananchigo.loanservice.queues.listener;

import com.mwananchigo.loanservice.dto.ScoreCardDTO;
import com.mwananchigo.loanservice.service.LoanContractService;
import com.mwananchigo.loanservice.shared.constants.Constants;
import com.mwananchigo.loanservice.shared.exceptions.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomerScoreCardResult {
    private static final Logger log = LoggerFactory.getLogger(CustomerScoreCardResult.class);

    private final LoanContractService loanContractService;

    public CustomerScoreCardResult(LoanContractService loanContractService) {
        this.loanContractService = loanContractService;
    }

    @RabbitListener(queues = Constants.SCORE_CARD_RESULT_QUEUE)
    public void handleGetCustomerScoreCard(ScoreCardDTO result) {
        log.info("Received SCORE_CARD_RESULT_QUEUE result: {}", result);

        if(result == null) {
            log.error("Invalid result received.");
            throw new BadRequestException("nvalid result received.");
        }

        loanContractService.updateScore(result);
    }
}
