package com.mwananchigo.loanservice.service;

import com.mwananchigo.loanservice.criteria.RepaymentScheduleRequestCriteria;
import com.mwananchigo.loanservice.dao.RepaymentScheduleRequestDao;
import com.mwananchigo.loanservice.dto.LoanContractDTO;
import com.mwananchigo.loanservice.dto.RepaymentScheduleDTO;
import com.mwananchigo.loanservice.dto.RepaymentScheduleRequestDTO;
import com.mwananchigo.loanservice.dynamics.network.DynamicsRestClient;
import com.mwananchigo.loanservice.dynamics.request.RepaymentScheduleRequestBuilder;
import com.mwananchigo.loanservice.dynamics.response.RepaymentScheduleResponseBuilder;
import com.mwananchigo.loanservice.mapper.RepaymentScheduleRequestMapper;
import com.mwananchigo.loanservice.shared.constants.Constants;
import com.mwananchigo.loanservice.shared.exceptions.BadRequestException;
import com.mwananchigo.loanservice.specification.RepaymentScheduleRequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@Service
public class RepaymentScheduleRequestService {
    private static final Logger log = LoggerFactory.getLogger(RepaymentScheduleRequestService.class);

    private final DynamicsRestClient dynamicsRestClient;
    private final LoanContractService loanContractService;
    private final RepaymentScheduleService repaymentScheduleService;
    private final RepaymentScheduleRequestDao repaymentScheduleRequestDao;
    private final RepaymentScheduleRequestMapper repaymentScheduleRequestMapper;
    private final RepaymentScheduleRequestBuilder repaymentScheduleRequestBuilder;
    private final RepaymentScheduleResponseBuilder repaymentScheduleResponseBuilder;

    public RepaymentScheduleRequestService(
            DynamicsRestClient dynamicsRestClient,
            LoanContractService loanContractService,
            RepaymentScheduleService repaymentScheduleService,
            RepaymentScheduleRequestDao repaymentScheduleRequestDao,
            RepaymentScheduleRequestMapper repaymentScheduleRequestMapper,
            RepaymentScheduleRequestBuilder repaymentScheduleRequestBuilder, RepaymentScheduleResponseBuilder repaymentScheduleResponseBuilder) {
        this.dynamicsRestClient = dynamicsRestClient;
        this.loanContractService = loanContractService;
        this.repaymentScheduleService = repaymentScheduleService;
        this.repaymentScheduleRequestDao = repaymentScheduleRequestDao;
        this.repaymentScheduleRequestMapper = repaymentScheduleRequestMapper;
        this.repaymentScheduleRequestBuilder = repaymentScheduleRequestBuilder;
        this.repaymentScheduleResponseBuilder = repaymentScheduleResponseBuilder;
    }
    
    public List<RepaymentScheduleDTO> prepareRequest(LoanContractDTO loanContractDTO) {
        log.info("Preparing repayment schedule request for loan contract id: {}", loanContractDTO.getId());

        String requestPayload = repaymentScheduleRequestBuilder.build(loanContractDTO.getLoanReference());

        RepaymentScheduleRequestDTO repaymentScheduleRequestDTO = new RepaymentScheduleRequestDTO();
        repaymentScheduleRequestDTO.setLoanContractId(loanContractDTO.getId());
        repaymentScheduleRequestDTO.setLoanApplicationReference(loanContractDTO.getLoanReference());
        repaymentScheduleRequestDTO.setRequestPayload(requestPayload);
        repaymentScheduleRequestDTO.setStatus(Constants.PENDING);

        return save(repaymentScheduleRequestDTO);
    }

    public List<RepaymentScheduleDTO> save(RepaymentScheduleRequestDTO dto) {
        log.debug("Saving new RepaymentScheduleRequest: {}", dto);
        var entity = repaymentScheduleRequestMapper.toEntity(dto);
        entity = repaymentScheduleRequestDao.save(entity);
        log.info("Saved with id: {}", entity.getId());

        return sendRepaymentScheduleRequest(repaymentScheduleRequestMapper.toDto(entity));
    }

    public List<RepaymentScheduleDTO> sendRepaymentScheduleRequest(RepaymentScheduleRequestDTO repaymentScheduleRequestDTO) {
        log.info("Sending repayment schedule request for id: {}", repaymentScheduleRequestDTO.getId());

        ResponseEntity<?> response = dynamicsRestClient.sendRequest(repaymentScheduleRequestDTO.getRequestPayload(), Constants.LOAN_SCHEDULE);
        log.info("Received response from Dynamics: {}", response);

        if (response == null || response.getBody() == null || !response.getStatusCode().is2xxSuccessful()) {
            log.error("Received error response from dynamics.");

            repaymentScheduleRequestDTO.setResponsePayload(response.getBody().toString());
            repaymentScheduleRequestDTO.setStatus(Constants.FAILED);
            update(repaymentScheduleRequestDTO.getId(), repaymentScheduleRequestDTO);

            throw new RuntimeException("An error occurred when processing the request.");
        }

        return processResponse(response.getBody().toString(), repaymentScheduleRequestDTO);
    }

    public List<RepaymentScheduleDTO> processResponse(String response, RepaymentScheduleRequestDTO repaymentScheduleRequestDTO) {
        log.info("Processing response for RepaymentScheduleRequest id {}: {}", repaymentScheduleRequestDTO.getId(), response);
        List<RepaymentScheduleDTO> repaymentScheduleDTOS = repaymentScheduleResponseBuilder.parse(response, Constants.LOAN_SCHEDULE_RESULT);

        if(repaymentScheduleDTOS == null || repaymentScheduleDTOS.isEmpty()) {
            CompletableFuture.runAsync(() -> {
                repaymentScheduleRequestDTO.setStatus(Constants.FAILED);
                update(repaymentScheduleRequestDTO.getId(),repaymentScheduleRequestDTO);
            });

            log.info("No repayment schedules found in response for RepaymentScheduleRequest id: {}", repaymentScheduleRequestDTO.getId());
            return null;
        }

        log.info("Setting loan contract id for repayment schedule: {}", repaymentScheduleRequestDTO.getLoanContractId());
        repaymentScheduleDTOS.forEach(dto -> {
            dto.setLoanContractId(repaymentScheduleRequestDTO.getLoanContractId());
            dto.setAmountPaid(BigDecimal.ZERO);
        });

        repaymentScheduleDTOS.sort(
                Comparator.comparing(
                        RepaymentScheduleDTO::getInstallmentNumber,
                        Comparator.nullsLast(Integer::compareTo)
                )
        );

        CompletableFuture.runAsync(() -> {
            repaymentScheduleRequestDTO.setResponsePayload(response);
            repaymentScheduleRequestDTO.setStatus(Constants.SUCCESS);

            update(repaymentScheduleRequestDTO.getId(),repaymentScheduleRequestDTO);
        });

        if(repaymentScheduleDTOS.getFirst().getDueDate() != null &&
                repaymentScheduleDTOS.getFirst().getTotalAmount() != null &&
                repaymentScheduleDTOS.getFirst().getTotalAmount().compareTo(BigDecimal.ZERO) > 0) {
            log.info("Updating loan contract due date to {} for loan contract id: {}", repaymentScheduleDTOS.getFirst().getDueDate(), repaymentScheduleRequestDTO.getLoanContractId());
            loanContractService.updateContractRepayment(repaymentScheduleRequestDTO.getLoanContractId(),
                    repaymentScheduleDTOS.getFirst());
        }

        return repaymentScheduleService.bulkSave(repaymentScheduleDTOS);
    }

    public RepaymentScheduleRequestDTO update(Long id, RepaymentScheduleRequestDTO dto) {
        if (id == null) {
            log.error("ID must not be null for update.");
            throw new BadRequestException("ID must not be null for update.");
        }
        if (!repaymentScheduleRequestDao.existsById(id)) {
            log.error("Not found for update. id={}", id);
            throw new BadRequestException("Not found with id " + id);
        }
        var entity = repaymentScheduleRequestMapper.toEntity(dto);
        entity = repaymentScheduleRequestDao.save(entity);
        log.info("Updated with id: {}", entity.getId());
        return repaymentScheduleRequestMapper.toDto(entity);
    }

    public Page<RepaymentScheduleRequestDTO> findByCriteria(RepaymentScheduleRequestCriteria criteria, Pageable pageable) {
        log.debug("Finding by criteria: {}", criteria);
        var spec = RepaymentScheduleRequestSpecification.byCriteria(criteria);
        var page = repaymentScheduleRequestDao.findAll(spec, pageable).map(repaymentScheduleRequestMapper::toDto);
        log.info("Found {} records", page.getTotalElements());
        return page;
    }

    public Optional<RepaymentScheduleRequestDTO> findOne(Long id) {
        log.debug("Finding by id: {}", id);
        return repaymentScheduleRequestDao.findById(id).map(repaymentScheduleRequestMapper::toDto);
    }

    public void delete(Long id) {
        log.debug("Deleting id: {}", id);
        repaymentScheduleRequestDao.deleteById(id);
        log.info("Deleted with id: {}", id);
    }

    public List<RepaymentScheduleRequestDTO> findByLoanReference(String loanReference) {
        log.info("Finding by loan reference: {}", loanReference);
        var entities = repaymentScheduleRequestDao.findByLoanApplicationReference(loanReference);
        return repaymentScheduleRequestMapper.toDto(entities);
    }
}

