package com.mwananchigo.productservice.service;

import com.mwananchigo.productservice.criteria.ChargeRequestCriteria;
import com.mwananchigo.productservice.dao.ChargeDao;
import com.mwananchigo.productservice.dao.ChargesRequestDao;
import com.mwananchigo.productservice.dao.ProductDao;
import com.mwananchigo.productservice.dto.ChargeDTO;
import com.mwananchigo.productservice.dto.ChargeRequestDTO;
import com.mwananchigo.productservice.dynamics.network.DynamicsRestClient;
import com.mwananchigo.productservice.dynamics.request.ChargeRequestBuilder;
import com.mwananchigo.productservice.dynamics.response.ChargeResponseBuilder;
import com.mwananchigo.productservice.mapper.ChargesRequestMapper;
import com.mwananchigo.productservice.model.ChargeRequest;
import com.mwananchigo.productservice.shared.constants.Constants;
import com.mwananchigo.productservice.specification.ChargeRequestSpecification;
import org.apache.coyote.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
@Transactional
public class ChargeRequestService {
    private final Logger log = LoggerFactory.getLogger(ChargeRequestService.class);

    private final ProductDao productDao;
    private final ChargeService chargeService;
    private final ChargesRequestDao chargesRequestDao;
    private final DynamicsRestClient dynamicsRestClient;
    private final ChargesRequestMapper chargesRequestMapper;
    private final ChargeRequestBuilder chargeRequestBuilder;
    private final ChargeResponseBuilder chargeResponseBuilder;

    public ChargeRequestService(
            ProductDao productDao,
            ChargeService chargeService,
            ChargesRequestDao chargesRequestDao,
            DynamicsRestClient dynamicsRestClient,
            ChargesRequestMapper chargesRequestMapper,
            ChargeRequestBuilder chargeRequestBuilder,
            ChargeResponseBuilder chargeResponseBuilder) {
        this.productDao = productDao;
        this.chargeService = chargeService;
        this.chargesRequestDao = chargesRequestDao;
        this.dynamicsRestClient = dynamicsRestClient;
        this.chargesRequestMapper = chargesRequestMapper;
        this.chargeRequestBuilder = chargeRequestBuilder;
        this.chargeResponseBuilder = chargeResponseBuilder;
    }

    public List<ChargeDTO> save(ChargeRequestDTO chargesRequestDTO) throws BadRequestException {
        log.debug("Request to save ChargeRequest : {}", chargesRequestDTO);

        if(chargesRequestDTO == null || chargesRequestDTO.getProductCode() == null){
            log.error("ChargeRequestDTO is missing required fields: {}", chargesRequestDTO);
            throw new BadRequestException("Invalid ChargeRequest data");
        }

        if(!productDao.existsByProductCode(chargesRequestDTO.getProductCode())) {
            log.error("Product not found with code: {}", chargesRequestDTO.getProductCode());
            throw new BadRequestException("Product not found");
        }

        String requestBody = chargeRequestBuilder.build(chargesRequestDTO.getProductCode());
        log.info("Generated request body for ChargeRequest: {}", requestBody);

        chargesRequestDTO.setRequestPayload(requestBody);
        chargesRequestDTO.setStatus(Constants.PENDING);

        ChargeRequest entity = chargesRequestMapper.toEntity(chargesRequestDTO);
        entity = chargesRequestDao.save(entity);
        log.info("ChargeRequest saved with id: {}", entity.getId());

        return sendChargeRequest(chargesRequestMapper.toDto(entity));
    }

    public List<ChargeDTO> sendChargeRequest(ChargeRequestDTO chargesRequestDTO) throws BadRequestException {
        log.info("Sending ChargeRequest to external system: {}", chargesRequestDTO);

        ResponseEntity<?> response = dynamicsRestClient.sendRequest(chargesRequestDTO.getRequestPayload(), Constants.CHARGEREQUEST);
        log.debug("Received response from Dynamics: {}", response);

        if (response == null || response.getBody() == null) {
            log.error("No response received from Dynamics.");
            throw new BadRequestException("No charges found in response");
        }

        if (response.getStatusCode().is2xxSuccessful()) {
            log.info("Response received successfully for ChargeRequest id: {}", chargesRequestDTO.getId());
            return processResponse(response.getBody().toString(), chargesRequestDTO);
        } else {
            log.error("Failed to send ChargeRequest. Status Code: {}, Body: {}", response.getStatusCode(), response.getBody());

            chargesRequestDTO.setResponsePayload(response.getBody().toString());
            chargesRequestDTO.setStatus(Constants.FAILED);
            update(chargesRequestDTO.getId(), chargesRequestDTO);

            throw new BadRequestException("Failed to send charge request: " + response.getBody());
        }
    }

    public List<ChargeDTO> processResponse(String response, ChargeRequestDTO chargeRequestDTO) throws BadRequestException {
        log.debug("Processing response for ChargeRequest id {}: {}", chargeRequestDTO.getId(), response);
        List<ChargeDTO> chargeDTO = chargeResponseBuilder.parse(response, Constants.CHARGEREQUEST);

        chargeRequestDTO.setResponsePayload(response);
        chargeRequestDTO.setStatus(Constants.SUCCESS);

        update(chargeRequestDTO.getId(), chargeRequestDTO);

        if(chargeDTO != null && !chargeDTO.isEmpty()) {
            chargeService.bulkSave(chargeDTO, chargeRequestDTO.getProductCode());
        }

        return chargeDTO;
    }

    public ChargeRequestDTO update(Long id, ChargeRequestDTO chargesRequestDTO) {
        log.debug("Request to update ChargeRequest : {}", chargesRequestDTO);

        if(!chargesRequestDao.existsById(id)) {
            log.error("ChargesRequest not found with id: {}", id);
            throw new IllegalArgumentException("ChargeRequest not found");
        }
        ChargeRequest entity = chargesRequestMapper.toEntity(chargesRequestDTO);
        entity = chargesRequestDao.save(entity);

        log.info("ChargeRequest updated with id: {}", entity.getId());
        return chargesRequestMapper.toDto(entity);
    }

    @Transactional(readOnly = true)
    public ChargeRequestDTO findOne(Long id) {
        log.debug("Request to get ChargeRequest : {}", id);
        ChargeRequest entity = chargesRequestDao.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("ChargeRequest not found"));
        log.info("ChargeRequest found: {}", entity);
        return chargesRequestMapper.toDto(entity);
    }

    @Transactional(readOnly = true)
    public Page<ChargeRequestDTO> findByCriteria(ChargeRequestCriteria criteria, Pageable pageable) {
        log.debug("Request to get ChargesRequests by criteria: {}", criteria);
        Page<ChargeRequest> page = chargesRequestDao.findAll(
            ChargeRequestSpecification.byCriteria(criteria), pageable
        );
        log.info("ChargesRequests found: {}", page.getTotalElements());
        return page.map(chargesRequestMapper::toDto);
    }

    public void delete(Long id) {
        log.debug("Request to delete ChargeRequest : {}", id);
        chargesRequestDao.deleteById(id);
        log.info("ChargeRequest deleted: {}", id);
    }
}