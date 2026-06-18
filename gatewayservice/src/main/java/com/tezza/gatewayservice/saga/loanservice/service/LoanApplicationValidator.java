package com.tezza.gatewayservice.saga.loanservice.service;

import com.tezza.gatewayservice.saga.gatewayservice.dao.MakerCheckerRequestDao;
import com.tezza.gatewayservice.saga.productservice.dto.ProductDTO;
import com.tezza.gatewayservice.saga.userservice.dto.CollateralDTO;
import com.tezza.gatewayservice.saga.userservice.dto.ScoreCardDTO;
import com.tezza.gatewayservice.saga.userservice.dto.UserDTO;
import com.tezza.gatewayservice.security.makerchecker.OperationKeys;
import com.tezza.gatewayservice.shared.constants.Constants;
import com.tezza.gatewayservice.shared.exceptions.BadRequestException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class LoanApplicationValidator {
    private final MakerCheckerRequestDao makerCheckerRequestDao;

    public void validateLoanApplication(
            BigDecimal requestedAmount,
            UserDTO userDTO,
            ScoreCardDTO scoreCardDTO,
            ProductDTO productDTO,
            CollateralDTO collateralDTO) {

        validateNoPendingLoanApplicationRequest(userDTO);
        validateUserStatus(userDTO);
        validateUserExternalStatus(userDTO);
        validateCollateral(collateralDTO);
        validateScoreCardLimit(requestedAmount, scoreCardDTO);
        validateAmount(requestedAmount, productDTO);
    }

    private void validateNoPendingLoanApplicationRequest(UserDTO userDTO) {
        String username = userDTO != null ? userDTO.getUsername() : null;
        if (username == null || username.isBlank()) {
            throw new BadRequestException("Username is required to validate pending loan applications.");
        }

        boolean hasPendingRequest = !makerCheckerRequestDao
                .findByOperationKeyAndTargetServiceAndCreatedByAndStatusInOrderByCreatedAtDesc(
                        OperationKeys.LOAN_APPLICATION_CREATE,
                        Constants.LOAN_SERVICE,
                        username,
                        List.of(Constants.PENDING, Constants.IN_PROGRESS)
                )
                .isEmpty();

        if (hasPendingRequest) {
            throw new BadRequestException("Customer already has a pending loan application.");
        }
    }

    private void validateUserStatus(UserDTO userDTO) {
        log.info("Validating user status: {}", userDTO.getStatus());

        if (!Constants.ACTIVE.equalsIgnoreCase(userDTO.getStatus())) {
            log.error("User status is not active. Current status: {}", userDTO.getStatus());
            throw new BadRequestException("Invalid user status");
        }

        if(userDTO.getCanApplyLoan() == null || !userDTO.getCanApplyLoan()) {
            log.error("User is not can apply loan. Current status: {}", userDTO.getStatus());
            throw new BadRequestException("User is not eligible to apply for a loan");
        }

        if(userDTO.getUserType() == null || !Constants.CUSTOMER.equalsIgnoreCase(userDTO.getUserType())) {
            log.error("User type is not customer. Current user type: {}", userDTO.getUserType());
            throw new BadRequestException("Only customers are eligible to apply for a loan");
        }
    }

    private void validateUserExternalStatus(UserDTO userDTO) {
        log.info("Validating user external status: {}", userDTO.getExternalStatus());

        if (!Constants.ACTIVE.equalsIgnoreCase(userDTO.getExternalStatus())) {
            log.error("User external status is not active. Current status: {}", userDTO.getExternalStatus());
            throw new BadRequestException("User external account is not active. Current status: " + userDTO.getExternalStatus());
        }
    }

    private void validateScoreCardLimit(BigDecimal requestedAmount, ScoreCardDTO scoreCardDTO) {
        log.info("Validating score card limit for requested amount: {}", requestedAmount);

        BigDecimal limitAmount = scoreCardDTO.getLimitAmount();

        if (limitAmount == null || limitAmount.compareTo(BigDecimal.ZERO) <= 0) {
            log.error("Score card limit amount is not available or invalid: {}", limitAmount);
            throw new BadRequestException("Credit limit not available");
        }

        if (requestedAmount.compareTo(limitAmount) > 0) {
            log.error("Requested amount {} exceeds score card limit {}", requestedAmount, limitAmount);
            throw new BadRequestException("Requested amount " + requestedAmount +
                    " exceeds your credit limit of " + limitAmount);
        }
    }

    private void validateAmount(BigDecimal amount, ProductDTO productDTO) {
        log.info("Validating requested amount: {} against product limits", amount);

        if (amount.compareTo(productDTO.getMinimumAmount()) < 0) {
            log.error("Requested amount {} is less than minimum allowed {}", amount, productDTO.getMinimumAmount());
            throw new BadRequestException("Requested amount " + amount +
                    " is less than minimum allowed " + productDTO.getMinimumAmount());
        }

        if (amount.compareTo(productDTO.getMaximumAmount()) > 0) {
            log.error("Requested amount {} is more than maximum allowed {}", amount, productDTO.getMaximumAmount());
            throw new BadRequestException("Requested amount " + amount +
                    " is more than maximum allowed " + productDTO.getMaximumAmount());
        }
    }

    private void validateCollateral(CollateralDTO collateralDTO) {
        log.info("Validating collateral: {}", collateralDTO);

        if (collateralDTO == null) {
            log.error("Collateral information is missing");
            throw new BadRequestException("Collateral information is required");
        }

        if (collateralDTO.getLocation() == null || !Constants.IN_STORE.equalsIgnoreCase(collateralDTO.getLocation())) {
            log.error("Invalid collateral location: {}. Collateral number: {}", collateralDTO.getLocation(), collateralDTO.getCollateralNumber());
            throw new BadRequestException("Collateral location not in store.");
        }
    }
}
