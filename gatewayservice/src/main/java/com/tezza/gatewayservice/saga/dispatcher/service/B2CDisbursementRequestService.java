package com.tezza.gatewayservice.saga.dispatcher.service;

import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.dispatcher.criteria.B2CDisbursementRequestCriteria;
import com.tezza.gatewayservice.shared.constants.endpoints.DispatcherEndpoints;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Map;

import static com.tezza.gatewayservice.shared.utils.RequestUtils.getStringObjectHashMap;

@Service
public class B2CDisbursementRequestService {
    private static final Logger log = LoggerFactory.getLogger(B2CDisbursementRequestService.class);

    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;

    public B2CDisbursementRequestService(BaseUrl baseUrl, HttpUtility httpUtility) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
    }

    public GenericResponse findOne(Long id) {
        log.info("Getting B2C disbursement request id {}", id);
        return httpUtility.sendSyncGetRequest(
                baseUrl.dispatcherUrl() + DispatcherEndpoints.B2C_DISBURSEMENT_REQUEST + "/" + id,
                null,
                GenericResponse.class
        );
    }

    public GenericResponse findByCriteria(B2CDisbursementRequestCriteria criteria, Pageable pageable) {
        log.info("Finding B2C disbursement requests by criteria: {}, pageable: {}", criteria, pageable);
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(
                baseUrl.dispatcherUrl() + DispatcherEndpoints.B2C_DISBURSEMENT_REQUEST,
                queryParams,
                GenericResponse.class
        );
    }
}
