package com.mwananchigo.loanservice.service;

import com.mwananchigo.loanservice.criteria.LoanBookingRequestCriteria;
import com.mwananchigo.loanservice.dao.LoanBookingRequestDao;
import com.mwananchigo.loanservice.dto.LoanApplicationDTO;
import com.mwananchigo.loanservice.dto.LoanBookingRequestDTO;
import com.mwananchigo.loanservice.dynamics.network.DynamicsRestClient;
import com.mwananchigo.loanservice.dynamics.request.LoanBookingRequestBuilder;
import com.mwananchigo.loanservice.events.UpdateLoanApplicationStatus;
import com.mwananchigo.loanservice.mapper.LoanBookingRequestMapper;
import com.mwananchigo.loanservice.shared.constants.Constants;
import com.mwananchigo.loanservice.shared.exceptions.BadRequestException;
import com.mwananchigo.loanservice.specification.LoanBookingRequestSpecification;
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
public class LoanBookingRequestService {

    private static final Logger log = LoggerFactory.getLogger(LoanBookingRequestService.class);

    private final DynamicsRestClient dynamicsRestClient;
    private final ApplicationEventPublisher eventPublisher;
    private final LoanBookingRequestDao loanBookingRequestDao;
    private final LoanBookingRequestMapper loanBookingRequestMapper;
    private final LoanBookingRequestBuilder loanBookingRequestBuilder;

    public LoanBookingRequestService(
            DynamicsRestClient dynamicsRestClient,
            ApplicationEventPublisher eventPublisher,
            LoanBookingRequestDao loanBookingRequestDao,
            LoanBookingRequestMapper loanBookingRequestMapper,
            LoanBookingRequestBuilder loanBookingRequestBuilder) {
        this.eventPublisher = eventPublisher;
        this.dynamicsRestClient = dynamicsRestClient;
        this.loanBookingRequestDao = loanBookingRequestDao;
        this.loanBookingRequestMapper = loanBookingRequestMapper;
        this.loanBookingRequestBuilder = loanBookingRequestBuilder;
    }

    public void prepareLoanBookingRequest(LoanApplicationDTO loanApplicationDTO) {
        log.debug("Preparing loan booking request for loan application id: {}", loanApplicationDTO.getId());

        String requestPayload = loanBookingRequestBuilder.build(
                loanApplicationDTO.getNationalId(),
                loanApplicationDTO.getLoanApplicationType().equals(Constants.NEW_LOAN) ? loanApplicationDTO.getAmount() : loanApplicationDTO.getDisbursementAmount(),
                loanApplicationDTO.getProductCode(),
                loanApplicationDTO.getLoanTerm(),
                loanApplicationDTO.getLoanApplicationReference()
        );

        LoanBookingRequestDTO loanBookingRequestDTO = new LoanBookingRequestDTO();

        loanBookingRequestDTO.setMemberNumber(loanApplicationDTO.getNationalId());
        loanBookingRequestDTO.setAmount(loanApplicationDTO.getAmount());
        loanBookingRequestDTO.setProductType(loanApplicationDTO.getProductCode());
        loanBookingRequestDTO.setLoanApplicationId(loanApplicationDTO.getId());
        loanBookingRequestDTO.setLoanApplicationReference(loanApplicationDTO.getLoanApplicationReference());
        loanBookingRequestDTO.setRequestPayload(requestPayload);
        loanBookingRequestDTO.setStatus(Constants.PENDING);
        save(loanBookingRequestDTO);
    }

    public LoanBookingRequestDTO save(LoanBookingRequestDTO dto) {
        log.debug("Saving new loan booking request: {}", dto);
        var entity = loanBookingRequestMapper.toEntity(dto);
        entity = loanBookingRequestDao.save(entity);
        log.info("Loan booking request saved with id: {}", entity.getId());

        dto = loanBookingRequestMapper.toDto(entity);

        sendLoanBookingRequest(dto);
        return dto;
    }

    public void sendLoanBookingRequest(LoanBookingRequestDTO loanBookingRequestDTO) {
        log.info("Sending loan booking request: {}", loanBookingRequestDTO);

        ResponseEntity<?> response = dynamicsRestClient.sendRequest(loanBookingRequestDTO.getRequestPayload(), Constants.LOAN_APPLICATION);
        log.debug("Received response from Dynamics: {}", response);

        if (response == null || response.getBody() == null || !response.getStatusCode().is2xxSuccessful()) {
            log.error("Received error response from dynamics.");

            loanBookingRequestDTO.setResponsePayload(response.getBody().toString());
            loanBookingRequestDTO.setStatus(Constants.FAILED);

            update(loanBookingRequestDTO.getId(), loanBookingRequestDTO);
            updateLoanApplication(loanBookingRequestDTO.getLoanApplicationId(), Constants.FAILED);

            throw new RuntimeException("An error occurred when processing the request.");
        }

        log.info("Response received successfully for LoanBookingRequest id: {}", loanBookingRequestDTO.getId());
        processResponse(response.getBody().toString(), loanBookingRequestDTO);
    }

    public void processResponse(String response, LoanBookingRequestDTO loanBookingRequestDTO) {
        log.debug("Processing response for LoanBookingRequest id {}: {}", loanBookingRequestDTO.getId(), response);

        loanBookingRequestDTO.setResponsePayload(response);
        loanBookingRequestDTO.setStatus(Constants.SUCCESS);

        if(loanBookingRequestDTO != null
                && loanBookingRequestDTO.getLoanApplicationId() != null) {
            log.info("Updating loan application status for loan application id: {}", loanBookingRequestDTO.getLoanApplicationId());
            updateLoanApplication(loanBookingRequestDTO.getLoanApplicationId(), Constants.PENDING_DISBURSEMENT);
        }

        update(loanBookingRequestDTO.getId(), loanBookingRequestDTO);
    }

    public void updateLoanApplication(Long loanApplicationId, String status) {
        UpdateLoanApplicationStatus event = new UpdateLoanApplicationStatus(loanApplicationId, status);
        eventPublisher.publishEvent(event);
    }

    public LoanBookingRequestDTO update(Long id, LoanBookingRequestDTO dto) {
        if (id == null) {
            log.error("Loan booking request ID must not be null for update.");
            throw new BadRequestException("Loan booking request ID must not be null for update.");
        }
        if(!loanBookingRequestDao.existsById(id)) {
            log.error("Loan booking request with id {} not found for update.", id);
            throw new BadRequestException("Loan booking request with id " + id + " not found.");
        }
        var entity = loanBookingRequestMapper.toEntity(dto);
        entity = loanBookingRequestDao.save(entity);
        log.info("Loan booking request updated with id: {}", entity.getId());
        return loanBookingRequestMapper.toDto(entity);
    }

    public Page<LoanBookingRequestDTO> findByCriteria(LoanBookingRequestCriteria criteria, Pageable pageable) {
        log.debug("Finding loan booking requests by criteria: {}", criteria);
        var spec = LoanBookingRequestSpecification.byCriteria(criteria);
        var page = loanBookingRequestDao.findAll(spec, pageable)
                .map(entity -> loanBookingRequestMapper.toDto(entity));
        log.info("Found {} loan booking requests", page.getTotalElements());
        return page;
    }

    public Optional<LoanBookingRequestDTO> findOne(Long id) {
        log.debug("Finding loan booking request by id: {}", id);
        return loanBookingRequestDao.findById(id).map(entity -> loanBookingRequestMapper.toDto(entity));
    }

    public void delete(Long id) {
        log.debug("Deleting loan booking request id: {}", id);
        loanBookingRequestDao.deleteById(id);
        log.info("Loan booking request deleted with id: {}", id);
    }

    public List<LoanBookingRequestDTO> findByLoanReference(String loanReference) {
        log.info("Finding loan booking requests by loan reference: {}", loanReference);

        var entities = loanBookingRequestDao.findByLoanApplicationReference(loanReference);
        var dtos = entities.stream().map(entity -> loanBookingRequestMapper.toDto(entity)).collect(Collectors.toList());
        log.info("Found {} loan booking requests for loan reference: {}", dtos.size(), loanReference);
        return dtos;
    }
}

