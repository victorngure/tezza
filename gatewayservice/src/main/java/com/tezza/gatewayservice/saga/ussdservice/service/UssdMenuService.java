package com.tezza.gatewayservice.saga.ussdservice.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

@Service
public class UssdMenuService {

    private static String CON(String text) {
        return "CON " + text;
    }

    private static String END(String text) {
        return "END " + text;
    }

    public String welcome() {
        return CON("Welcome to MwananchiGo.\n1. Login\n2. Exit");
    }

    public String pinPrompt() {
        return CON("Enter PIN:");
    }

    // New: pin prompt that shows remaining attempts on top of the Enter PIN prompt
    public String pinPromptWithAttempts(int remainingAttempts) {
        String attemptsText = remainingAttempts == 1 ? "1 attempt remaining" : remainingAttempts + " attempts remaining";
        return CON("Incorrect PIN. " + attemptsText + "\nEnter PIN:");
    }
    public String generalError() {
        return END("An error Occurred. Please try again later.");
    }

    // Session end message incorrect attempts
    public String tooManyAttempts() {
        return END("Too many incorrect PIN attempts. Account Blocked.");
    }

    public String mainMenu() {
        return CON("This is the main menu\n1. Request Loan\n2. Top up Loan\n3. Repay Loan\n4. Loan Balance\n5. Check Limit\n6. Change Pin\n7. Terms and Conditions\n8. Exit");
    }

    public String scoreCardMessage() {
        return END("Limit Calculation initiated check again after 5 minutes");
    }


    public String invalidOn(String message, String fullMenuText) {
        if (fullMenuText == null) return "CON " + message;

        if (fullMenuText.startsWith("CON ")) {
            return "CON " + message + "\n" + fullMenuText.substring(4);
        }
        if (fullMenuText.startsWith("END ")) {
            return "CON " + message + "\n" + fullMenuText.substring(4);
        }
        return "CON " + message + "\n" + fullMenuText;
    }

    public String onboardingWelcome() {
        return CON("Welcome to MwananchiGo Mobile Loans Onboarding.\n1. Proceed\n2. Cancel");
    }

    public String askNationalId() {
        return CON("Please enter your National ID Number");
    }

    public String confirmNewUser(String name, String nationalId) {
        return CON(String.format("Confirm your:\n" +
                " Name: %s " +
                "\n National Id %s" +
                "\n1. Proceed" +
                "\n2. Cancel" +
                "\n3. Back", name, nationalId));
    }

    public String createPin() {
        return CON("Create a 4 Digit PIN");
    }

    public String confirmPin() {
        return CON("Confirm PIN");
    }

    public String enterOldPin() {
        return CON("Enter Old PIN");
    }
    public String enterNewPin() {
        return CON("Enter New PIN");
    }

    public String optInSuccess() {
        return CON("You have successfully opted in to MwananchiGo.\n1. Login\n2. Cancel");
    }

    public String optInFailed() {
        return CON("Unable to opt in to MwananchiGo. Please contact \n 0712345678 for assistance.\n1. Exit");
    }

    public String limitMenu(BigDecimal limit) {
        return CON(String.format("Your Limit is KSH %s\n1. Request Loan\n2. Top Up Loan\n3. Back", formatAmount(limit)));
    }

    public String noRunningLoan() {
        return CON("You have no Running Loan \n1. Cancel\n2. Back");
    }

    public String enterLoanAmountPrompt() {
        return CON("Enter Loan amount");
    }

    public String confirmLoan(BigDecimal amount, String repaymentPeriod, String interestPercent,String chargeAmount ,String amountToReceive,String monthlyRepaymentAmount) {
        return CON(String.format("Amount: KSH. %s \n" +"Period: %s \n" +"Interest: %s\n"+ "Processing fee: %s\n" + "Amount To Receive: %s\n"+ "Monthly Installments: %s\n"+ "1. Accept\n"+ "2. Cancel",
                formatAmount(amount), repaymentPeriod, interestPercent,chargeAmount,amountToReceive,monthlyRepaymentAmount));
    }

    public String loanSubmitted() {
        return END("Loan application submitted successfully\n. Please wait for confirmation SMS.");
    }

    public String loanTopUpSubmitted() {
        return END("Loan TopUp submitted successfully\n. Please wait for confirmation SMS.");
    }

    public String notEligibleTopUp() {
        return END("You are currently not eligible for top up.\n1. Exit");
    }

//    public String notEligibleTopUp(BigDecimal amountToPay) {
//        return END(String.format("You do not qualify for a Loan top up. Please pay %s and try again.\n1. Exit", formatAmount(amountToPay)));
//    }

    public String outstandingLoanMenu(BigDecimal amount) {
        return CON(String.format("You have an outstanding loan balance of KSH. %s\n1. Repay Loan\n2. Top Up Loan\n3. Exit", formatAmount(amount)));
    }

    public String repayPrompt(BigDecimal balance) {
        return CON(String.format("Loan balance KSH. %s\nEnter repayment amount:", formatAmount(balance)));
    }

    public String repayConfirm(BigDecimal amount) {
        return CON(String.format("Pay KSH. %s\n1. Confirm\n2. Cancel", formatAmount(amount)));
    }

    public String repayStartMenu(BigDecimal balance) {
        return CON(String.format("Loan balance KSH. %s\n1. Proceed\n2. Back", formatAmount(balance)));
    }


    public String awaitMpesa() {
        return END("Please wait for Mpesa prompt.\n1. Exit");
    }

    public String topUpOverview(BigDecimal balance, BigDecimal eligibleTopUp) {
        return CON(String.format("Loan Balance: KSH. %s\nEligible Top Up. KSH. %s\n1. Proceed\n2. Cancel",
                formatAmount(balance), formatAmount(eligibleTopUp)));
    }

    public String topUpEntry() {
        return CON("Enter amount:");
    }

    public String topUpConfirm(BigDecimal topUpAmount, BigDecimal newLoan, String periodMonths, String interestPercent,String chargeAmount,String amountToReceive,String monthlyRepaymentAmount) {
        return CON(String.format("TopUp Amount: KSH. %s\n" + "New Loan: KSH. %s\n" + "Period: %s\n" + "Interest: %s\n" +"Processing Fee: %s\n"+ "Amount To Receive: %s\n"+ "Monthly Installments: %s\n"+ "1. Accept\n" + "2. Cancel",
                formatAmount(topUpAmount), formatAmount(newLoan), periodMonths, interestPercent,chargeAmount,amountToReceive,monthlyRepaymentAmount));
    }

    public String okExit() {
        return END("END");
    }

    private String formatAmount(BigDecimal amt) {
        return NumberFormat.getNumberInstance(new Locale("en", "KE")).format(amt);
    }

    public String optInFailedShareContacts() {
        return CON("OnBoarding failed. Do you want to share contact details?\n" +
                "1. Proceed\n" +
                "2. Exit");
    }

    public String exitMenu() {
        return END("Thank you. Bye.");
    }

    public String askPhoneNumber() {
        return CON("Please enter your Phone Number");
    }

    public String askFullNames() {
        return CON("Please enter your Full Name");
    }

    public String askEmailAddress() {
        return CON("Please enter your Email Address");
    }

    public String confirmCustomerDetails(String contacts, String fullNames, String emailAddress) {
        return CON(String.format("Confirm your:\n" +
                " Phone Number: %s " +
                "\n fullNames %s" +
                "\n Email %s" +
                "\n1. Proceed" +
                "\n2. Cancel", contacts, fullNames, emailAddress));
    }
    public String TermsAndConditions()
    {
        return CON("Please Accept T&Cs and Data Privacy\n"+
                "Policy of MwananchiGo"+
                "View at www.mwananchicredit.com\n"+
                "1. Accept\n" +
                "2. Decline\n"+
                "00. Back\n"+
                "000. Exit");
    }
    public String TermsAndConditionsAccept() {
        return CON("Thank you for Accepting the T&C.\n1. Home \n2. Exit");
    }

    public String contactsSuccess() {
        return END("Thank you for submitting your details to MwananchiGo.");
    }

    public String pinChangedSuccessFully() {
        return CON("Pin Changed Successfully.\n1. MainMenu \n2. Exit");
    }

    public String blockedAccount(String message)
    {
        return END(message);
    }

}