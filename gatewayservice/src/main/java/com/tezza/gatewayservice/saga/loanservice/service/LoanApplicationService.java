package com.tezza.gatewayservice.saga.loanservice.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.loanservice.criteria.LoanApplicationCriteria;
import com.tezza.gatewayservice.saga.loanservice.dto.LoanApplicationDTO;
import com.tezza.gatewayservice.saga.productservice.dto.ProductDTO;
import com.tezza.gatewayservice.saga.productservice.service.ProductService;
import com.tezza.gatewayservice.saga.userservice.dto.CollateralDTO;
import com.tezza.gatewayservice.saga.userservice.dto.ScoreCardDTO;
import com.tezza.gatewayservice.saga.userservice.dto.UserDTO;
import com.tezza.gatewayservice.saga.userservice.service.AuthService;
import com.tezza.gatewayservice.saga.userservice.service.CollateralService;
import com.tezza.gatewayservice.saga.userservice.service.ScoreCardService;
import com.tezza.gatewayservice.saga.userservice.service.UserService;
import com.tezza.gatewayservice.shared.constants.Constants;
import com.tezza.gatewayservice.shared.constants.endpoints.LoanServiceEndpoints;
import com.tezza.gatewayservice.shared.exceptions.BadRequestException;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.service.CustomerNotificationPublisher;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import static com.tezza.gatewayservice.shared.utils.RequestUtils.getStringObjectHashMap;

@Service
public class LoanApplicationService {
    private static final Logger log = LoggerFactory.getLogger(LoanApplicationService.class);

    private final BaseUrl baseUrl;
    private final AuthService authService;
    private final UserService userService;
    private final HttpUtility httpUtility;
    private final ProductService productService;
    private final ScoreCardService scoreCardService;
    private final CollateralService collateralService;
    private final LoanApplicationValidator loanApplicationValidator;
    private final LoanApplicationMakerCheckerService loanApplicationMakerCheckerService;
    private final CustomerNotificationPublisher customerNotificationPublisher;

    public LoanApplicationService(
            BaseUrl baseUrl,
            AuthService authService,
            HttpUtility httpUtility,
            UserService userService,
            ProductService productService,
            ScoreCardService scoreCardService,
            CollateralService collateralService,
            LoanApplicationValidator loanApplicationValidator,
            LoanApplicationMakerCheckerService loanApplicationMakerCheckerService,
            CustomerNotificationPublisher customerNotificationPublisher) {
        this.baseUrl = baseUrl;
        this.authService = authService;
        this.userService = userService;
        this.httpUtility = httpUtility;
        this.productService = productService;
        this.scoreCardService = scoreCardService;
        this.collateralService = collateralService;
        this.loanApplicationValidator = loanApplicationValidator;
        this.loanApplicationMakerCheckerService = loanApplicationMakerCheckerService;
        this.customerNotificationPublisher = customerNotificationPublisher;
    }

    public Object save(LoanApplicationDTO request, String token){
        log.info("Saving loan application for amount:{}", request.getAmount());

        if(request == null || request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            log.error("Invalid loan application or amount");
            throw new BadRequestException("Loan application or amount cannot be null");
        }

        if(request.getPin() == null || request.getPin().isEmpty()) {
            log.error("PIN is required for loan application");
            throw new BadRequestException("PIN is required for loan application");
        }

        UserDTO userDTO = userService.getUserDetails(token);

        try {
            authService.authenticateUser(userDTO.getUsername(), request.getPin());

            ScoreCardDTO scoreCardDTO = scoreCardService.getUserScoreCard(userDTO.getId());
            CollateralDTO collateralDTO = collateralService.getCollateralsInStore(userDTO.getId());
            ProductDTO productDTO = productService.getUserProduct(collateralDTO.getCollateralType());

            loanApplicationValidator.validateLoanApplication(
                    request.getAmount(),
                    userDTO,
                    scoreCardDTO,
                    productDTO,
                    collateralDTO
            );

            request = populateLoanApplication(request, userDTO, productDTO);
            request.setPin(null);

            log.info("Submitting validated loan application: {}", request);
            return loanApplicationMakerCheckerService.submit(request);
        } catch (RuntimeException e) {
            notifyLoanApplicationFailure(userDTO.getPhoneNumber());
            throw e;
        }
    }

    private void notifyLoanApplicationFailure(String phoneNumber) {
        try {
            customerNotificationPublisher.sendAll(phoneNumber, Constants.LOAN_APPLICATION_FAILED_MESSAGE);
        } catch (Exception notificationError) {
            log.error("Failed to publish loan application failure notification for phone number {}",
                    phoneNumber,
                    notificationError);
        }
    }

    public LoanApplicationDTO populateLoanApplication(
            LoanApplicationDTO loanApplicationDTO,
            UserDTO userDTO,
            ProductDTO productDTO) {
        log.info("Populating new loan application: {}", loanApplicationDTO);

        loanApplicationDTO.setCustomerId(userDTO.getId());
        loanApplicationDTO.setCustomerName(userDTO.getFullNames());
        loanApplicationDTO.setNationalId(userDTO.getNationalId());
        loanApplicationDTO.setPhoneNumber(userDTO.getPhoneNumber());

        loanApplicationDTO.setProductId(productDTO.getId());
        loanApplicationDTO.setProductName(productDTO.getProductName());
        loanApplicationDTO.setProductCode(productDTO.getProductCode());
        loanApplicationDTO.setLoanTerm(productDTO.getMaximumTenure());
        loanApplicationDTO.setRepaymentFrequency(productDTO.getRepaymentFrequency());

        return loanApplicationDTO;
    }

    public GenericResponse update(Long id, LoanApplicationDTO request) {
        log.info("Updating loan application with id {}: {}", id, request);
        return httpUtility.sendSyncPutRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_APPLICATIONS + "/" + id,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse findByCriteria(LoanApplicationCriteria criteria, Pageable pageable) {
        log.info("Finding loan applications by criteria: {}, pageable: {}", criteria, pageable);
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_APPLICATIONS,
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse countByCriteria(LoanApplicationCriteria criteria) {
        log.info("Counting loan applications by criteria: {}", criteria);
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("criteria", criteria);
        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_APPLICATIONS + "/count",
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse findOne(Long id) {
        log.info("Finding loan application by id: {}", id);
        return httpUtility.sendSyncGetRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_APPLICATIONS + "/" + id,
                new HashMap<>(),
                GenericResponse.class
        );
    }

    public GenericResponse delete(Long id) {
        log.info("Deleting loan application by id: {}", id);
        return httpUtility.sendSyncDeleteRequest(
                baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_APPLICATIONS + "/" + id,
                GenericResponse.class
        );
    }
}

