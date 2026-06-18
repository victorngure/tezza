package com.mwananchigo.dispatcher.queues.listener;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.mwananchigo.dispatcher.dto.C2BTransactionDTO;
import com.mwananchigo.dispatcher.dto.LoanRepaymentDTO;
import com.mwananchigo.dispatcher.service.C2BTransactionService;
import com.mwananchigo.dispatcher.shared.constants.Constants;
import com.mwananchigo.dispatcher.shared.exceptions.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LoanRepaymentRequest {
    private static final Logger log = LoggerFactory.getLogger(LoanRepaymentRequest.class);

    private final C2BTransactionService c2BTransactionService;

    public LoanRepaymentRequest(C2BTransactionService c2BTransactionService) {
        this.c2BTransactionService = c2BTransactionService;
    }

    @RabbitListener(queues = Constants.LOAN_REPAYMENT_REQUEST_QUEUE)
    public void handleLoanRepaymentRequest(LoanRepaymentDTO loanRepaymentDTO) {
        log.info("Received loan repayment request: {}", loanRepaymentDTO);

        if(loanRepaymentDTO == null
                || loanRepaymentDTO.getLoanReference() == null
                || loanRepaymentDTO.getAmount() == null
                || loanRepaymentDTO.getPhoneNumber() == null
                || loanRepaymentDTO.getRepaymentReference() == null) {
            log.error("Invalid loan repayment request received: {}", loanRepaymentDTO);
            return;
        }

        C2BTransactionDTO c2BTransactionDTO = new C2BTransactionDTO();

        c2BTransactionDTO.setBusinessReferenceNumber(loanRepaymentDTO.getLoanReference());
        c2BTransactionDTO.setAmount(loanRepaymentDTO.getAmount());
        c2BTransactionDTO.setMsisdn(loanRepaymentDTO.getPhoneNumber());
        c2BTransactionDTO.setTransactionReference(loanRepaymentDTO.getRepaymentReference());

        try {
            c2BTransactionService.populateFields(c2BTransactionDTO);
        } catch (BadRequestException e) {
            throw new RuntimeException(e);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
