package com.tezza.gatewayservice.saga.productservice.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.productservice.dto.ProductDTO;
import com.tezza.gatewayservice.saga.productservice.dto.QuoteDTO;
import com.tezza.gatewayservice.saga.userservice.dto.CollateralDTO;
import com.tezza.gatewayservice.saga.userservice.dto.UserDTO;
import com.tezza.gatewayservice.saga.userservice.service.CollateralService;
import com.tezza.gatewayservice.saga.userservice.service.UserService;
import com.tezza.gatewayservice.shared.constants.endpoints.ProductServiceEndpoints;
import com.tezza.gatewayservice.shared.exceptions.BadRequestException;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class QuoteService {
    private static final Logger log = LoggerFactory.getLogger(QuoteService.class);

    private final BaseUrl baseUrl;
    private final UserService userService;
    private final HttpUtility httpUtility;
    private final ObjectMapper objectMapper;
    private final ProductService productService;
    private final CollateralService collateralService;

    public QuoteService(
            BaseUrl baseUrl,
            HttpUtility httpUtility,
            UserService userService,
            ObjectMapper objectMapper,
            ProductService productService,
            CollateralService collateralService) {
        this.baseUrl = baseUrl;
        this.userService = userService;
        this.httpUtility = httpUtility;
        this.objectMapper = objectMapper;
        this.productService = productService;
        this.collateralService = collateralService;
    }

    public GenericResponse save(QuoteDTO quoteDTO, String token) {
        log.info("Getting quote for user");

        if(quoteDTO == null || quoteDTO.getAmountRequested() == null || quoteDTO.getAmountRequested().compareTo(BigDecimal.ZERO) <= 0) {
            log.error("Invalid loan application or amount");
            throw new BadRequestException("Loan application or amount cannot be null");
        }

        UserDTO userDTO = userService.getUserDetails(token);
        CollateralDTO collateralDTO = collateralService.getCollateralsInStore(userDTO.getId());
        ProductDTO productDTO = productService.getUserProduct(collateralDTO.getCollateralType());

        quoteDTO = populateQuote(quoteDTO, productDTO, userDTO);

        return httpUtility.sendSyncPostRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.QUOTES,
                quoteDTO,
                GenericResponse.class
        );
    }

    public QuoteDTO populateQuote(QuoteDTO quoteDTO, ProductDTO productDTO, UserDTO userDTO) {
        log.info("Populating quote for product: {} and user: {}", productDTO.getProductCode(), userDTO.getId());

        quoteDTO.setProductCode(productDTO.getProductCode());
        quoteDTO.setProductName(productDTO.getProductName());

        return quoteDTO;
    }
}
