package com.mwananchigo.loanservice.service;

import com.mwananchigo.loanservice.criteria.LoanDetailsRequestCriteria;
import com.mwananchigo.loanservice.dao.LoanDetailsRequestDao;
import com.mwananchigo.loanservice.dto.*;
import com.mwananchigo.loanservice.dynamics.network.DynamicsRestClient;
import com.mwananchigo.loanservice.dynamics.request.LoanDetailsRequestBuilder;
import com.mwananchigo.loanservice.dynamics.response.LoanDetailsResponseBuilder;
import com.mwananchigo.loanservice.mapper.LoanDetailsRequestMapper;
import com.mwananchigo.loanservice.model.LoanApplication;
import com.mwananchigo.loanservice.shared.constants.Constants;
import com.mwananchigo.loanservice.shared.exceptions.BadRequestException;
import com.mwananchigo.loanservice.shared.util.FirstWordExtractor;
import com.mwananchigo.loanservice.specification.LoanDetailsRequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class LoanDetailsRequestService {
    private static final Logger log = LoggerFactory.getLogger(LoanDetailsRequestService.class);

    private final Queue smsQueue;
    private final RabbitTemplate rabbitTemplate;
    private final DynamicsRestClient dynamicsRestClient;
    private final LoanChargesService loanChargesService;
    private final LoanContractService loanContractService;
    private final LoanApplicationService loanApplicationService;
    private final LoanDisbursementService loanDisbursementService;
    private final LoanDetailsRequestBuilder loanDetailsRequestBuilder;
    private final LoanDetailsResponseBuilder loanDetailsResponseBuilder;
    private final RepaymentScheduleRequestService repaymentScheduleRequestService;
    private final LoanDetailsRequestDao loanDetailsRequestDao;
    private final LoanDetailsRequestMapper loanDetailsRequestMapper;

    public LoanDetailsRequestService(
            Queue smsQueue,
            RabbitTemplate rabbitTemplate,
            DynamicsRestClient dynamicsRestClient,
            LoanChargesService loanChargesService,
            LoanContractService loanContractService,
            LoanApplicationService loanApplicationService,
            LoanDisbursementService loanDisbursementService,
            LoanDetailsRequestBuilder loanDetailsRequestBuilder,
            LoanDetailsResponseBuilder loanDetailsResponseBuilder,
            RepaymentScheduleRequestService repaymentScheduleRequestService,
            LoanDetailsRequestDao loanDetailsRequestDao,
            LoanDetailsRequestMapper loanDetailsRequestMapper) {
        this.smsQueue = smsQueue;
        this.rabbitTemplate = rabbitTemplate;
        this.dynamicsRestClient = dynamicsRestClient;
        this.loanChargesService = loanChargesService;
        this.loanContractService = loanContractService;
        this.loanApplicationService = loanApplicationService;
        this.loanDisbursementService = loanDisbursementService;
        this.loanDetailsRequestBuilder = loanDetailsRequestBuilder;
        this.loanDetailsResponseBuilder = loanDetailsResponseBuilder;
        this.repaymentScheduleRequestService = repaymentScheduleRequestService;
        this.loanDetailsRequestDao = loanDetailsRequestDao;
        this.loanDetailsRequestMapper = loanDetailsRequestMapper;
    }

    public void prepareRequestForExistingLoan(LoanContractDTO loanContractDTO) {
        log.info("Preparing LoanDetailsRequest for loan contract: {}", loanContractDTO.getLoanReference());

        LoanDetailsRequestDTO loanDetailsRequestDTO = new LoanDetailsRequestDTO();

        loanDetailsRequestDTO.setLoanApplicationReference(loanContractDTO.getLoanReference());
        loanDetailsRequestDTO.setLoanApplicationId(loanContractDTO.getLoanApplicationId());
        loanDetailsRequestDTO.setLoanContractId(loanContractDTO.getId());
        loanDetailsRequestDTO.setStatus(Constants.PENDING);
        loanDetailsRequestDTO.setRequestPayload(loanDetailsRequestBuilder.build(
                loanContractDTO.getLoanReference()
        ));

        save(loanDetailsRequestDTO);
    }

    public void prepareRequest(LoanApplication loanApplication) {
        log.info("Preparing LoanDisbursementStatusRequest for loan application: {}", loanApplication.getLoanApplicationReference());

        LoanDetailsRequestDTO loanDetailsRequestDTO = new LoanDetailsRequestDTO();
        
        loanDetailsRequestDTO.setLoanApplicationReference(loanApplication.getLoanApplicationReference());
        loanDetailsRequestDTO.setLoanApplicationId(loanApplication.getId());
        loanDetailsRequestDTO.setStatus(Constants.PENDING);
        loanDetailsRequestDTO.setRequestPayload(loanDetailsRequestBuilder.build(
                loanApplication.getLoanApplicationReference()
        ));

        save(loanDetailsRequestDTO);
    }

    public LoanDetailsRequestDTO save(LoanDetailsRequestDTO dto) {
        log.debug("Saving new LoanDisbursementStatusRequest: {}", dto);
        var entity = loanDetailsRequestMapper.toEntity(dto);

        if(dto.getLoanContractId() == null) {
            entity.setLoanContract(null);
        }

        entity = loanDetailsRequestDao.save(entity);
        log.info("Saved with id: {}", entity.getId());
        dto = loanDetailsRequestMapper.toDto(entity);

        sendLoanDetailsRequest(dto);
        return dto;
    }
    
    public void sendLoanDetailsRequest(LoanDetailsRequestDTO loanDetailsRequestDTO) {
        log.debug("Sending LoanDisbursementStatusRequest: {}", loanDetailsRequestDTO.getLoanApplicationReference());

        ResponseEntity<?> response = dynamicsRestClient.sendRequest(loanDetailsRequestDTO.getRequestPayload(), Constants.LOAN_DISBURSEMENT_STATUS);
        log.debug("Received response from Dynamics: {}", response);

        if (response == null || response.getBody() == null || !response.getStatusCode().is2xxSuccessful()) {
            log.error("No response received from Dynamics.");

            loanDetailsRequestDTO.setResponsePayload(response.getBody().toString());
            loanDetailsRequestDTO.setStatus(Constants.FAILED);
            update(loanDetailsRequestDTO.getId(), loanDetailsRequestDTO);

            throw new RuntimeException("No response received from Dynamics.");
        }

        log.info("LoanDisbursementStatusRequest sent successfully for id: {}", loanDetailsRequestDTO.getId());
        processResponse(response.getBody().toString(), loanDetailsRequestDTO);
    }

    public void processResponse(String response, LoanDetailsRequestDTO loanDetailsRequestDTO) {
        log.debug("Processing response for LoanDisbursementStatusRequest id {}: {}", loanDetailsRequestDTO.getId(), response);
        LoanDetailsDTO loanDetailsDTO = loanDetailsResponseBuilder.parse(response, Constants.POST_LOAN_DISBURSEMENT);

        loanDetailsRequestDTO.setResponsePayload(response);
        if(loanDetailsDTO == null) {
            loanDetailsRequestDTO.setStatus(Constants.FAILED);
            update(loanDetailsRequestDTO.getId(), loanDetailsRequestDTO);

            throw new RuntimeException("No response received from Dynamics.");
        }

        loanDetailsRequestDTO.setStatus(Constants.SUCCESS);
        update(loanDetailsRequestDTO.getId(), loanDetailsRequestDTO);

        if(loanDetailsRequestDTO.getLoanContractId() == null && loanDetailsRequestDTO.getLoanApplicationId() != null) {
            log.info("handling new loan application id: {}", loanDetailsRequestDTO.getLoanApplicationId());
            updateDisbursedLoanApplication(loanDetailsDTO, loanDetailsRequestDTO);
        }
        else if(loanDetailsRequestDTO.getLoanContractId() != null) {
            log.info("handling existing loan contract id: {}", loanDetailsRequestDTO.getLoanContractId());
            updateLoanContract(loanDetailsDTO, loanDetailsRequestDTO);
        }
    }

    public void updateLoanContract(LoanDetailsDTO loanDetailsDTO, LoanDetailsRequestDTO loanDetailsRequestDTO) {
        log.info("Updating loan contract:{}", loanDetailsRequestDTO.getLoanContractId());

        loanContractService.updateLoanContract(loanDetailsRequestDTO.getLoanContractId(), loanDetailsDTO);
    }

    public void updateDisbursedLoanApplication(LoanDetailsDTO loanDetailsDTO, LoanDetailsRequestDTO loanDetailsRequestDTO) {
        log.info("Updating disbursed loan applications : {}", loanDetailsRequestDTO.getLoanApplicationReference());

        if(loanDetailsDTO.getDisbursementStatus().equalsIgnoreCase(Constants.DISBURSED)) {
            log.info("Loan disbursement posted for LoanDisbursementStatusRequest id: {}", loanDetailsRequestDTO.getId());

            //update loan application status to DISBURSED
            LoanApplicationDTO loanApplicationDTO = loanApplicationService.postDisbursementUpdate(loanDetailsRequestDTO.getLoanApplicationId());

            //create loan contract record
            LoanContractDTO loanContractDTO = loanContractService.postDisbursementSave(loanApplicationDTO, loanDetailsDTO);

            //if top up, close existing loan contract
            if(loanApplicationDTO.getLoanApplicationType().equals(Constants.TOP_UP)) {
                loanContractService.closeExistingLoanContracts(loanApplicationDTO.getPreviousLoanApplicationReference());
            }

            //create loan disbursement record
            loanDetailsDTO.setLoanApplicationId(loanApplicationDTO.getId());
            loanDetailsDTO.setLoanContractId(loanContractDTO.getId());
            loanDetailsDTO = loanDisbursementService.save(loanDetailsDTO);

            //get repayment schedule
            List<RepaymentScheduleDTO> repaymentScheduleDTOS = repaymentScheduleRequestService.prepareRequest(loanContractDTO);

            //send sms
            if(loanContractDTO != null && loanContractDTO.getStatus().equalsIgnoreCase(Constants.ACTIVE)) {
                sendSms(loanDetailsDTO.getAmountDisbursed(),
                        loanApplicationDTO.getPhoneNumber(),
                        repaymentScheduleDTOS.get(0).getDueDate(),
                        repaymentScheduleDTOS.get(0).getTotalAmount(),
                        FirstWordExtractor.getFirstWord(loanApplicationDTO.getCustomerName()));
            }
        }
    }

    public void sendSms(
            BigDecimal amountDisbursed,
            String phoneNumber,
            Date firstDueDate,
            BigDecimal installmentAmount,
            String firstName) {
        log.info("Sending SMS to phone number: {}", phoneNumber);

        String message = String.format(
                Constants.LOAN_APPROVAL_SMS,
                firstName,
                amountDisbursed,
                installmentAmount,
                firstDueDate
        );

        SmsDTO smsDTO = new SmsDTO();

        smsDTO.setMessage(message);
        smsDTO.setPhoneNumber(phoneNumber);

        rabbitTemplate.convertAndSend(smsQueue.getName(), smsDTO);
        log.info("Sent SMS to phone number: {}", phoneNumber);
    }

    public LoanDetailsRequestDTO update(Long id, LoanDetailsRequestDTO dto) {
        if (id == null) {
            log.error("ID must not be null for update.");
            throw new BadRequestException("ID must not be null for update.");
        }
        if (!loanDetailsRequestDao.existsById(id)) {
            log.error("Not found for update. id={}", id);
            throw new BadRequestException("Not found with id " + id);
        }
        var entity = loanDetailsRequestMapper.toEntity(dto);
        if(dto.getLoanContractId() == null) {
            entity.setLoanContract(null);
        }
        entity = loanDetailsRequestDao.save(entity);
        log.info("Updated with id: {}", entity.getId());
        return loanDetailsRequestMapper.toDto(entity);
    }

    public Page<LoanDetailsRequestDTO> findByCriteria(LoanDetailsRequestCriteria criteria, Pageable pageable) {
        log.debug("Finding by criteria: {}", criteria);
        var spec = LoanDetailsRequestSpecification.byCriteria(criteria);
        var page = loanDetailsRequestDao.findAll(spec, pageable).map(loanDetailsRequestMapper::toDto);
        log.info("Found {} records", page.getTotalElements());
        return page;
    }

    public Optional<LoanDetailsRequestDTO> findOne(Long id) {
        log.debug("Finding by id: {}", id);
        return loanDetailsRequestDao.findById(id).map(loanDetailsRequestMapper::toDto);
    }

    public void delete(Long id) {
        log.debug("Deleting id: {}", id);
        loanDetailsRequestDao.deleteById(id);
        log.info("Deleted with id: {}", id);
    }

    public List<LoanDetailsRequestDTO> findLatestByLoanReference(String loanApplicationReference) {
        log.info("Finding by loan application reference: {}", loanApplicationReference);
        var entities = loanDetailsRequestDao.findTopByLoanApplicationReferenceOrderByIdDesc(loanApplicationReference);
        log.info("Found {} records for loan application reference: {}", entities.size(), loanApplicationReference);
        return loanDetailsRequestMapper.toDto(entities);
    }
}

