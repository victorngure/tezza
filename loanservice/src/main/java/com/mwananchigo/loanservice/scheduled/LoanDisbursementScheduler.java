package com.mwananchigo.loanservice.scheduled;

import com.mwananchigo.loanservice.mapper.LoanApplicationMapper;
import com.mwananchigo.loanservice.model.LoanApplication;
import com.mwananchigo.loanservice.service.LoanApplicationService;
import com.mwananchigo.loanservice.service.LoanDetailsRequestService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

@Component
public class LoanDisbursementScheduler {
    private static final Logger log = LoggerFactory.getLogger(LoanDisbursementScheduler.class);

    private final LoanApplicationMapper loanApplicationMapper;
    private final LoanApplicationService loanApplicationService;
    private final LoanDetailsRequestService loanDetailsRequestService;

    public LoanDisbursementScheduler(
            LoanApplicationMapper loanApplicationMapper,
            LoanApplicationService loanApplicationService,
            LoanDetailsRequestService loanDetailsRequestService) {
        this.loanApplicationMapper = loanApplicationMapper;
        this.loanApplicationService = loanApplicationService;
        this.loanDetailsRequestService = loanDetailsRequestService;
    }

    @Scheduled(cron = "0 * * * * ?")
    public void runEveryMinute() {
        log.info("Running disbursement status check (every minute) at {}", LocalDateTime.now());

        List<LoanApplication> pendingDisbursements = loanApplicationService.getPendingDisbursements();

        if(pendingDisbursements.isEmpty()) {
            log.info("No pending disbursements to check.");
            return;
        }

        log.info("Retrieved {} pending disbursements", pendingDisbursements.size());
        processPendingDisbursements(pendingDisbursements);
    }

    public void processPendingDisbursements(List<LoanApplication> loanApplications) {
        log.info("Processing pending disbursements for {} applications", loanApplications.size());

        int threadCount = Math.min(10, loanApplications.size());
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);

        for (LoanApplication loanApplication : loanApplications) {
            executor.submit(() -> {
                try {
                    loanApplication.setStatusCheckAttempts(loanApplication.getStatusCheckAttempts() + 1);
                    loanApplicationService.update(loanApplication.getId(), loanApplicationMapper.toDto(loanApplication));

                    loanDetailsRequestService.prepareRequest(loanApplication);

                } catch (Exception e) {
                    log.error("Error checking loan application {}: {}", loanApplication.getLoanApplicationReference(), e.getMessage());
                }
            });
        }

        // Cleanly shut down thread pool
        executor.shutdown();
        try {
            // Wait up to 10 minutes for all tasks to finish
            if (!executor.awaitTermination(10, TimeUnit.MINUTES)) {
                log.warn("Timeout reached before processing all invoices.");
                executor.shutdownNow(); // force stop remaining tasks
            }
        } catch (InterruptedException e) {
            log.error("Invoice processing interrupted.", e);
            executor.shutdownNow();
            Thread.currentThread().interrupt(); // preserve interrupt status
        }
    }
}
