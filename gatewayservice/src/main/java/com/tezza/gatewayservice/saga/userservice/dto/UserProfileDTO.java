package com.tezza.gatewayservice.saga.userservice.dto;

import java.util.List;

public class UserProfileDTO {
    private UserDTO user;
    private List<CollateralDTO> collaterals;
    private LoanHistoryDTO loanHistories;

    public UserProfileDTO() {
    }

    public UserProfileDTO(UserDTO user, List<CollateralDTO> collaterals, LoanHistoryDTO loanHistories) {
        this.user = user;
        this.collaterals = collaterals;
        this.loanHistories = loanHistories;
    }

    public UserDTO getUser() {
        return user;
    }

    public void setUser(UserDTO user) {
        this.user = user;
    }

    public List<CollateralDTO> getCollaterals() {
        return collaterals;
    }

    public void setCollaterals(List<CollateralDTO> collaterals) {
        this.collaterals = collaterals;
    }

    public LoanHistoryDTO getLoanHistories() {
        return loanHistories;
    }

    public void setLoanHistories(LoanHistoryDTO loanHistories) {
        this.loanHistories = loanHistories;
    }
}
