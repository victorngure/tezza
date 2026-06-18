package com.tezza.gatewayservice.saga.userservice.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.userservice.criteria.CustomerCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.CustomerDTO;
import com.tezza.gatewayservice.shared.constants.endpoints.UserServiceEndpoints;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

import static com.tezza.gatewayservice.shared.utils.RequestUtils.getStringObjectHashMap;

@Service
public class CustomerService {
    private final HttpUtility httpUtility;
    private final BaseUrl baseUrl;

    public CustomerService(HttpUtility httpUtility, BaseUrl baseUrl) {
        this.httpUtility = httpUtility;
        this.baseUrl = baseUrl;
    }

    public GenericResponse save(CustomerDTO request) {
        return httpUtility.sendSyncPostRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.CUSTOMERS,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse update(Long id, CustomerDTO request) {
        return httpUtility.sendSyncPutRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.CUSTOMERS + "/" + id,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse findByCriteria(CustomerCriteria criteria, Pageable pageable) {
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.CUSTOMERS,
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse countByCriteria(CustomerCriteria criteria) {
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("criteria", criteria);
        return httpUtility.sendSyncGetRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.CUSTOMERS + "/count",
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse findOne(Long id) {
        return httpUtility.sendSyncGetRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.CUSTOMERS + "/" + id,
                new HashMap<>(),
                GenericResponse.class
        );
    }
}
