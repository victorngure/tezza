package com.tezza.gatewayservice.saga.userservice.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.userservice.criteria.CollateralCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.CollateralDTO;
import com.tezza.gatewayservice.shared.constants.Constants;
import com.tezza.gatewayservice.shared.constants.endpoints.UserServiceEndpoints;
import com.tezza.gatewayservice.shared.exceptions.BadRequestException;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.pagination.PagedResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.util.HashMap;
import java.util.Map;

import static com.tezza.gatewayservice.shared.utils.RequestUtils.getStringObjectHashMap;

@Service
public class CollateralService {
    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;
    private final ObjectMapper objectMapper;

    public CollateralService(
            HttpUtility httpUtility,
            BaseUrl baseUrl,
            ObjectMapper objectMapper) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
        this.objectMapper = objectMapper;
    }

    public GenericResponse save(CollateralDTO request) {
        return httpUtility.sendSyncPostRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.COLLATERALS,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse update(Long id, CollateralDTO request) {
        return httpUtility.sendSyncPutRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.COLLATERALS + "/" + id,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse findByCriteria(CollateralCriteria criteria, Pageable pageable) {
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.COLLATERALS,
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse countByCriteria(CollateralCriteria criteria) {
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("criteria", criteria);
        return httpUtility.sendSyncGetRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.COLLATERALS + "/count",
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse findOne(Long id) {
        return httpUtility.sendSyncGetRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.COLLATERALS + "/" + id,
                new HashMap<>(),
                GenericResponse.class
        );
    }

    public GenericResponse delete(Long id) {
        return httpUtility.sendSyncDeleteRequest(
                baseUrl.userServiceBaseUrl() + UserServiceEndpoints.COLLATERALS + "/" + id,
                GenericResponse.class
        );
    }

    public CollateralDTO getCollateralsInStore(Long userId) {
        log.info("Fetching default collateral for user ID: {}", userId);

        CollateralCriteria criteria = new CollateralCriteria();

        LongFilter userIdFilter = new LongFilter();
        userIdFilter.setEquals(userId);

        StringFilter locationFilter = new StringFilter();
        locationFilter.setEquals(Constants.IN_STORE);

        StringFilter statusFilter = new StringFilter();
        statusFilter.setEquals(Constants.APPROVED_COLLATERAL_STATUS);

        criteria.setLocation(locationFilter);
        criteria.setStatus(statusFilter);
        criteria.setUserId(userIdFilter);
        criteria.setDistinct(true);

        GenericResponse response = findByCriteria(criteria, PageRequest.of(0, 1));
        if(response == null || response.getData() == null) {
            log.error("No collaterals found for user ID: {}", userId);
            throw new BadRequestException("No collaterals found for user.");
        }

        PagedResponse<CollateralDTO> collateralDTOs = objectMapper.convertValue(
                response.getData(),
                new TypeReference<PagedResponse<CollateralDTO>>() {}
        );

        if(collateralDTOs == null || collateralDTOs.getContent().isEmpty()) {
            log.error("No collaterals found for user ID: {}", userId);
            throw new BadRequestException("No collaterals found for user.");
        }

        log.info("Collaterals found for user ID: {}", userId);
        return collateralDTOs.getContent().get(0);
    }
}