package com.tezza.gatewayservice.saga.ussdservice.service;

import com.tezza.gatewayservice.saga.ussdservice.dto.PinValidationResult;
import com.tezza.gatewayservice.saga.ussdservice.model.UssdSession;
import com.tezza.gatewayservice.shared.generic.GenericResponse;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;
import java.util.Objects;

import com.tezza.gatewayservice.shared.utils.UssdInputTempData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Component
public class UssdHandler {
    private final Logger logger = LoggerFactory.getLogger(UssdHandler.class);

    private final UssdSessionManager sessionManager;
    private final UssdMenuService menuService;
    private final UssdOnboardingService ussdOnboardingService;
    private final UssdLoanService loanService;
    private final UssdAuthService pinService;
    private final UssdInputTempData ussdInputTempData;

    public UssdHandler(UssdSessionManager sessionManager,
                       UssdMenuService menuService,
                       UssdOnboardingService ussdOnboardingService,
                       UssdLoanService loanService,
                       UssdAuthService pinService,
                       UssdInputTempData ussdInputTempData
    ) {
        this.sessionManager = sessionManager;
        this.menuService = menuService;
        this.ussdOnboardingService = ussdOnboardingService;
        this.loanService = loanService;
        this.pinService = pinService;
        this.ussdInputTempData = ussdInputTempData;
    }

    // Returns null if the string is null/empty/invalid
    private BigDecimal parseAmountNullable(String s) {
        if (s == null || s.isEmpty()) return null;
        try {
            return BigDecimal.valueOf(Long.parseLong(s));
        } catch (NumberFormatException e) {
            return null;
        }
    }


    // Existing user flow entry point.
    public String processExisting(String sessionId, String msisdn, String input, String expiryPeriod, String token) {
        UssdSession session = sessionManager.getOrSaveSession(sessionId, msisdn, expiryPeriod);

        // if the session is expired or already ended, immediately end the session and return END
        LocalDateTime now = LocalDateTime.now(ZoneOffset.UTC);
        boolean isExpired = session.getExpiresAt() != null && session.getExpiresAt().isBefore(now);
        boolean isEndedState = "END".equalsIgnoreCase(session.getCurrentState());

        if (isExpired || isEndedState) {
            // session marked as END in history/current state
            sessionManager.updateSession(session, "END");
            return menuService.okExit();
        }

        String state = session.getCurrentState();
        if (state == null || state.equals("START")) {
            sessionManager.updateSession(session, "WELCOME");
            return menuService.welcome();
        }

        // User Welcome menu
        switch (state) {
            case "WELCOME" -> {
                if ("1".equals(input)) {
                    // initialize remaining attempts to 3 when prompting for PIN
                    ussdInputTempData.setTempValue(session, "PinRtry", "3");
                    sessionManager.updateSession(session, "PIN_PROMPT");
                    return menuService.pinPrompt();
                } else {
                    sessionManager.updateSession(session, "END");
                    return menuService.okExit();
                }
            }
            case "PIN_PROMPT" -> {
                // ensure attempts counter exists
                String attemptsStr = ussdInputTempData.getTempValue(session, "PinRtry");
                int attempts = 3;
                if (attemptsStr != null && !attemptsStr.isEmpty()) {
                    try {
                        attempts = Integer.parseInt(attemptsStr);
                    } catch (NumberFormatException ignored) {
                    }
                } else {
                    // initialize if missing
                    ussdInputTempData.setTempValue(session, "PinRtry", "3");
                    sessionManager.updateSession(session, "PIN_PROMPT");
                    return menuService.pinPrompt();
                }
                //Validating Pin
                PinValidationResult validatePinResult = pinService.validatePin(session, input);

                // User Pin Input
                if (validatePinResult.isSuccess()) {
                    if (!validatePinResult.isResetPassword()) {
                        if (!loanService.getScoreCard(session.getTempData(), session)) {
                            sessionManager.updateSession(session, "SCORE_MENU");
                            return menuService.scoreCardMessage();
                        } else {
                            sessionManager.updateSession(session, "MAIN_MENU");
                            return menuService.mainMenu();
                        }
                    } else {
                        sessionManager.updateSession(session, "CHANGE_PIN");
                        return menuService.enterOldPin();
                    }
                } else {
                    if (validatePinResult.getMessage().equals("Invalid username or password")) {
                        attempts -= 1;
                        if (attempts > 0) {
                            // store remaining attempts and re-prompt showing remaining count
                            ussdInputTempData.setTempValue(session, "PinRtry", String.valueOf(attempts));
                            sessionManager.updateSession(session, "PIN_PROMPT");
                            return menuService.pinPromptWithAttempts(attempts);
                        } else {
                            // exhausted attempts -> end session
                            sessionManager.updateSession(session, "END");
                            return menuService.tooManyAttempts();
                        }
                    } else {
                        sessionManager.updateSession(session, "ACCOUNT_BLOCKED");
                        return menuService.blockedAccount(validatePinResult.getMessage());
                    }
                }
            }
            case "PIN_INVALID" -> {
                if ("1".equals(input)) {
                    sessionManager.updateSession(session, "PIN_PROMPT");
                    return menuService.pinPrompt();
                } else {
                    sessionManager.updateSession(session, "END");
                    return menuService.okExit();
                }
            }

            // MAIN_MENU navigation
            case "MAIN_MENU" -> {
                switch (input) {
                    case "1":
                        // Request Loan
                        sessionManager.updateSession(session, "REQUEST_LOAN_START");
                        return handleRequestLoanStart(session, msisdn);
                    case "2":
                        //Top UpLoan
                        sessionManager.updateSession(session, "TOPUP_START");
                        return handleTopUpStart(session, msisdn);
                    case "3":
                        //Repay Loan
                        sessionManager.updateSession(session, "REPAY_START");
                        return handleRepayStart(session, msisdn);
                    case "4":
                        //Check Loan Balanace
                        sessionManager.updateSession(session, "REPAY_START");
                        return handleRepayStart(session, msisdn); // or use a specific message
                    case "5":
                        //Check Loan Limit
                        BigDecimal limit = loanService.getLoanLimit(Long.valueOf(ussdInputTempData.getTempValue(session, "Num")), session.getUssdToken());
                        sessionManager.updateSession(session, "REQUEST_LOAN_LIMIT");
                        return menuService.limitMenu(limit);
                    case "6":
                        //Change Pin
                        sessionManager.updateSession(session, "CHANGE_PIN");
                        return menuService.enterOldPin();
                    case "7":
                        //Terms and Conditions
                        sessionManager.updateSession(session, "TERMS_AND_CONDITIONS");
                        return handleTermsAndConditions(session);
                    case "8":
                        //End the Session
                        sessionManager.updateSession(session, "END");
                        return menuService.okExit();
                    default:
                        // unrecognized input -> show invalid input message on the same menu (do NOT change session state)
                        return menuService.invalidOn("Invalid input message", menuService.mainMenu());
                }
            }


            // RUNNING_LOAN_MENU selections (shown when user has an outstanding loan)
            case "RUNNING_LOAN_MENU" -> {
                switch (input) {
                    case "1": // Repay Loan
                        // reuse repay flow
                        sessionManager.updateSession(session, "REPAY_START");
                        return handleRepayStart(session, msisdn);
                    case "2": // Top Up Loan
                        sessionManager.updateSession(session, "TOPUP_START");
                        return handleTopUpStart(session, msisdn);
                    case "3": // Exit
                        sessionManager.updateSession(session, "END");
                        return menuService.okExit();
                    default:
                        // invalid -> re-display outstanding loan menu with invalid prefix, do NOT change session state
                        Map.Entry<String, BigDecimal> outstandingResult = loanService.getOutstandingLoan(session.getUssdToken());
                        BigDecimal currentOutstanding = outstandingResult.getValue();
                        return menuService.invalidOn("Invalid input message", menuService.outstandingLoanMenu(currentOutstanding));
                }
            }


            // After showing limit menu, user can choose Request Loan / Top Up / Back
            case "REQUEST_LOAN_LIMIT" -> {
                return switch (input) {
                    case "1" -> {
                        sessionManager.updateSession(session, "REQUEST_LOAN_ENTER_AMOUNT");
                        yield menuService.enterLoanAmountPrompt();
                    }
                    case "2" -> {
                        sessionManager.updateSession(session, "TOPUP_START");
                        yield handleTopUpStart(session, msisdn);
                    }
                    case "3" -> {
                        sessionManager.updateSession(session, "MAIN_MENU");
                        yield menuService.mainMenu();
                    }
                    default -> {
                        BigDecimal limit = loanService.getLoanLimit(Long.valueOf(ussdInputTempData.getTempValue(session, "Num")), session.getUssdToken());
                        yield menuService.invalidOn("Invalid input message", menuService.limitMenu(limit));
                    }
                };
            }


            // Request loan: user enters amount
            case "REQUEST_LOAN_ENTER_AMOUNT" -> {
                try {
                    BigDecimal amount = BigDecimal.valueOf(Long.parseLong(input.trim()));
                    BigDecimal limit = loanService.getLoanLimit(Long.valueOf(ussdInputTempData.getTempValue(session, "Num")), session.getUssdToken());
                    if (amount.compareTo(limit) > 0) {
                        // amount exceeds limit -> show limit menu again
                        return menuService.limitMenu(limit);
                    }
                    // store requested amount in session.tempData so it's available across states
                    ussdInputTempData.setTempValue(session, "LNamt", amount.toPlainString());
                    sessionManager.updateSession(session, "REQUEST_LOAN_CONFIRM");

                    var quote = loanService.getQuoteSummary(amount, session.getUssdToken());
                    String rateStr = quote.chargeAmount().replaceAll("[^0-9.]", "");
                    BigDecimal chargeRate = new BigDecimal(rateStr);

                    BigDecimal amountToReceive = amount.subtract(
                            amount.multiply(chargeRate)
                                    .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP)
                    );
                    return menuService.confirmLoan(amount, quote.repaymentPeriod(), quote.interestRate(), quote.chargeAmount(), amountToReceive.toString(),quote.monthlyRepaymentAmount());

                } catch (NumberFormatException e) {
                    return menuService.invalidOn("Invalid input message", menuService.enterLoanAmountPrompt());
                }
            }
            case "REQUEST_LOAN_CONFIRM" -> {
                if ("1".equals(input)) {
                    // initialize attempts for PIN entry
                    ussdInputTempData.setTempValue(session, "PinRtry", "3");
                    sessionManager.updateSession(session, "REQUEST_LOAN_PIN");
                    return menuService.pinPrompt();
                } else if ("2".equals(input)) {
                    sessionManager.updateSession(session, "END");
                    return menuService.okExit();
                } else {
                    // invalid -> show invalid on same loan details menu (do not change session state)
                    String amtStr = ussdInputTempData.getTempValue(session, "LNamt");
                    BigDecimal amount = BigDecimal.valueOf(0L);
                    try {
                        if (amtStr != null && !amtStr.isEmpty()) amount = BigDecimal.valueOf(Long.parseLong(amtStr));
                    } catch (NumberFormatException ignored) {
                    }
                    var quote = loanService.getQuoteSummary(amount, session.getUssdToken());

                    String rateStr = quote.chargeAmount().replaceAll("[^0-9.]", "");
                    BigDecimal chargeRate = new BigDecimal(rateStr);

                    BigDecimal amountToReceive = amount.subtract(
                            amount.multiply(chargeRate)
                                    .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP)
                    );
                    return menuService.invalidOn("Invalid input message", menuService.confirmLoan(amount, quote.repaymentPeriod(), quote.interestRate(), quote.chargeAmount(), amountToReceive.toString(),quote.monthlyRepaymentAmount()));
                }
            }

            case "REQUEST_LOAN_PIN" -> {

                // ensure attempts counter exists
                String attemptsStr = ussdInputTempData.getTempValue(session, "PinRtry");
                int attempts = 3;
                if (attemptsStr != null && !attemptsStr.isEmpty()) {
                    try {
                        attempts = Integer.parseInt(attemptsStr);
                    } catch (NumberFormatException ignored) {
                    }
                } else {
                    ussdInputTempData.setTempValue(session, "PinRtry", "3");
                    sessionManager.updateSession(session, "REQUEST_LOAN_PIN");
                    return menuService.pinPrompt();
                }

                // validate pin
                if (pinService.validatePin(session, input).isSuccess()) {

                    // clear pin attempts only (do NOT clear LNamt)
                    ussdInputTempData.removeTempValue(session, "PinRtry");

                    // submit loan application (async) - be defensive: LNamt must be present
                    try {
                        logger.debug("REQUEST_LOAN_PIN parsing tempData for sessionId={}: {}", session.getSessionId(), session.getTempData());
                    } catch (Exception ignored) {
                    }

                    String amtStr = ussdInputTempData.getTempValue(session, "LNamt");
                    BigDecimal amt = parseAmountNullable(amtStr);
                    if (amt == null) {
                        // amount missing or invalid -> ask user to re-enter amount
                        sessionManager.updateSession(session, "REQUEST_LOAN_ENTER_AMOUNT");
                        return menuService.enterLoanAmountPrompt();
                    }
                    loanService.submitLoanApplication(session.getUssdToken(), amt, "NEW_LOAN", input, "");

                    // remove LNamt after submission
                    ussdInputTempData.removeTempValue(session, "LNamt");
                    sessionManager.updateSession(session, "END");
                    return menuService.loanSubmitted();
                } else {
                    attempts -= 1;
                    if (attempts > 0) {
                        ussdInputTempData.setTempValue(session, "PinRtry", String.valueOf(attempts));
                        sessionManager.updateSession(session, "REQUEST_LOAN_PIN");
                        return menuService.pinPromptWithAttempts(attempts);
                    } else {
                        sessionManager.updateSession(session, "END");
                        return menuService.tooManyAttempts();
                    }
                }
            }

            // Repay flows
            case "REPAY_START" -> {
                if ("1".equals(input)) {
                    Map.Entry<String, BigDecimal> outstandingResult = loanService.getOutstandingLoan(session.getUssdToken());
                    BigDecimal outstanding = outstandingResult.getValue();
                    ussdInputTempData.setTempValue(session, "LoanRef", String.valueOf(outstandingResult.getKey()));
                    sessionManager.updateSession(session, "REPAY_ENTER_AMOUNT");
                    return menuService.repayPrompt(outstanding);
                } else if ("2".equals(input)) {
                    sessionManager.updateSession(session, "MAIN_MENU");
                    return menuService.mainMenu();
                }
            }
        }


        switch (state) {
            case "REPAY_ENTER_AMOUNT" -> {
                try {
                    BigDecimal amt = BigDecimal.valueOf(Long.parseLong(input.trim()));

                    // store repay amount
                    ussdInputTempData.setTempValue(session, "LNamt", String.valueOf(amt.longValue()));
                    sessionManager.updateSession(session, "REPAY_CONFIRM");
                    return menuService.repayConfirm(amt);
                } catch (NumberFormatException e) {
                    Map.Entry<String, BigDecimal> outstandingResult = loanService.getOutstandingLoan(session.getUssdToken());
                    BigDecimal outstanding = outstandingResult.getValue();
                    return menuService.invalidOn("Invalid input message", menuService.repayPrompt(outstanding));
                }
            }
            case "REPAY_CONFIRM" -> {
                if ("1".equals(input)) {

                    // read repay amount from session
                    String loanRef = ussdInputTempData.getTempValue(session, "LoanRef");
                    String amtStr = ussdInputTempData.getTempValue(session, "LNamt");
                    BigDecimal amt = BigDecimal.valueOf(0L);
                    try {
                        if (amtStr != null && !amtStr.isEmpty()) amt = BigDecimal.valueOf(Long.parseLong(amtStr));
                    } catch (NumberFormatException ignored) {
                    }

                    sessionManager.updateSession(session, "END");

                    // trigger Repayment
                    ussdInputTempData.removeTempValue(session, "LNamt");
                    loanService.loanRepaymentPayment(msisdn, loanRef, amt, session.getUssdToken());
                    return menuService.awaitMpesa();
                } else if ("2".equals(input)) {
                    // Cancel -> end session
                    sessionManager.updateSession(session, "END");
                    return menuService.okExit();
                } else {

                    // Show invalid on same confirm screen
                    String amtStr = ussdInputTempData.getTempValue(session, "LNamt");
                    BigDecimal amt = BigDecimal.valueOf(0L);
                    try {
                        if (amtStr != null && !amtStr.isEmpty()) amt = BigDecimal.valueOf(Long.parseLong(amtStr));
                    } catch (NumberFormatException ignored) {
                    }
                    return menuService.invalidOn("Invalid input message", menuService.repayConfirm(amt));
                }
            }


            // Top up flows
            case "TOPUP_START" -> {
                Map.Entry<String, BigDecimal> outstandingResult = loanService.getOutstandingLoan(session.getUssdToken());
                BigDecimal outstanding = outstandingResult.getValue();
                var eligible = loanService.isEligibleForTopUp(session.getUssdToken());

                // Check top-up eligibility
                if (!eligible.eligibleForTopUp()) {
                    sessionManager.updateSession(session, "END");
                    return menuService.notEligibleTopUp();
                }
                sessionManager.updateSession(session, "TOPUP_OVERVIEW");
                return menuService.topUpOverview(outstanding, eligible.eligibleAmount());
            }
            case "TOPUP_OVERVIEW" -> {
                Map.Entry<String, BigDecimal> outstandingResult = loanService.getOutstandingLoan(session.getUssdToken());
                BigDecimal outstanding = outstandingResult.getValue();
                var eligible = loanService.isEligibleForTopUp(session.getUssdToken());

                if ("1".equals(input)) {
                    sessionManager.updateSession(session, "TOPUP_ENTER_AMOUNT");
                    return menuService.topUpEntry();
                } else if ("2".equals(input)) {
                    // Cancel -> end session
                    sessionManager.updateSession(session, "END");
                    return menuService.okExit();
                } else {
                    // invalid -> show invalid on same overview menu
                    return menuService.invalidOn("Invalid input message", menuService.topUpOverview(outstanding, eligible.eligibleAmount()));
                }
            }
            case "TOPUP_ENTER_AMOUNT" -> {
                try {
                    BigDecimal topUpAmt = BigDecimal.valueOf(Long.parseLong(input.trim()));
                    BigDecimal eligibleTopUpAmt = new BigDecimal(ussdInputTempData.getTempValue(session, "eligibleTopAmt"));
                    if (topUpAmt.compareTo(eligibleTopUpAmt) > 0) {
                        return menuService.invalidOn("Loan amount should not exceed eligible amount.", menuService.topUpEntry());
                    } else {
                        Map.Entry<String, BigDecimal> outstandingResult = loanService.getOutstandingLoan(session.getUssdToken());

                        // compute new loan
                        BigDecimal newLoan = outstandingResult.getValue().add(topUpAmt);

                        // store top-up amount as temp value
                        ussdInputTempData.setTempValue(session, "LNamt", String.valueOf(topUpAmt.longValue()));
                        sessionManager.updateSession(session, "TOPUP_CONFIRM");
                        var quote = loanService.getQuoteSummary(topUpAmt, session.getUssdToken());

                        String rateStr = quote.chargeAmount().replaceAll("[^0-9.]", "");
                        BigDecimal chargeRate = new BigDecimal(rateStr);

                        BigDecimal amountToLess = outstandingResult.getValue().add(newLoan.multiply(chargeRate)
                                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP));

                        BigDecimal amountToReceive = newLoan.subtract(amountToLess);

                        return menuService.topUpConfirm(topUpAmt, newLoan, quote.repaymentPeriod(), quote.interestRate(), quote.chargeAmount(), amountToReceive.toString(), quote.monthlyRepaymentAmount());
                    }
                } catch (NumberFormatException e) {

                    return menuService.invalidOn("Invalid input message", menuService.topUpEntry());
                }
            }
            case "TOPUP_CONFIRM" -> {
                Map.Entry<String, BigDecimal> outstandingResult = loanService.getOutstandingLoan(session.getUssdToken());
                logger.info("Loan reference for TopUp: {}", outstandingResult.getKey());

                ussdInputTempData.setTempValue(session, "LoanRef", String.valueOf(outstandingResult.getKey()));

                if ("1".equals(input)) {
                    // initialize attempts for top-up PIN entry
                    ussdInputTempData.setTempValue(session, "PinRtry", "3");
                    sessionManager.updateSession(session, "TOPUP_PIN");
                    return menuService.pinPrompt();
                } else if ("2".equals(input)) {
                    // Cancel -> end session
                    sessionManager.updateSession(session, "END");
                    return menuService.okExit();
                } else {

                    // invalid -> show invalid on same top-up confirm
                    String topUpStr = ussdInputTempData.getTempValue(session, "LNamt");
                    BigDecimal topUpAmt = BigDecimal.valueOf(0L);
                    try {
                        if (topUpStr != null && !topUpStr.isEmpty())
                            topUpAmt = BigDecimal.valueOf(Long.parseLong(topUpStr));
                    } catch (NumberFormatException ignored) {
                    }
                    BigDecimal outstandingAmt = outstandingResult.getValue();
                    BigDecimal newLoan = outstandingAmt.add(topUpAmt);

                    var quote = loanService.getQuoteSummary(topUpAmt, session.getUssdToken());

                    String rateStr = quote.chargeAmount().replaceAll("[^0-9.]", "");
                    BigDecimal chargeRate = new BigDecimal(rateStr);

                    BigDecimal amountToLess = outstandingAmt.add(newLoan.multiply(chargeRate)
                            .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP));

                    BigDecimal amountToReceive = newLoan.subtract(amountToLess);

                    return menuService.invalidOn("Invalid input message", menuService.topUpConfirm(topUpAmt, newLoan, quote.repaymentPeriod(), quote.interestRate(), quote.chargeAmount(), amountToReceive.toString(),quote.monthlyRepaymentAmount()));
                }
            }
            case "TOPUP_PIN" -> {
                try {
                    // ensure attempts counter exists
                    String attemptsStr = ussdInputTempData.getTempValue(session, "PinRtry");
                    int attempts = 3;
                    if (attemptsStr != null && !attemptsStr.isEmpty()) {
                        try {
                            attempts = Integer.parseInt(attemptsStr);
                        } catch (NumberFormatException ignored) {
                        }
                    } else {
                        ussdInputTempData.setTempValue(session, "PinRtry", "3");
                        sessionManager.updateSession(session, "TOPUP_PIN");
                        return menuService.pinPrompt();
                    }

                    if (pinService.validatePin(session, input).isSuccess()) {
                        // clear attempts
                        ussdInputTempData.removeTempValue(session, "PinRtry");

                        // read top-up amount
                        String topUpStr = ussdInputTempData.getTempValue(session, "LNamt");
                        String loanRef = ussdInputTempData.getTempValue(session, "LoanRef");
                        logger.info("Previous Loan application reference:{}", loanRef);

                        BigDecimal topUpAmt = BigDecimal.valueOf(0L);
                        try {
                            if (topUpStr != null && !topUpStr.isEmpty())
                                topUpAmt = BigDecimal.valueOf(Long.parseLong(topUpStr));
                        } catch (NumberFormatException ignored) {
                        }

                        loanService.submitLoanApplication(session.getUssdToken(), topUpAmt, "TOP_UP", input, loanRef);
                        ussdInputTempData.removeTempValue(session, "LNamt");
                        sessionManager.updateSession(session, "END");
                        return menuService.loanTopUpSubmitted();
                    } else {
                        attempts -= 1;
                        if (attempts > 0) {
                            ussdInputTempData.setTempValue(session, "PinRtry", String.valueOf(attempts));
                            sessionManager.updateSession(session, "TOPUP_PIN");
                            return menuService.pinPromptWithAttempts(attempts);
                        } else {
                            sessionManager.updateSession(session, "END");
                            return menuService.tooManyAttempts();
                        }
                    }
                } catch (Exception e) {
                    return menuService.generalError();
                }
            }


            // NO_LOAN_MENU: shown when the user has no running loan (menuService.noRunningLoan())
            case "NO_LOAN_MENU" -> {
                // Menu options: 1. Cancel  2. Back
                if ("1".equals(input)) {
                    sessionManager.updateSession(session, "END");
                    return menuService.okExit();
                } else if ("2".equals(input)) {
                    sessionManager.updateSession(session, "MAIN_MENU");
                    return menuService.mainMenu();
                } else {
                    // invalid -> show invalid on same NO_LOAN_MENU
                    return menuService.invalidOn("Invalid input message", menuService.noRunningLoan());
                }
                // Menu options: 1. Cancel  2. Back
            }
            case "TERMS_AND_CONDITIONS" -> {
                return switch (input) {
                    case "1" -> {
                        sessionManager.updateSession(session, "TERMS_AND_CONDITIONS_ACPT");
                        yield menuService.TermsAndConditionsAccept();
                    }
                    case "00" -> {
                        sessionManager.updateSession(session, "MAIN_MENU");
                        yield menuService.mainMenu();
                    }
                    default -> {
                        sessionManager.updateSession(session, "END");
                        yield menuService.okExit();
                    }
                };
            }
            case "TERMS_AND_CONDITIONS_ACPT", "PIN_CHANGED_MENU" -> {
                if (input.equals("1")) {
                    sessionManager.updateSession(session, "MAIN_MENU");
                    return menuService.mainMenu();
                }
                sessionManager.updateSession(session, "END");
                return menuService.okExit();
            }
            case "CHANGE_PIN" -> {
                if (pinService.validatePin(session, input).isSuccess()) {
                    sessionManager.updateSession(session, "ENTER_NEW_PIN");
                    return menuService.enterNewPin();
                }

                return menuService.invalidOn("Invalid Pin", menuService.enterOldPin());
            }
            case "ENTER_NEW_PIN" -> {

                ussdInputTempData.setTempValue(session, "NewPin", input);

                sessionManager.updateSession(session, "CONFIRM_NEW_PIN");
                return menuService.confirmPin();
            }
            case "CONFIRM_NEW_PIN" -> {
                String newPin = ussdInputTempData.getTempValue(session, "NewPin");

                if (newPin != null && newPin.equals(input)) {

                    // Update Pin details
                    boolean pinChanged = pinService.changePassword(session, newPin);
                    if (pinChanged) {
                        sessionManager.updateSession(session, "PIN_CHANGED_MENU");
                        return menuService.pinChangedSuccessFully();
                    }
                }
                // mismatch
                sessionManager.updateSession(session, "ENTER_NEW_PIN");
                return menuService.invalidOn("Pin Mismatch", menuService.confirmPin());
            }
        }

        // Default fallback: Show welcome
        sessionManager.updateSession(session, "WELCOME");
        return menuService.welcome();
    }

    private String handleRequestLoanStart(UssdSession session, String msisdn) {
        // Check outstanding loan amount
        Map.Entry<String, BigDecimal> outstandingResult = loanService.getOutstandingLoan(session.getUssdToken());
        BigDecimal outstanding = outstandingResult.getValue();

        // No running loan -> show limit and allow request
        if (outstanding.compareTo(BigDecimal.ZERO) <= 0) {
            BigDecimal limit = loanService.getLoanLimit(Long.valueOf(ussdInputTempData.getTempValue(session, "Num")), session.getUssdToken());
            sessionManager.updateSession(session, "REQUEST_LOAN_LIMIT");
            return menuService.limitMenu(limit);
        }

        // There is a running loan -> check top-up eligibility
        var eligible = loanService.isEligibleForTopUp(session.getUssdToken());

        if (!eligible.eligibleForTopUp()) {
            // User not eligible for top-up — return the "not eligible" message and close session
            //BigDecimal amountToPay = loanService.amountToPayForTopUp(msisdn);
            sessionManager.updateSession(session, "END");
            //return menuService.notEligibleTopUp(amountToPay);
            return menuService.notEligibleTopUp();
        }

        // Eligible -> show outstanding balance menu with options: Repay / Top Up / Exit
        sessionManager.updateSession(session, "RUNNING_LOAN_MENU");
        ussdInputTempData.setTempValue(session, "eligibleTopAmt", String.valueOf(eligible.eligibleAmount()));
        return menuService.outstandingLoanMenu(outstanding);
    }

    private String handleTopUpStart(UssdSession session, String msisdn) {
        // Get outstanding loan amount
        Map.Entry<String, BigDecimal> outstandingResult = loanService.getOutstandingLoan(session.getUssdToken());
        BigDecimal outstanding = outstandingResult.getValue();

        // If no outstanding loan, nothing to top-up — return to main menu
        if (outstanding.compareTo(BigDecimal.ZERO) <= 0) {
            sessionManager.updateSession(session, "NO_LOAN_MENU");
            return menuService.noRunningLoan();
        }

        // Check eligibility for top-up
        //boolean eligibleForTopUp = loanService.isEligibleForTopUp(msisdn);
        var eligible = loanService.isEligibleForTopUp(session.getUssdToken());
        if (!eligible.eligibleForTopUp()) {
            // Not eligible — instruct user to pay required amount and end session
            //BigDecimal amountToPay = loanService.amountToPayForTopUp(msisdn);
            sessionManager.updateSession(session, "END");
            return menuService.notEligibleTopUp();
        }

        // Eligible: show top-up overview (outstanding + eligible top-up)
        BigDecimal eligibleTopUp = eligible.eligibleAmount();
        ussdInputTempData.setTempValue(session, "eligibleTopAmt", String.valueOf(eligible.eligibleAmount()));
        sessionManager.updateSession(session, "TOPUP_OVERVIEW");
        return menuService.topUpOverview(outstanding, eligibleTopUp);
    }

    private String handleRepayStart(UssdSession session, String msisdn) {
        // Get outstanding loan amount
        Map.Entry<String, BigDecimal> outstandingResult = loanService.getOutstandingLoan(session.getUssdToken());
        BigDecimal outstanding = outstandingResult.getValue();

        // If there's no outstanding loan, show NO_LOAN_MENU
        if (outstanding == null || outstanding.compareTo(BigDecimal.ZERO) <= 0) {
            sessionManager.updateSession(session, "NO_LOAN_MENU");
            return menuService.noRunningLoan();
        }

        // Otherwise show a small menu that allows To Proceed or Back
        sessionManager.updateSession(session, "REPAY_START");
        return menuService.repayStartMenu(outstanding);
    }

    //Handle teams and conditions
    private String handleTermsAndConditions(UssdSession session) {
        if (session.getCurrentState().equals("TERMS_AND_CONDITIONS"))
        {
            return menuService.TermsAndConditions();
        }
        else if (session.getCurrentState().equals("TERMS_AND_CONDITIONS_ACPT"))
        {
            return menuService.TermsAndConditionsAccept();
        }
        sessionManager.updateSession(session, "END");
        return menuService.exitMenu();
    }
    //New user onboarding
    public String handleNewUser(String sessionId, String msisdn, String input, String expiryPeriod, String token) {
        UssdSession session = sessionManager.getOrSaveSession(sessionId, msisdn, expiryPeriod);
        String state = session.getCurrentState();

        if (state == null || state.equals("START")) {
            sessionManager.updateSession(session, "ONBOARD_WELCOME");
            return menuService.onboardingWelcome();
        }

        if (state.equals("ONBOARD_WELCOME")) {
            if ("1".equals(input)) {
                sessionManager.updateSession(session, "ONBOARD_ASK_NID");
                return menuService.askNationalId();
            } else {
                sessionManager.updateSession(session, "END");
                return menuService.okExit();
            }
        }

        if (state.equals("ONBOARD_ASK_NID")) {
            // call onboarding service to submit and validate
            GenericResponse<?> resp = ussdOnboardingService.userOnboarding(msisdn, input.trim());

            if (resp == null) {
                sessionManager.updateSession(session, "ONBOARD_FAILED_SHARE_CONTACTS");
                return menuService.optInFailedShareContacts();
            }

            Integer code = resp.getResponseCode();
            if (code != null && code == 200 && resp.getData() != null) {
                // on successful validation to extract full name and national id from the data
                try {
                    Object data = resp.getData();
                    String fullName = null;
                    String nationalId = null;
                    String externalUserId = null;
                    if (data instanceof Map<?, ?> map) {
                        if (map.containsKey("fullNames")) fullName = Objects.toString(map.get("fullNames"), "");
                        if (map.containsKey("nationalId")) nationalId = Objects.toString(map.get("nationalId"), "");
                        if (map.containsKey("externalUserId"))
                            externalUserId = Objects.toString(map.get("externalUserId"), "");
                        if (map.containsKey("phoneNumber") && (fullName == null || fullName.isEmpty())) {
                            fullName = Objects.toString(map.get("phoneNumber"), "");
                        }
                    }

                    // Store tempData: prefer storing externalUserId|fullName|nationalId when available
                    StringBuilder tempBuilder = new StringBuilder();
                    if (externalUserId != null && !externalUserId.isEmpty()) tempBuilder.append(externalUserId);
                    if (fullName != null && !fullName.isEmpty()) {
                        if (!tempBuilder.isEmpty()) tempBuilder.append("|");
                        tempBuilder.append(fullName);
                    }
                    if (nationalId != null && !nationalId.isEmpty()) {
                        if (!tempBuilder.isEmpty()) tempBuilder.append("|");
                        tempBuilder.append(nationalId);
                    }
                    if (!tempBuilder.isEmpty()) session.setTempData(tempBuilder.toString());

                    sessionManager.updateSession(session, "ONBOARD_CONFIRM_INFO");
                    return menuService.confirmNewUser(fullName == null ? "" : fullName, nationalId == null ? input.trim() : nationalId);
                } catch (Exception e) {
                    //sessionManager.updateSession(session, "ONBOARD_FAILED");
//                    return menuService.optInFailed();
                    sessionManager.updateSession(session, "ONBOARD_FAILED_SHARE_CONTACTS");
                    return menuService.optInFailedShareContacts();
                }
            } else {
                // onboarding failed or returned error -> go to adding contacts details
                sessionManager.updateSession(session, "ONBOARD_FAILED_SHARE_CONTACTS");
                return menuService.optInFailedShareContacts();
            }
        }
        if (state.equals("ONBOARD_FAILED_SHARE_CONTACTS")) {
            String choice = input == null ? "" : input.trim();

            if ("1".equals(choice)) {
                sessionManager.updateSession(session, "ONBOARD_ASK_PHONE");
                return menuService.askPhoneNumber();
            }

            if ("2".equals(choice)) {
                sessionManager.updateSession(session, "END");
                return menuService.exitMenu();
            }

            // invalid input show the same menu again
            return menuService.invalidOn("Invalid input message",menuService.optInFailedShareContacts());
        }
        // Ask for phone number
        if (state.equals("ONBOARD_ASK_PHONE")) {
            // validate a bit (optional but recommended)
            String phone = input == null ? "" : input.trim();
            if (phone.isEmpty()) return menuService.askPhoneNumber();

            ussdInputTempData.setTempValue(session, "phoneNumber", phone);
            sessionManager.updateSession(session, "ONBOARD_ASK_FULLNAMES");
            return menuService.askFullNames();
        }

        //Ask for full names
        if (state.equals("ONBOARD_ASK_FULLNAMES")) {
            String names = input == null ? "" : input.trim();
            if (names.isEmpty()) return menuService.askFullNames();

            ussdInputTempData.setTempValue(session, "fullNames", names);
            sessionManager.updateSession(session, "ONBOARD_ASK_EMAIL");
            return menuService.askEmailAddress();
        }

        // Ask for email
        if (state.equals("ONBOARD_ASK_EMAIL")) {
            String email = input == null ? "" : input.trim();
            if (email.isEmpty()) return menuService.askEmailAddress();

            ussdInputTempData.setTempValue(session, "emailAddress", email);
            String phone = ussdInputTempData.getTempValue(session, "phoneNumber");
            String names = ussdInputTempData.getTempValue(session, "fullNames");

            sessionManager.updateSession(session, "ONBOARD_CONFIRM_CONTACTS");
            ussdInputTempData.removeTempValue(session, "emailAddress");
            ussdInputTempData.removeTempValue(session, "fullNames");
            ussdInputTempData.removeTempValue(session, "phoneNumber");
            return menuService.confirmCustomerDetails(phone, names, email);
        }

        // Confirm  details
        if (state.equals("ONBOARD_CONFIRM_CONTACTS")) {
            String choice = input == null ? "" : input.trim();

            if ("1".equals(choice)) {
                String phone = ussdInputTempData.getTempValue(session, "phoneNumber");
                String names = ussdInputTempData.getTempValue(session, "fullNames");
                String email = ussdInputTempData.getTempValue(session, "emailAddress");

                ussdOnboardingService.saveContactsDetails(phone, names, email);

                sessionManager.updateSession(session, "LEAD_SUBMITTED");
                return menuService.contactsSuccess();

            } else if ("2".equals(choice)) {
                // if user cancels -> end or go back where you want
                sessionManager.updateSession(session, "ONBOARD_FAILED");
                return menuService.optInFailed();
            } else {
                // if Invalid choice -> show confirm again
                String phone = ussdInputTempData.getTempValue(session, "phoneNumber");
                String names = ussdInputTempData.getTempValue(session, "fullNames");
                String email = ussdInputTempData.getTempValue(session, "emailAddress");
                return menuService.confirmCustomerDetails(phone, names, email);
            }
        }

        if (state.equals("ONBOARD_CONFIRM_INFO")) {
            if ("1".equals(input)) {
                sessionManager.updateSession(session, "ONBOARD_CREATE_PIN");
                return menuService.createPin();
            } else if ("2".equals(input)) {
                sessionManager.updateSession(session, "END");
                return menuService.okExit();
            } else {
                sessionManager.updateSession(session, "ONBOARD_ASK_NID");
                return menuService.askNationalId();
            }
        }

        if (state.equals("ONBOARD_CREATE_PIN")) {
            // user entered new PIN as 'input'
            String pin = input == null ? "" : input.trim();
            String existing = session.getTempData();
            if (existing != null && !existing.isEmpty()) {
                // append pin to existing tempData using delimiter
                session.setTempData(existing + "|" + pin);
            } else {
                session.setTempData(pin);
            }

            sessionManager.updateSession(session, "ONBOARD_CONFIRM_PIN");
            session.setPhoneChecked(true); // mark checked to avoid re-checking
            return menuService.confirmPin();
        }

        if (state.equals("ONBOARD_CONFIRM_PIN")) {
//            String stored = pinService.getStoredPin(msisdn);
            String stored = session.getTempData();
            if (stored != null) {
                // split full temp-data into all segments (some payloads include multiple fields)
                String[] parts = stored.split("\\|");
                String originalPin = null;
                // if data has at least 4 segments, pin is at index 3 (0-based) per provided example
                if (parts.length >= 4) {
                    originalPin = parts[3];
                } else if (parts.length >= 1) {
                    // fallback: use the last segment as the pin
                    originalPin = parts[parts.length - 1];
                }

                if (originalPin != null && originalPin.equals(input.trim())) {
                    // pin confirmed. preserve entire tempData (it may contain externalUserId|fullName|nationalId|pin)
                    session.setTempData(stored);

                    // attempt to save the user using the tempData
                    try {
                        GenericResponse<?> saveResp = ussdOnboardingService.saveUser(session.getMsisdn(), stored);
                        if (saveResp != null && saveResp.getResponseCode() != null && saveResp.getResponseCode() == 200) {
                            // clear tempData after successful save
                            session.setTempData(null);
                            sessionManager.updateSession(session, "ONBOARD_SUCCESS");
                            return menuService.optInSuccess();
                        } else {
//                            sessionManager.updateSession(session, "ONBOARD_FAILED");
//                            return menuService.optInFailed();
                            sessionManager.updateSession(session, "ONBOARD_FAILED_SHARE_CONTACTS");
                            return menuService.optInFailedShareContacts();
                        }
                    } catch (Exception e) {
//                        sessionManager.updateSession(session, "ONBOARD_FAILED");
//                        return menuService.optInFailed();
                        sessionManager.updateSession(session, "ONBOARD_FAILED_SHARE_CONTACTS");
                        return menuService.optInFailedShareContacts();
                    }
                } else {
                    sessionManager.updateSession(session, "ONBOARD_CREATE_PIN");
                    return menuService.createPin().replace("Create a 4 Digit PIN", "PINs do not match. Create a 4 Digit PIN");
                }
            } else {
                // no stored PIN - go back to create PIN
                sessionManager.updateSession(session, "ONBOARD_CREATE_PIN");
                return menuService.createPin();
            }
        }

        if (state.equals("ONBOARD_SUCCESS")) {
            if ("1".equals(input)) {
                sessionManager.updateSession(session, "MAIN_MENU");
                return menuService.mainMenu();
            } else {
                sessionManager.updateSession(session, "END");
                return menuService.okExit();
            }
        }

        // fallback
        sessionManager.updateSession(session, "ONBOARD_WELCOME");
        return menuService.onboardingWelcome();
    }


}
