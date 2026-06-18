package com.mwananchigo.productservice.service;

import com.mwananchigo.productservice.criteria.ProductCriteria;
import com.mwananchigo.productservice.criteria.ProductRequestCriteria;
import com.mwananchigo.productservice.dao.ProductRequestDao;
import com.mwananchigo.productservice.dto.ProductDTO;
import com.mwananchigo.productservice.dto.ProductRequestDTO;
import com.mwananchigo.productservice.dynamics.network.DynamicsRestClient;
import com.mwananchigo.productservice.dynamics.request.ProductRequestBuilder;
import com.mwananchigo.productservice.dynamics.response.ProductResponseBuilder;
import com.mwananchigo.productservice.mapper.ProductRequestMapper;
import com.mwananchigo.productservice.model.Product;
import com.mwananchigo.productservice.model.ProductRequest;
import com.mwananchigo.productservice.shared.constants.Constants;
import com.mwananchigo.productservice.specification.ProductRequestSpecification;
import com.mwananchigo.productservice.specification.ProductSpecification;
import org.apache.coyote.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductRequestService {
    private static final Logger log = LoggerFactory.getLogger(ProductRequestService.class);

    private final ProductRequestDao productRequestDao;
    private final DynamicsRestClient dynamicsRestClient;
    private final ProductRequestMapper productRequestMapper;
    private final ProductRequestBuilder productRequestBuilder;
    private final ProductResponseBuilder productResponseBuilder;

    public ProductRequestService(
            ProductRequestDao productRequestDao,
            DynamicsRestClient dynamicsRestClient,
            ProductRequestMapper productRequestMapper,
            ProductRequestBuilder productRequestBuilder,
            ProductResponseBuilder productResponseBuilder) {
        this.productRequestDao = productRequestDao;
        this.dynamicsRestClient = dynamicsRestClient;
        this.productRequestMapper = productRequestMapper;
        this.productRequestBuilder = productRequestBuilder;
        this.productResponseBuilder = productResponseBuilder;
    }

    public List<ProductDTO> initialize() throws BadRequestException {
        log.debug("initialize products");

        String requestBody = productRequestBuilder.build();
        log.debug("requestBody: {}", requestBody);

        ProductRequestDTO productRequestDTO = new ProductRequestDTO();
        productRequestDTO.setRequestPayload(requestBody);
        productRequestDTO.setStatus(Constants.PENDING);

        productRequestDTO = save(productRequestDTO);
        log.debug("Saved ProductRequestDTO: {}", productRequestDTO);

        if(productRequestDTO == null || productRequestDTO.getRequestPayload() == null) {
            log.error("Request payload is null");
            throw new BadRequestException("Unable to build request payload.");
        }

        ResponseEntity<?> response = dynamicsRestClient.sendRequest(productRequestDTO.getRequestPayload(), Constants.PRODUCTREQUEST);
        log.debug("Received response from Dynamics: {}", response);

        if(!response.getStatusCode().is2xxSuccessful()) {
            log.error("Received response from Dynamics: {}", response);

            productRequestDTO.setStatus(Constants.FAILED);
            productRequestDTO.setResponsePayload(response != null ? response.toString() : "No response");
            productRequestDTO = update(productRequestDTO.getId(), productRequestDTO);
            throw new BadRequestException("Failed to retrieve products from Dynamics.");
        }

        productRequestDTO.setStatus(Constants.SUCCESS);
        productRequestDTO.setResponsePayload(response != null ? response.toString() : "No response");
        productRequestDTO = update(productRequestDTO.getId(), productRequestDTO);
        return parseResponse(response, productRequestDTO);
    }

    public List<ProductDTO> parseResponse(ResponseEntity<?> response, ProductRequestDTO productRequestDTO) throws BadRequestException {
        if (response == null || response.getBody() == null) {
            log.error("Response from Dynamics is null");
            throw new BadRequestException("No response from Dynamics.");
        }

        String responseBody = response.getBody().toString();
        List<ProductDTO> productDTOList = productResponseBuilder.parse(responseBody, Constants.PRODUCTREQUEST);

        if(productDTOList == null || productDTOList.isEmpty()) {
            log.info("Response from Dynamics is empty");
            return null;
        }

        return productDTOList;
    }

    public ProductRequestDTO save(ProductRequestDTO dto) {
        log.info("Service: Saving ProductRequest: {}", dto);
        ProductRequest entity = productRequestMapper.toEntity(dto);
        entity = productRequestDao.save(entity);
        return productRequestMapper.toDto(entity);
    }

    public ProductRequestDTO update(Long id, ProductRequestDTO dto) {
        log.info("Service: Updating ProductRequest with id {}: {}", id, dto);
        ProductRequest entity = productRequestDao.findById(id)
                .orElseThrow(() -> new RuntimeException("ProductRequest not found"));
        entity.setRequestPayload(dto.getRequestPayload());
        entity.setResponsePayload(dto.getResponsePayload());
        entity.setStatus(dto.getStatus());
        entity = productRequestDao.save(entity);
        return productRequestMapper.toDto(entity);
    }

    public Page<ProductRequestDTO> findByCriteria(ProductRequestCriteria criteria, Pageable pageable) {
        log.debug("Request to get Products Requests by criteria: {}", criteria);

        Specification<ProductRequest> specification = ProductRequestSpecification.byCriteria(criteria);
        return productRequestDao.findAll(specification, pageable)
                .map(productRequestMapper::toDto);
    }

    public ProductRequestDTO findOne(Long id) {
        log.info("Service: Retrieving ProductRequest with id {}", id);
        Optional<ProductRequest> entity = productRequestDao.findById(id);
        return entity.map(productRequestMapper::toDto)
                .orElseThrow(() -> new RuntimeException("ProductRequest not found"));
    }

    public void delete(Long id) {
        log.info("Service: Deleting ProductRequest with id {}", id);
        productRequestDao.deleteById(id);
    }
}