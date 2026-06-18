package com.mwananchigo.loanservice.scheduled;

import com.mwananchigo.loanservice.service.LoanContractService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class LoanStatusScheduler {
    private static final Logger log = LoggerFactory.getLogger(LoanStatusScheduler.class);

    private final LoanContractService loanContractService;

    public LoanStatusScheduler(LoanContractService loanContractService) {
        this.loanContractService = loanContractService;
    }

    @Scheduled(cron = "0 0 01 * * *", zone = "Africa/Nairobi")
    public void runDailyAtMidnight() {
        LocalDateTime start = LocalDateTime.now();
        log.info("Loan status scheduler started at {}", start);
        try {
            loanContractService.updateActiveAndOverdueLoanStatuses();
            log.info("Loan status scheduler completed successfully at {}", LocalDateTime.now());
        } catch (Exception e) {
            log.error("Loan status scheduler failed at {} with error: {}", LocalDateTime.now(), e.getMessage(), e);
        }
    }
}
