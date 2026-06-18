package com.mwananchigo.loanservice.queues.listener;

import com.mwananchigo.loanservice.dto.LoanContractDTO;
import com.mwananchigo.loanservice.dto.SmsDTO;
import com.mwananchigo.loanservice.service.LoanContractService;
import com.mwananchigo.loanservice.service.LoanDetailsRequestService;
import com.mwananchigo.loanservice.service.LoanRepaymentService;
import com.mwananchigo.loanservice.service.RepaymentScheduleService;
import com.mwananchigo.loanservice.shared.constants.Constants;
import com.mwananchigo.loanservice.shared.util.DateFormatter;
import com.mwananchigo.loanservice.shared.util.FirstWordExtractor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.AmqpRejectAndDontRequeueException;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.HashMap;

@Configuration
public class LoanRepaymentResult {
    private static final Logger log = LoggerFactory.getLogger(LoanRepaymentResult.class);

    private final Queue smsQueue;
    private final RabbitTemplate rabbitTemplate;
    private final LoanContractService loanContractService;
    private final LoanRepaymentService loanRepaymentService;
    private final RepaymentScheduleService repaymentScheduleService;
    private final LoanDetailsRequestService loanDetailsRequestService;

    public LoanRepaymentResult(
            Queue smsQueue,
            RabbitTemplate rabbitTemplate,
            LoanContractService loanContractService,
            LoanRepaymentService loanRepaymentService,
            RepaymentScheduleService repaymentScheduleService,
            LoanDetailsRequestService loanDetailsRequestService) {
        this.smsQueue = smsQueue;
        this.rabbitTemplate = rabbitTemplate;
        this.loanContractService = loanContractService;
        this.loanRepaymentService = loanRepaymentService;
        this.repaymentScheduleService = repaymentScheduleService;
        this.loanDetailsRequestService = loanDetailsRequestService;
    }

    @RabbitListener(queues = Constants.LOAN_REPAYMENT_RESULT_QUEUE)
    public void handleLoanRepaymentResult(HashMap<String, String> loanRepaymentResult) {
        log.info("Received loan repayment result event for account number: {}", loanRepaymentResult);

        if(loanRepaymentResult == null || loanRepaymentResult.isEmpty()) {
            log.error("Invalid loan account number received: {}", loanRepaymentResult);
            throw new AmqpRejectAndDontRequeueException("Invalid loan account number.");
        }

        String loanReference = loanRepaymentResult.get("loanReference");
        String amountPaid = loanRepaymentResult.get("amountPaid");
        String phoneNumber = loanRepaymentResult.get("phoneNumber");

        if(loanReference == null || loanReference.isEmpty()) {
            log.error("Invalid loan reference received: {}", loanReference);
            return;
        }

        LoanContractDTO loanContractDTO = loanContractService.findByLoanReference(loanReference);

        loanDetailsRequestService.prepareRequestForExistingLoan(loanContractDTO);
        loanRepaymentService.updateRepaymentStatus(loanRepaymentResult);
        repaymentScheduleService.updateRepayment(amountPaid, loanContractDTO.getId());

        sendSms(
                FirstWordExtractor.getFirstWord(loanContractDTO.getCustomerName()),
                amountPaid,
                DateFormatter.getDateTime(),
                loanContractDTO.getTotalOutstandingBalance().subtract(new BigDecimal(amountPaid)).toString(),
                phoneNumber
        );
    }

    public void sendSms(
            String firstName,
            String amount,
            String date,
            String balance,
            String phoneNumber) {
        log.info("Sending SMS to phone number: {}", phoneNumber);

        String message = String.format(
                Constants.LOAN_REPAYMENT_SMS,
                firstName,
                amount,
                date,
                balance
        );

        SmsDTO smsDTO = new SmsDTO();

        smsDTO.setMessage(message);
        smsDTO.setPhoneNumber(phoneNumber);

        rabbitTemplate.convertAndSend(smsQueue.getName(), smsDTO);
        log.info("Sent SMS to phone number: {}", phoneNumber);
    }
}
