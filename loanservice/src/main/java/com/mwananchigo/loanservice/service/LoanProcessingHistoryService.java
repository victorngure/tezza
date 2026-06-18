package com.mwananchigo.loanservice.service;

import com.mwananchigo.loanservice.dto.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanProcessingHistoryService {
    private static final Logger log = LoggerFactory.getLogger(LoanProcessingHistoryService.class);

    private final LoanBookingRequestService loanBookingRequestService;
    private final LoanTopupRequestService loanTopupRequestService;
    private final LoanDetailsRequestService loanDetailsRequestService;
    private final RepaymentScheduleRequestService repaymentScheduleRequestService;

    public LoanProcessingHistoryService(LoanBookingRequestService loanBookingRequestService,
                                        LoanTopupRequestService loanTopupRequestService,
                                        LoanDetailsRequestService loanDetailsRequestService,
                                        RepaymentScheduleRequestService repaymentScheduleRequestService) {
        this.loanBookingRequestService = loanBookingRequestService;
        this.loanTopupRequestService = loanTopupRequestService;
        this.loanDetailsRequestService = loanDetailsRequestService;
        this.repaymentScheduleRequestService = repaymentScheduleRequestService;
    }

    public LoanProcessingHistoryDTO get(String loanReference) {
        log.info("Getting loan processing history for loan reference: {}", loanReference);

        LoanProcessingHistoryDTO processingHistoryDTO = new LoanProcessingHistoryDTO();

        processingHistoryDTO.setLoanBookingRequest(loanBookingRequestService.findByLoanReference(loanReference));
        processingHistoryDTO.setLoanTopupRequest(loanTopupRequestService.findByLoanReference(loanReference));
        processingHistoryDTO.setLoanDetailsRequest(loanDetailsRequestService.findLatestByLoanReference(loanReference));
        processingHistoryDTO.setRepaymentScheduleRequest(repaymentScheduleRequestService.findByLoanReference(loanReference));


        return processingHistoryDTO;
    }
}
