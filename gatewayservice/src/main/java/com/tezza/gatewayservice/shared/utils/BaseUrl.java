package com.tezza.gatewayservice.shared.utils;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BaseUrl {
    @Value("${user.service.url}")
    private String userServiceUrl;

    @Value("${credit.service.url}")
    private String creditServiceUrl;

    @Value("${product.service.url}")
    private String productServiceUrl;

    @Value("${loan.service.url}")
    private String loanServiceUrl;

    @Value("${dispatcher.url}")
    private String dispatcherUrl;

    @Value("${communication.service.url}")
    private String communicationServiceUrl;

    public BaseUrl() {
    }

    public String userServiceBaseUrl() {
        return userServiceUrl;
    }

    public String creditServiceBaseUrl() {
        return creditServiceUrl;
    }

    public String productServiceBaseUrl() {
        return productServiceUrl;
    }

    public String loanServiceBaseUrl() {
        return loanServiceUrl;
    }

    public String dispatcherUrl() {
        return dispatcherUrl;
    }

    public String communicationServiceBaseUrl() {
        return communicationServiceUrl;
    }
}
