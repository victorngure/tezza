package com.mwananchigo.loanservice.queues.listener;

import com.mwananchigo.loanservice.dto.LoanContractDTO;
import com.mwananchigo.loanservice.dto.ScoreCardDTO;
import com.mwananchigo.loanservice.service.LoanContractService;
import com.mwananchigo.loanservice.shared.constants.Constants;
import com.mwananchigo.loanservice.shared.exceptions.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;

@Configuration
public class ExternalRepaymentRequest {
    private static final Logger log = LoggerFactory.getLogger(ExternalRepaymentRequest.class);

    private final LoanContractService loanContractService;

    public ExternalRepaymentRequest(LoanContractService loanContractService) {
        this.loanContractService = loanContractService;
    }

    @RabbitListener(queues = Constants.EXTERNAL_REPAYMENT_REQUEST_QUEUE)
    public void handleGetCustomerLoan(HashMap<String, String> externalRepaymentRequest) {
        if(externalRepaymentRequest.isEmpty() ||
                externalRepaymentRequest.get("nationalId").isEmpty() ||
                externalRepaymentRequest.get("amountPaid").isEmpty()) {
            log.error("External repayment request empty");
            return;
        }
        log.info("Received external repayment request for national id: {}", externalRepaymentRequest.get("nationalId"));
        loanContractService.handleExternalLoanRepayment(externalRepaymentRequest);
    }
}
