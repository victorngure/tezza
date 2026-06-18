package com.mwananchigo.loanservice.dto;

import java.util.List;

public class LoanProcessingHistoryDTO {
    private List<LoanBookingRequestDTO> loanBookingRequest;
    private List<LoanTopupRequestDTO> loanTopupRequest;
    private List<LoanDetailsRequestDTO> loanDetailsRequest;
    private List<RepaymentScheduleRequestDTO> repaymentScheduleRequest;

    public LoanProcessingHistoryDTO() {
    }

    public LoanProcessingHistoryDTO(List<LoanBookingRequestDTO> loanBookingRequest,
                                    List<LoanTopupRequestDTO> loanTopupRequest,
                                    List<LoanDetailsRequestDTO> loanDetailsRequest,
                                    List<RepaymentScheduleRequestDTO> repaymentScheduleRequest) {
        this.loanBookingRequest = loanBookingRequest;
        this.loanTopupRequest = loanTopupRequest;
        this.loanDetailsRequest = loanDetailsRequest;
        this.repaymentScheduleRequest = repaymentScheduleRequest;
    }

    public List<LoanBookingRequestDTO> getLoanBookingRequest() {
        return loanBookingRequest;
    }

    public void setLoanBookingRequest(List<LoanBookingRequestDTO> loanBookingRequest) {
        this.loanBookingRequest = loanBookingRequest;
    }

    public List<LoanTopupRequestDTO> getLoanTopupRequest() {
        return loanTopupRequest;
    }

    public void setLoanTopupRequest(List<LoanTopupRequestDTO> loanTopupRequest) {
        this.loanTopupRequest = loanTopupRequest;
    }

    public List<LoanDetailsRequestDTO> getLoanDetailsRequest() {
        return loanDetailsRequest;
    }

    public void setLoanDetailsRequest(List<LoanDetailsRequestDTO> loanDetailsRequest) {
        this.loanDetailsRequest = loanDetailsRequest;
    }

    public List<RepaymentScheduleRequestDTO> getRepaymentScheduleRequest() {
        return repaymentScheduleRequest;
    }

    public void setRepaymentScheduleRequest(List<RepaymentScheduleRequestDTO> repaymentScheduleRequest) {
        this.repaymentScheduleRequest = repaymentScheduleRequest;
    }
}
