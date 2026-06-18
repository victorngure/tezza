package com.mwananchigo.loanservice.scheduled;

import com.mwananchigo.loanservice.service.RepaymentReminderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class RepaymentReminderScheduler {
    private static final Logger log = LoggerFactory.getLogger(RepaymentReminderScheduler.class);

    private final RepaymentReminderService repaymentReminderService;

    public RepaymentReminderScheduler(RepaymentReminderService repaymentReminderService) {
        this.repaymentReminderService = repaymentReminderService;
    }

    @Scheduled(cron = "0 30 01 * * *", zone = "Africa/Nairobi")
    public void runDailyRepaymentReminders() {
        LocalDateTime start = LocalDateTime.now();
        log.info("Repayment reminder scheduler started at {}", start);
        try {
            repaymentReminderService.processDailyRepaymentReminders();
            log.info("Repayment reminder scheduler completed successfully at {}", LocalDateTime.now());
        } catch (Exception e) {
            log.error("Repayment reminder scheduler failed at {} with error: {}", LocalDateTime.now(), e.getMessage(), e);
        }
    }
}
