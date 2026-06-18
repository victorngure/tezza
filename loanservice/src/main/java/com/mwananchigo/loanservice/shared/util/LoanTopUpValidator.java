package com.mwananchigo.loanservice.shared.util;

import com.mwananchigo.loanservice.service.LoanContractService;
import com.mwananchigo.loanservice.shared.exceptions.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public final class LoanTopUpValidator {
    private static final Logger log = LoggerFactory.getLogger(LoanContractService.class);

    public static boolean isTopUpEligible(BigDecimal outStandingInterest, BigDecimal outstandingPrincipal, BigDecimal principalAmount) {
        if(outStandingInterest.compareTo(BigDecimal.ZERO) > 0 ||
                outstandingPrincipal.compareTo(principalAmount.divide(BigDecimal.valueOf(2))) > 0) {
            return false;
        }

        return true;
    }
}
