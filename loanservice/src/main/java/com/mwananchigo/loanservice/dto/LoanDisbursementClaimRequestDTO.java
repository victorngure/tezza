package com.mwananchigo.loanservice.dto;

public class LoanDisbursementClaimRequestDTO {
    private String loanApplicationReference;
    private String disbursementClaimId;

    public LoanDisbursementClaimRequestDTO() {
    }

    public LoanDisbursementClaimRequestDTO(String loanApplicationReference, String disbursementClaimId) {
        this.loanApplicationReference = loanApplicationReference;
        this.disbursementClaimId = disbursementClaimId;
    }

    public String getLoanApplicationReference() {
        return loanApplicationReference;
    }

    public void setLoanApplicationReference(String loanApplicationReference) {
        this.loanApplicationReference = loanApplicationReference;
    }

    public String getDisbursementClaimId() {
        return disbursementClaimId;
    }

    public void setDisbursementClaimId(String disbursementClaimId) {
        this.disbursementClaimId = disbursementClaimId;
    }
}
