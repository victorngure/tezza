package com.mwananchigo.dispatcher.queues.listener;

import com.mwananchigo.dispatcher.service.C2BTransactionService;
import com.mwananchigo.dispatcher.shared.constants.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;

@Configuration
public class ExternalRepaymentResult {
    private static final Logger log = LoggerFactory.getLogger(ExternalRepaymentResult.class);

    private final C2BTransactionService c2BTransactionService;

    public ExternalRepaymentResult(C2BTransactionService c2BTransactionService) {
        this.c2BTransactionService = c2BTransactionService;
    }

    @RabbitListener(queues = Constants.EXTERNAL_REPAYMENT_RESULT_QUEUE)
    public void handleExternalLoanRepayment(HashMap<String, String> loanRepaymentResult) {
        log.info("Received external loan repayment result : {}", loanRepaymentResult);

        c2BTransactionService.handleExternalRepaymentResult(loanRepaymentResult);
    }
}
