package com.tezza.gatewayservice.saga.reportservice.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.reportservice.criteria.CollectionReportCriteria;
import com.tezza.gatewayservice.saga.reportservice.criteria.CustomerReportCriteria;
import com.tezza.gatewayservice.saga.reportservice.criteria.DisbursementReportCriteria;
import com.tezza.gatewayservice.saga.reportservice.criteria.LoanRegisterCriteria;
import com.tezza.gatewayservice.saga.reportservice.criteria.QualifiedTopupReportCriteria;
import com.tezza.gatewayservice.shared.constants.endpoints.LoanServiceEndpoints;
import com.tezza.gatewayservice.shared.constants.endpoints.UserServiceEndpoints;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Map;

import static com.tezza.gatewayservice.shared.utils.RequestUtils.getStringObjectHashMap;

@Service
public class ReportService {

    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;
    private final ObjectMapper objectMapper;

    public ReportService(
            BaseUrl baseUrl,
            HttpUtility httpUtility,
            ObjectMapper objectMapper) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
        this.objectMapper = objectMapper;
    }

    public GenericResponse getCustomerReport(CustomerReportCriteria criteria) {
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, Pageable.unpaged());
        return httpUtility.sendSyncGetRequest(baseUrl.userServiceBaseUrl() + UserServiceEndpoints.CUSTOMER_REPORTS, queryParams, GenericResponse.class);
    }

    public GenericResponse getLoanRegisterReport(LoanRegisterCriteria criteria) {
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, Pageable.unpaged());
        return httpUtility.sendSyncGetRequest(baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.LOAN_REGISTER, queryParams, GenericResponse.class);
    }

    public GenericResponse getDisbursementReport(DisbursementReportCriteria criteria) {
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, Pageable.unpaged());
        return httpUtility.sendSyncGetRequest(baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.DISBURSEMENT_REPORT, queryParams, GenericResponse.class);
    }

    public GenericResponse getCollectionReport(CollectionReportCriteria criteria) {
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, Pageable.unpaged());
        return httpUtility.sendSyncGetRequest(baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.COLLECTION_REPORT, queryParams, GenericResponse.class);
    }

    public GenericResponse getQualifiedTopupReport(QualifiedTopupReportCriteria criteria) {
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, Pageable.unpaged());
        return httpUtility.sendSyncGetRequest(baseUrl.loanServiceBaseUrl() + LoanServiceEndpoints.QUALIFIED_TOPUP_REPORT, queryParams, GenericResponse.class);
    }
}
