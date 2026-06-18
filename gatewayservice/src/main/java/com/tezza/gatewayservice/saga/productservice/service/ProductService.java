package com.tezza.gatewayservice.saga.productservice.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tezza.gatewayservice.network.HttpUtility;
import com.tezza.gatewayservice.saga.productservice.criteria.ProductCriteria;
import com.tezza.gatewayservice.saga.productservice.dto.ProductDTO;
import com.tezza.gatewayservice.shared.constants.endpoints.ProductServiceEndpoints;
import com.tezza.gatewayservice.shared.exceptions.BadRequestException;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.pagination.PagedResponse;
import com.tezza.gatewayservice.shared.utils.BaseUrl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tech.jhipster.service.filter.StringFilter;

import java.util.HashMap;
import java.util.Map;

import static com.tezza.gatewayservice.shared.utils.RequestUtils.getStringObjectHashMap;

@Service
public class ProductService {
    private static final Logger log = LoggerFactory.getLogger(ProductService.class);

    private final BaseUrl baseUrl;
    private final HttpUtility httpUtility;
    private final ObjectMapper objectMapper;

    public ProductService(
            BaseUrl baseUrl,
            HttpUtility httpUtility,
            ObjectMapper objectMapper) {
        this.baseUrl = baseUrl;
        this.httpUtility = httpUtility;
        this.objectMapper = objectMapper;
    }

    public GenericResponse sync() {
        return httpUtility.sendSyncGetRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.PRODUCTS + "/sync",
                null,
                GenericResponse.class
        );
    }

    public GenericResponse save(ProductDTO request) {
        log.info("Saving new product: {}", request);
        return httpUtility.sendSyncPostRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.PRODUCTS,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse update(Long id, ProductDTO request) {
        log.info("Updating product with id {}: {}", id, request);

        return httpUtility.sendSyncPutRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.PRODUCTS + "/" + id,
                request,
                GenericResponse.class
        );
    }

    public GenericResponse findByCriteria(ProductCriteria criteria, Pageable pageable) {
        log.info("Finding products by criteria: {}, pageable: {}", criteria, pageable);
        Map<String, Object> queryParams = getStringObjectHashMap(criteria, pageable);
        return httpUtility.sendSyncGetRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.PRODUCTS,
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse countByCriteria(ProductCriteria criteria) {
        log.info("Counting products by criteria: {}", criteria);
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("criteria", criteria);
        return httpUtility.sendSyncGetRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.PRODUCTS + "/count",
                queryParams,
                GenericResponse.class
        );
    }

    public GenericResponse findOne(Long id) {
        log.info("Finding product by id: {}", id);
        return httpUtility.sendSyncGetRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.PRODUCTS + "/" + id,
                new HashMap<>(),
                GenericResponse.class
        );
    }

    public GenericResponse delete(Long id) {
        log.info("Deleting product by id: {}", id);
        return httpUtility.sendSyncDeleteRequest(
                baseUrl.productServiceBaseUrl() + ProductServiceEndpoints.PRODUCTS + "/" + id,
                GenericResponse.class
        );
    }

    public ProductDTO getUserProduct(String collateralType) {
        log.info("Getting product by collateral type: {}", collateralType);

        ProductCriteria criteria = new ProductCriteria();

        StringFilter productTypeFilter = new StringFilter();
        productTypeFilter.setEquals(collateralType);

        criteria.setProductType(productTypeFilter);

        GenericResponse response = findByCriteria(criteria, PageRequest.of(0, 1));
        if(response == null || response.getData() == null) {
            log.error("No products found for collateral type: {}", collateralType);
            throw new BadRequestException("No products found for collateral type: " + collateralType);
        }

        PagedResponse<ProductDTO> productDTOList = objectMapper.convertValue(
                response.getData(),
                new TypeReference<PagedResponse<ProductDTO>>() {}
        );

        if(productDTOList == null || productDTOList.getContent().isEmpty()) {
            log.error("No products found for collateral type: {}", collateralType);
            throw new BadRequestException("No products found for collateral type: " + collateralType);
        }

        log.info("Found {} products for collateral type: {}", productDTOList.getContent().size(), collateralType);
        return productDTOList.getContent().get(0);
    }
}