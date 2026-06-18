package com.mwananchigo.loanservice.service;

import com.mwananchigo.loanservice.criteria.LoanRepaymentCriteria;
import com.mwananchigo.loanservice.dao.LoanRepaymentDao;
import com.mwananchigo.loanservice.dto.LoanApplicationDTO;
import com.mwananchigo.loanservice.dto.LoanContractDTO;
import com.mwananchigo.loanservice.dto.LoanRepaymentDTO;
import com.mwananchigo.loanservice.events.CreateLoanRepayment;
import com.mwananchigo.loanservice.events.UpdateLoanApplicationStatus;
import com.mwananchigo.loanservice.mapper.LoanRepaymentMapper;
import com.mwananchigo.loanservice.model.LoanContract;
import com.mwananchigo.loanservice.model.LoanRepayment;
import com.mwananchigo.loanservice.shared.constants.Constants;
import com.mwananchigo.loanservice.shared.exceptions.BadRequestException;
import com.mwananchigo.loanservice.specification.LoanRepaymentSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Optional;

@Service
public class LoanRepaymentService {
    private static final Logger log = LoggerFactory.getLogger(LoanRepaymentService.class);

    private final Queue loanRepaymentRequestQueue;
    private final RabbitTemplate rabbitTemplate;
    private final LoanRepaymentDao loanRepaymentDao;
    private final LoanContractService loanContractService;
    private final LoanRepaymentMapper loanRepaymentMapper;

    public LoanRepaymentService(
            Queue loanRepaymentRequestQueue,
            RabbitTemplate rabbitTemplate,
            LoanRepaymentDao loanRepaymentDao,
            LoanContractService loanContractService,
            LoanRepaymentMapper loanRepaymentMapper) {
        this.loanRepaymentRequestQueue = loanRepaymentRequestQueue;
        this.rabbitTemplate = rabbitTemplate;
        this.loanRepaymentDao = loanRepaymentDao;
        this.loanContractService = loanContractService;
        this.loanRepaymentMapper = loanRepaymentMapper;
    }

    public LoanRepaymentDTO save(LoanRepaymentDTO dto) {
        log.debug("Saving new loan repayment: {}", dto);

        if(dto == null || dto.getLoanReference() == null) {
            log.error("Invalid loan repayment data: {}", dto);
            throw new BadRequestException("Loan reference, amount, and phone number must be provided.");
        }

        String loanReference = dto.getLoanReference();
        BigDecimal repaymentAmount = dto.getAmount();

        LoanContractDTO loanContractDTO = loanContractService.findByLoanReference(loanReference);

        BigDecimal totalOutstandingBalance = loanContractDTO.getTotalOutstandingBalance();

        validateRepaymentAmount(repaymentAmount, totalOutstandingBalance, dto.getLoanReference());

        String repaymentReference = generateRepaymentReference(loanReference);

        dto.setLoanContractId(loanContractDTO.getId());
        dto.setRepaymentReference(repaymentReference);
        dto.setStatus(Constants.PENDING);

        return store(dto);
    }

    public LoanRepaymentDTO store(LoanRepaymentDTO dto) {
        log.info("Saving new loan repayment: {}", dto);

        var entity = loanRepaymentMapper.toEntity(dto);

        entity = loanRepaymentDao.save(entity);
        log.info("Loan repayment saved with id: {}", entity.getId());

        rabbitTemplate.convertAndSend(loanRepaymentRequestQueue.getName(), dto);
        return loanRepaymentMapper.toDto(entity);
    }

    public void validateRepaymentAmount(BigDecimal repaymentAmount, BigDecimal totalOutstandingBalance, String loanReference) {
        if(repaymentAmount.compareTo(totalOutstandingBalance) > 0) {
            log.error("Repayment amount {} exceeds total outstanding balance {} for loan reference {}",
                    repaymentAmount, totalOutstandingBalance, loanReference);
            throw new BadRequestException("Repayment amount exceeds total outstanding balance.");
        }
    }

    private String generateRepaymentReference(String loanReference) {
        long repaymentCount = loanRepaymentDao.countByLoanReference(loanReference) + 1;
        return String.format("%s_%03d", loanReference, repaymentCount);
    }

    public LoanRepaymentDTO update(Long id, LoanRepaymentDTO dto) {
        if (id == null) {
            log.error("Loan repayment ID must not be null for update.");
            throw new BadRequestException("Loan repayment ID must not be null for update.");
        }
        if(!loanRepaymentDao.existsById(id)) {
            log.error("Loan repayment with id {} not found for update.", id);
            throw new BadRequestException("Loan repayment with id " + id + " not found.");
        }
        var entity = loanRepaymentMapper.toEntity(dto);
        entity = loanRepaymentDao.save(entity);
        log.info("Loan repayment updated with id: {}", entity.getId());
        return loanRepaymentMapper.toDto(entity);
    }

    public Page<LoanRepaymentDTO> findByCriteria(LoanRepaymentCriteria criteria, Pageable pageable) {
        log.debug("Finding loan repayments by criteria: {}", criteria);
        var spec = LoanRepaymentSpecification.byCriteria(criteria);
        var page = loanRepaymentDao.findAll(spec, pageable)
                .map(entity -> loanRepaymentMapper.toDto(entity));
        log.info("Found {} loan repayments", page.getTotalElements());
        return page;
    }

    public Optional<LoanRepaymentDTO> findOne(Long id) {
        log.debug("Finding loan repayment by id: {}", id);
        return loanRepaymentDao.findById(id).map(entity -> loanRepaymentMapper.toDto(entity));
    }

    public void delete(Long id) {
        log.debug("Deleting loan repayment id: {}", id);
        loanRepaymentDao.deleteById(id);
        log.info("Loan repayment deleted with id: {}", id);
    }

    public void updateRepaymentStatus(HashMap<String, String> loanRepaymentResult) {
        log.info("Updating loan repayment status for repaymentReference: {}", loanRepaymentResult.get("repaymentReference"));

        String repaymentReference = loanRepaymentResult.get("repaymentReference");
        String transactionReference = loanRepaymentResult.get("transactionReference");

        LoanRepaymentDTO loanRepaymentDTO = loanRepaymentDao.findByRepaymentReference(repaymentReference)
                .map(loanRepaymentMapper::toDto)
                .orElseThrow(() -> {
                    log.error("Loan repayment not found for reference: {}", repaymentReference);
                    return new RuntimeException("Loan repayment not found for reference: " + repaymentReference);
                });

        loanRepaymentDTO.setStatus(Constants.SUCCESS);
        loanRepaymentDTO.setTransactionId(transactionReference);

        try {
            update(loanRepaymentDTO.getId(), loanRepaymentDTO);
        } catch (BadRequestException e) {
            throw new RuntimeException(e);
        }
    }

    @EventListener
    public void createExternalRepayment(CreateLoanRepayment event) {
        log.info("Received event for loan repayment: {}", event);

        LoanContract loanContract = event.getLoanContract();
        BigDecimal amountPaid = new BigDecimal(event.getAmountPaid());
        String loanReference = loanContract.getLoanReference();

        if(loanContract == null) {
            log.error("Loan contract not found for loan repayment: {}", event.getLoanContract());
            throw new BadRequestException("Loan contract not found for loan repayment.");
        }

        LoanRepayment loanRepayment = new LoanRepayment();

        loanRepayment.setLoanContract(loanContract);
        loanRepayment.setAmount(amountPaid);
        loanRepayment.setPhoneNumber(loanContract.getPhoneNumber());
        loanRepayment.setLoanReference(loanReference);
        loanRepayment.setRepaymentReference(generateRepaymentReference(loanReference));
        loanRepayment.setStatus(Constants.PENDING);

        loanRepaymentDao.save(loanRepayment);
    }
}

