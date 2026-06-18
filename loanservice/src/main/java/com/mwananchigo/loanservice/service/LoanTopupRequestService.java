package com.mwananchigo.loanservice.service;

import com.mwananchigo.loanservice.criteria.LoanTopupRequestCriteria;
import com.mwananchigo.loanservice.dao.LoanTopupRequestDao;
import com.mwananchigo.loanservice.dto.LoanApplicationDTO;
import com.mwananchigo.loanservice.dto.LoanBookingRequestDTO;
import com.mwananchigo.loanservice.dto.LoanTopupRequestDTO;
import com.mwananchigo.loanservice.dynamics.network.DynamicsRestClient;
import com.mwananchigo.loanservice.dynamics.request.LoanTopupRequestBuilder;
import com.mwananchigo.loanservice.events.UpdateLoanApplicationStatus;
import com.mwananchigo.loanservice.mapper.LoanTopupRequestMapper;
import com.mwananchigo.loanservice.shared.constants.Constants;
import com.mwananchigo.loanservice.shared.exceptions.BadRequestException;
import com.mwananchigo.loanservice.specification.LoanTopupRequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class LoanTopupRequestService {
    private static final Logger log = LoggerFactory.getLogger(LoanTopupRequestService.class);

    private final DynamicsRestClient dynamicsRestClient;
    private final LoanTopupRequestDao loanTopupRequestDao;
    private final LoanTopupRequestMapper loanTopupRequestMapper;
    private final LoanTopupRequestBuilder loanTopupRequestBuilder;
    private final ApplicationEventPublisher applicationEventPublisher;

    public LoanTopupRequestService(
            DynamicsRestClient dynamicsRestClient,
            LoanTopupRequestDao loanTopupRequestDao,
            LoanTopupRequestMapper loanTopupRequestMapper,
            LoanTopupRequestBuilder loanTopupRequestBuilder,
            ApplicationEventPublisher applicationEventPublisher) {
        this.dynamicsRestClient = dynamicsRestClient;
        this.loanTopupRequestDao = loanTopupRequestDao;
        this.loanTopupRequestMapper = loanTopupRequestMapper;
        this.loanTopupRequestBuilder = loanTopupRequestBuilder;
        this.applicationEventPublisher = applicationEventPublisher;
    }

    public void prepareLoanTopupRequest(LoanApplicationDTO loanApplicationDTO) {
        log.debug("Preparing loan topup request for loan application id: {}", loanApplicationDTO.getId());

        String requestPayload = loanTopupRequestBuilder.build(
                loanApplicationDTO.getNationalId(),
                loanApplicationDTO.getAmount(),
                loanApplicationDTO.getProductCode(),
                loanApplicationDTO.getLoanTerm(),
                loanApplicationDTO.getLoanApplicationReference(),
                loanApplicationDTO.getPreviousLoanApplicationReference()
        );

        LoanTopupRequestDTO loanTopupRequest = new LoanTopupRequestDTO();

        loanTopupRequest.setMemberNumber(loanApplicationDTO.getNationalId());
        loanTopupRequest.setAmount(loanApplicationDTO.getAmount());
        loanTopupRequest.setProductType(loanApplicationDTO.getProductCode());
        loanTopupRequest.setLoanApplicationId(loanApplicationDTO.getId());
        loanTopupRequest.setLoanApplicationReference(loanApplicationDTO.getLoanApplicationReference());
        loanTopupRequest.setRequestPayload(requestPayload);
        loanTopupRequest.setStatus(Constants.PENDING);
        loanTopupRequest.setPreviousLoanReference(loanApplicationDTO.getLoanApplicationReference());

        save(loanTopupRequest);
    }

    public LoanTopupRequestDTO save(LoanTopupRequestDTO dto) {
        log.debug("Saving new loan topup request: {}", dto);
        var entity = loanTopupRequestMapper.toEntity(dto);
        entity = loanTopupRequestDao.save(entity);
        log.info("Loan topup request saved with id: {}", entity.getId());

        dto = loanTopupRequestMapper.toDto(entity);

        sendLoanTopupRequest(dto);
        return dto;
    }

    public void sendLoanTopupRequest(LoanTopupRequestDTO loanTopupRequestDTO) {
        log.info("Sending loan topup request: {}", loanTopupRequestDTO);

        ResponseEntity<?> response = dynamicsRestClient.sendRequest(loanTopupRequestDTO.getRequestPayload(), Constants.LOAN_TOP_UP_APPLICATION);
        log.debug("Received response from Dynamics: {}", response);

        if (response == null || response.getBody() == null || !response.getStatusCode().is2xxSuccessful()) {
            log.error("Received error response from dynamics.");

            loanTopupRequestDTO.setResponsePayload(response.getBody().toString());
            loanTopupRequestDTO.setStatus(Constants.FAILED);

            update(loanTopupRequestDTO.getId(), loanTopupRequestDTO);
            updateLoanApplication(loanTopupRequestDTO.getLoanApplicationId(), Constants.FAILED);

            throw new RuntimeException("An error occurred when processing the request.");
        }

        log.info("Response received successfully for loanTopupRequestDTO id: {}", loanTopupRequestDTO.getId());
        processResponse(response.getBody().toString(), loanTopupRequestDTO);
    }

    public void processResponse(String response, LoanTopupRequestDTO loanTopupRequestDTO) {
        log.debug("Processing response for loanTopupRequestDTO id {}: {}", loanTopupRequestDTO.getId(), response);

        loanTopupRequestDTO.setResponsePayload(response);
        loanTopupRequestDTO.setStatus(Constants.SUCCESS);

        if(loanTopupRequestDTO != null && loanTopupRequestDTO.getLoanApplicationId() != null) {
            log.info("Updating loan application status for loan application id: {}", loanTopupRequestDTO.getLoanApplicationId());
            updateLoanApplication(loanTopupRequestDTO.getLoanApplicationId(), Constants.PENDING_DISBURSEMENT);
        }

        update(loanTopupRequestDTO.getId(), loanTopupRequestDTO);
    }

    public void updateLoanApplication(Long loanApplicationId, String status) {
        UpdateLoanApplicationStatus event = new UpdateLoanApplicationStatus(loanApplicationId, status);
        applicationEventPublisher.publishEvent(event);
    }

    public LoanTopupRequestDTO update(Long id, LoanTopupRequestDTO dto) {
        if (id == null) {
            log.error("Loan topup request ID must not be null for update.");
            throw new BadRequestException("Loan topup request ID must not be null for update.");
        }
        if (!loanTopupRequestDao.existsById(id)) {
            log.error("Loan topup request with id {} not found for update.", id);
            throw new BadRequestException("Loan topup request with id " + id + " not found.");
        }
        var entity = loanTopupRequestMapper.toEntity(dto);
        entity = loanTopupRequestDao.save(entity);
        log.info("Loan topup request updated with id: {}", entity.getId());
        return loanTopupRequestMapper.toDto(entity);
    }

    public Page<LoanTopupRequestDTO> findByCriteria(LoanTopupRequestCriteria criteria, Pageable pageable) {
        log.debug("Finding loan topup requests by criteria: {}", criteria);
        var spec = LoanTopupRequestSpecification.byCriteria(criteria);
        var page = loanTopupRequestDao.findAll(spec, pageable)
                .map(entity -> loanTopupRequestMapper.toDto(entity));
        log.info("Found {} loan topup requests", page.getTotalElements());
        return page;
    }

    public Optional<LoanTopupRequestDTO> findOne(Long id) {
        log.debug("Finding loan topup request by id: {}", id);
        return loanTopupRequestDao.findById(id).map(entity -> loanTopupRequestMapper.toDto(entity));
    }

    public void delete(Long id) {
        log.debug("Deleting loan topup request id: {}", id);
        loanTopupRequestDao.deleteById(id);
        log.info("Loan topup request deleted with id: {}", id);
    }

    public List<LoanTopupRequestDTO> findByLoanReference(String loanReference) {
        log.info("Finding loan top up requests by loan reference: {}", loanReference);

        var entities = loanTopupRequestDao.findByLoanApplicationReference(loanReference);
        var dtos = entities.stream().map(entity -> loanTopupRequestMapper.toDto(entity)).collect(Collectors.toList());
        log.info("Found {} loan top up requests for loan reference: {}", dtos.size(), loanReference);
        return dtos;
    }
}

