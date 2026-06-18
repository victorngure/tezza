package com.tezza.gatewayservice.saga.loanservice.dto;

import java.util.List;

public class LoanProfileDTO {
    private LoanApplicationDTO loanApplication;
    private LoanContractDTO loanContract;
    private List<RepaymentScheduleDTO> repaymentSchedule;

    public LoanProfileDTO() {
    }

    public LoanProfileDTO(LoanApplicationDTO loanApplication, LoanContractDTO loanContract, List<RepaymentScheduleDTO> repaymentSchedule) {
        this.loanApplication = loanApplication;
        this.loanContract = loanContract;
        this.repaymentSchedule = repaymentSchedule;
    }

    public LoanApplicationDTO getLoanApplication() {
        return loanApplication;
    }

    public void setLoanApplication(LoanApplicationDTO loanApplication) {
        this.loanApplication = loanApplication;
    }

    public LoanContractDTO getLoanContract() {
        return loanContract;
    }

    public void setLoanContract(LoanContractDTO loanContract) {
        this.loanContract = loanContract;
    }

    public List<RepaymentScheduleDTO> getRepaymentSchedule() {
        return repaymentSchedule;
    }

    public void setRepaymentSchedule(List<RepaymentScheduleDTO> repaymentSchedule) {
        this.repaymentSchedule = repaymentSchedule;
    }

    @Override
    public String toString() {
        return "LoanProfileDTO{" +
                "loanApplication=" + loanApplication +
                ", loanContract=" + loanContract +
                ", repaymentSchedule=" + repaymentSchedule +
                '}';
    }
}
