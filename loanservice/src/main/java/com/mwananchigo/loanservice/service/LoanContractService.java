package com.mwananchigo.loanservice.service;

import com.mwananchigo.loanservice.criteria.LoanContractCriteria;
import com.mwananchigo.loanservice.dao.LoanContractDao;
import com.mwananchigo.loanservice.dto.*;
import com.mwananchigo.loanservice.events.CreateLoanRepayment;
import com.mwananchigo.loanservice.mapper.LoanContractMapper;
import com.mwananchigo.loanservice.model.LoanContract;
import com.mwananchigo.loanservice.shared.constants.Constants;
import com.mwananchigo.loanservice.shared.util.DateFormatter;
import com.mwananchigo.loanservice.shared.util.LoanTopUpValidator;
import com.mwananchigo.loanservice.specification.LoanContractSpecification;
import com.mwananchigo.loanservice.shared.exceptions.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Service
public class LoanContractService {

    private static final Logger log = LoggerFactory.getLogger(LoanContractService.class);

    private final Queue customerScoreCardQueue;
    private final Queue externalRepaymenResultQueue;
    private final RabbitTemplate rabbitTemplate;
    private final LoanContractDao loanContractDao;
    private final LoanContractMapper loanContractMapper;
    private final ApplicationEventPublisher eventPublisher;

    public LoanContractService(
            Queue customerScoreCardQueue,
            Queue externalRepaymenResultQueue,
            RabbitTemplate rabbitTemplate,
            LoanContractDao loanContractDao,
            LoanContractMapper loanContractMapper,
            ApplicationEventPublisher eventPublisher) {
        this.rabbitTemplate = rabbitTemplate;
        this.customerScoreCardQueue = customerScoreCardQueue;
        this.externalRepaymenResultQueue = externalRepaymenResultQueue;
        this.loanContractDao = loanContractDao;
        this.loanContractMapper = loanContractMapper;
        this.eventPublisher = eventPublisher;
    }

    public LoanContractDTO save(LoanContractDTO dto) {
        log.debug("Saving new loan contract: {}", dto);

        LoanContract entity = loanContractMapper.toEntity(dto);
        entity = loanContractDao.save(entity);
        log.info("Loan contract saved with id: {}", entity.getId());

        dto = loanContractMapper.toDto(entity);

        retrieveCustomerLimit(dto);

        return dto;
    }

    public void retrieveCustomerLimit(LoanContractDTO loanContractDTO) {
        log.info("Retrieving customer score card for customer ID: {}", loanContractDTO);

        HashMap<String, Long> request = new HashMap<>();
        request.put("customerId", loanContractDTO.getCustomerId());
        request.put("loanContractId", loanContractDTO.getId());

        rabbitTemplate.convertAndSend(customerScoreCardQueue.getName(), request);
    }

    public LoanContractDTO update(Long id, LoanContractDTO dto) {
        if (id == null) {
            log.error("Loan contract ID must not be null for update.");
            throw new BadRequestException("Loan contract ID must not be null for update.");
        }
        if(!loanContractDao.existsById(id)) {
            log.error("Loan contract with id {} not found for update.", id);
            throw new BadRequestException("Loan contract with id " + id + " not found.");
        }

        var entity = loanContractMapper.toEntity(dto);
        entity = loanContractDao.save(entity);
        log.info("Loan contract updated with id: {}", entity.getId());
        return loanContractMapper.toDto(entity);
    }

    public Page<LoanContractDTO> findByCriteria(LoanContractCriteria criteria, Pageable pageable) {
        log.debug("Finding loan contracts by criteria: {}", criteria);
        var spec = LoanContractSpecification.byCriteria(criteria);
        var page = loanContractDao.findAll(spec, pageable)
                .map(loanContractMapper::toDto);
        log.info("Found {} loan contracts", page.getTotalElements());
        return page;
    }

    public Optional<LoanContractDTO> findOne(Long id) {
        log.debug("Finding loan contract by id: {}", id);
        return loanContractDao.findById(id).map(loanContractMapper::toDto);
    }

    public void delete(Long id) {
        log.debug("Deleting loan contract id: {}", id);
        loanContractDao.deleteById(id);
        log.info("Loan contract deleted with id: {}", id);
    }

    public LoanContractDTO postDisbursementSave(LoanApplicationDTO loanApplicationDTO, LoanDetailsDTO loanDetailsDTO)  {
        log.info("Creating loan contract for loan application id: {}", loanApplicationDTO.getId());

        if(loanApplicationDTO == null || loanDetailsDTO == null) {
            log.error("Loan application or disbursement data is null");
            throw new BadRequestException("Loan application or disbursement data is null");
        }

        LoanContractDTO loanContractDTO = new LoanContractDTO();
        loanContractDTO.setLoanApplicationId(loanApplicationDTO.getId());
        loanContractDTO.setCustomerId(loanApplicationDTO.getCustomerId());
        loanContractDTO.setCustomerName(loanApplicationDTO.getCustomerName());
        loanContractDTO.setNationalId(loanApplicationDTO.getNationalId());
        loanContractDTO.setProductCode(loanApplicationDTO.getProductCode());
        loanContractDTO.setProductName(loanApplicationDTO.getProductName());
        loanContractDTO.setProductId(loanApplicationDTO.getProductId());
        loanContractDTO.setPrincipalAmount(loanDetailsDTO.getOutstandingPrincipal());
        loanContractDTO.setDisbursementAmount(loanDetailsDTO.getAmountDisbursed());
        loanContractDTO.setDisbursementDate(DateFormatter.parseDate(loanDetailsDTO.getDisbursementDate()));
        loanContractDTO.setTenure(loanApplicationDTO.getLoanTerm().toString());
        loanContractDTO.setInstallmentFrequency(loanApplicationDTO.getRepaymentFrequency());
        loanContractDTO.setStatus(Constants.ACTIVE);
        loanContractDTO.setCanTopup(false);
        loanContractDTO.setLoanReference(loanApplicationDTO.getLoanApplicationReference());
        loanContractDTO.setOutstandingPrincipal(loanDetailsDTO.getOutstandingPrincipal());
        loanContractDTO.setOutstandingInterest(loanDetailsDTO.getOutstandingInterest());
        loanContractDTO.setTotalOutstandingBalance(loanDetailsDTO.getTotalOutstandingBalance());
        loanContractDTO.setAmountPaid(loanDetailsDTO.getAmountPaid());
        loanContractDTO.setAmountDue(loanDetailsDTO.getAmountDues());
        loanContractDTO.setPhoneNumber(loanApplicationDTO.getPhoneNumber());

        return save(loanContractDTO);
    }

    public void closeExistingLoanContracts(String loanReference) {
        log.info("Closing existing loan contracts for loan reference: {}", loanReference);

        LoanContract loanContract = loanContractDao.findByLoanReference(loanReference)
                .orElseThrow(() -> new BadRequestException("Loan contract not found for reference: " + loanReference));

        //instead, call dynamics for it to update the items
        loanContract.setStatus(Constants.CLOSED);
        loanContract.setTotalOutstandingBalance(BigDecimal.ZERO);
        loanContract.setOutstandingInterest(BigDecimal.ZERO);
        loanContract.setOutstandingPrincipal(BigDecimal.ZERO);

        loanContractDao.save(loanContract);
    }

    public void updateLoanContract(Long loanContractId, LoanDetailsDTO loanDetailsDTO) {
        log.info("Updating loan contract status for id: {}", loanContractId);

        LoanContract loanContract = loanContractDao.findById(loanContractId)
                .orElseThrow(() -> {;
                    log.error("Loan contract not found for id: {}", loanContractId);
                    return new RuntimeException("Loan contract not found for id: " + loanContractId);
                });

        LoanContractDTO loanContractDTO = loanContractMapper.toDto(loanContract);

        loanContractDTO.setOutstandingPrincipal(loanDetailsDTO.getOutstandingPrincipal());
        loanContractDTO.setOutstandingInterest(loanDetailsDTO.getOutstandingInterest());
        loanContractDTO.setTotalOutstandingBalance(loanDetailsDTO.getTotalOutstandingBalance());
        loanContractDTO.setAmountPaid(loanDetailsDTO.getAmountPaid());
        loanContractDTO.setAmountDue(loanDetailsDTO.getAmountDues());

        if (loanDetailsDTO.getTotalOutstandingBalance().compareTo(BigDecimal.ZERO) <= 0) {
            log.info("Closing loan contract id: {}", loanContractId);
            loanContractDTO.setStatus(Constants.CLOSED);
        }

        log.info("Updating top-up eligibility for loan contract id: {}", loanContractId);

        if(LoanTopUpValidator.isTopUpEligible(loanDetailsDTO.getOutstandingInterest(),
                loanDetailsDTO.getOutstandingPrincipal(),
                loanContractDTO.getPrincipalAmount()))  {
            log.info("Enabling top-up for loan contract id: {}", loanContractId);

            BigDecimal eligibleTopupAmount = calculateEligibleTopUpAmount(
                    loanDetailsDTO.getTotalOutstandingBalance(),
                    loanContractDTO.getMaxLoanLimit()
            );

            loanContractDTO.setCanTopup(true);
            loanContractDTO.setEligibleTopupAmount(eligibleTopupAmount);
        }

        update(loanContractDTO.getId(), loanContractDTO);
    }

    public BigDecimal calculateEligibleTopUpAmount(BigDecimal totalOutstandingBalance, BigDecimal maxLoanLimit) {
        log.info("Calculating eligible top-up amount.");

        if(totalOutstandingBalance != null && maxLoanLimit != null) {
            return maxLoanLimit.subtract(totalOutstandingBalance);
        }
        return BigDecimal.ZERO;
    }

    public LoanContractDTO findByLoanReference(String loanReference) {
        log.debug("Finding loan contract by loan reference: {}", loanReference);

        if(loanReference == null || loanReference.isEmpty()) {
            log.error("Loan reference must not be null or empty.");
            throw new BadRequestException("Loan reference must not be null or empty.");
        }

        return loanContractDao.findByLoanReference(loanReference)
                .map(loanContractMapper::toDto)
                .orElseThrow(() -> {
                    log.error("Loan contract not found for reference: {}", loanReference);
                    return new RuntimeException("Loan contract not found for reference: " + loanReference);
                });
    }

    public void validateNewLoan(Long customerId)  {
        log.info("Validating new loan contract creation - placeholder for future rules");

        List<String> statuses = Arrays.asList(Constants.ACTIVE, Constants.OVERDUE);
        if(loanContractDao.existsByCustomerIdAndStatusIn(customerId, statuses)) {
            log.error("Customer with id {} already has ongoing loans that have not been closed.", customerId);
            throw new BadRequestException("Customer already has ongoing loans that have not been closed.");
        }
    }

    public void validateLoanTopup(Long customerId, String previousLoanReference, BigDecimal loanAmount)  {
        log.info("Validating loan top-up for customer id: {} and previous loan reference: {}", customerId, previousLoanReference);

        LoanContract loanContract = loanContractDao.findByLoanReference(previousLoanReference)
                .orElseThrow(() -> {
                    log.error("Previous loan contract not found for reference: {}", previousLoanReference);
                    return new BadRequestException("Loan contract not found.");
                });

        if(!loanContract.getStatus().equals(Constants.ACTIVE)) {
            log.error("Previous loan contract with reference {} is not active. Current status: {}", previousLoanReference, loanContract.getStatus());
            throw new BadRequestException("Only active loans can be topped up.");
        }

        if(!loanContract.getCanTopup()) {
            log.error("Previous loan contract with reference {} is not eligible for top-up.", previousLoanReference);
            throw new BadRequestException("This loan is not eligible for top-up.");
        }

        if(loanContract.getEligibleTopupAmount() == null || loanAmount == null ||
                loanAmount.compareTo(loanContract.getEligibleTopupAmount()) > 0) {
            log.error("Unable to process top-up for loan contract with reference {} due to insufficient eligible top-up amount.", previousLoanReference);
            throw new BadRequestException("Unable to process top-up due to insufficient eligible top-up amount.");
        }

        BigDecimal outstandingPrincipal = loanContract.getOutstandingPrincipal();
        BigDecimal principalAmount = loanContract.getPrincipalAmount();
        BigDecimal outStandingInterest = loanContract.getOutstandingInterest();

        if(!LoanTopUpValidator.isTopUpEligible(outStandingInterest, outstandingPrincipal, principalAmount)) {
            log.error("Previous loan contract with reference {} is not eligible for top-up due to the balance paid.", previousLoanReference);
            throw new BadRequestException("This loan is not eligible for top-up.");
        }
    }

    public void updateScore(ScoreCardDTO scoreCardDTO) {
        log.info("Updating score of loan contract with id: {}", scoreCardDTO.getScoringId());

        //saved loan contract id in scoringId field to avoid creating a new dto to handle it :)
        LoanContract loanContract = loanContractDao.findById(scoreCardDTO.getScoringId())
                .orElseThrow(() -> {
                    log.error("Loan contract not found for id: {}", scoreCardDTO.getScoringId());
                    return new BadRequestException("Loan contract not found for id: " + scoreCardDTO.getScoringId());
                });

        log.info("Retrieved loan contract for score update: {}", loanContract.getLoanReference());

        loanContract.setMaxLoanLimit(scoreCardDTO.getLimitAmount());
        loanContractDao.save(loanContract);
    }

    public void updateContractRepayment(Long contractId, RepaymentScheduleDTO repaymentScheduleDTO) {
        log.info("Updating due date of loan contract with id: {}", contractId);

        Optional<LoanContract> loanContract = loanContractDao.findById(contractId);

        if(loanContract.isPresent()) {
            LoanContract contract = loanContract.get();

            LocalDate localDate = repaymentScheduleDTO.getDueDate().toInstant()
                    .atZone(ZoneId.of("Africa/Nairobi"))
                    .toLocalDate();

            contract.setDueDate(localDate);
            contract.setAmountDue(repaymentScheduleDTO.getTotalAmount());

            loanContractDao.save(contract);
            log.info("Due date updated for loan contract with id: {}", contractId);
        }
    }

    public void handleExternalLoanRepayment(HashMap<String, String> externalRepaymentRequest) {
        log.info("Handling external repayment request for national id: {}", externalRepaymentRequest.get("nationalId"));

        HashMap<String, String> loanContract = findByNationalId(externalRepaymentRequest);
        rabbitTemplate.convertAndSend(externalRepaymenResultQueue.getName(), loanContract);
    }

    public HashMap<String, String> findByNationalId(HashMap<String, String> externalRepaymentRequest) {
        log.info("Finding loan contract by  national id: {}", externalRepaymentRequest.get("nationalId"));

        String nationalId = externalRepaymentRequest.get("nationalId");
        String amountPaid = externalRepaymentRequest.get("amountPaid");

        List<String> statuses = Arrays.asList(Constants.CLOSED);
        Optional<LoanContract> optionalLoanContract = loanContractDao.findFirstByNationalIdAndStatusNotInOrderByIdDesc(nationalId, statuses);

        HashMap<String, String> externalRepaymentResult = new HashMap<>();

        externalRepaymentResult.put("nationalId", nationalId);
        externalRepaymentResult.put("amountPaid", amountPaid);

        if(optionalLoanContract.isPresent()) {
            LoanContract loanContract = optionalLoanContract.get();

            externalRepaymentResult.put("status", Constants.SUCCESS);
            externalRepaymentResult.put("loanReference", loanContract.getLoanReference());
            externalRepaymentResult.put("totalOutstandingBalance", loanContract.getTotalOutstandingBalance().toString());
            externalRepaymentResult.put("phoneNumber", loanContract.getPhoneNumber());

            CreateLoanRepayment event = new CreateLoanRepayment(loanContract, amountPaid);
            eventPublisher.publishEvent(event);
        }
        else {
            externalRepaymentResult.put("status", Constants.NOT_FOUND);
        }

        return externalRepaymentResult;
    }

    @Transactional
    public void updateActiveAndOverdueLoanStatuses() {
        List<String> statuses = Arrays.asList(Constants.ACTIVE, Constants.OVERDUE);
        log.info("Starting loan status refresh for statuses: {}", statuses);
        List<LoanContract> contracts = loanContractDao.findByStatusIn(statuses);

        if (contracts.isEmpty()) {
            log.info("No ACTIVE or OVERDUE loans found for status update.");
            return;
        }

        log.info("Found {} loan contracts with ACTIVE or OVERDUE status for status update check.", contracts.size());

        LocalDate today = LocalDate.now(ZoneId.of("Africa/Nairobi"));
        log.info("Using business date {} (Africa/Nairobi) for overdue and arrears calculations.", today);
        int updatedCount = 0;
        int unchangedCount = 0;
        int skippedNoDueDateCount = 0;
        List<LoanContract> updatedContracts = new ArrayList<>();

        for (LoanContract contract : contracts) {
            log.info("Checking loan contract id: {} with due date: {} and current status: {}",
                    contract.getId(), contract.getDueDate(), contract.getStatus());

            LocalDate dueDate = contract.getDueDate();
            if (dueDate == null) {
                skippedNoDueDateCount++;
                log.info("Skipping loan contract id: {} because due date is null.", contract.getId());
                continue;
            }

            String currentStatus = contract.getStatus();
            Integer currentDaysInArrears = contract.getDaysInArrears();
            String expectedStatus = dueDate.isBefore(today) ? Constants.OVERDUE : Constants.ACTIVE;
            int expectedDaysInArrears = dueDate.isBefore(today)
                    ? (int) ChronoUnit.DAYS.between(dueDate, today)
                    : 0;

            boolean hasChanged = !expectedStatus.equals(currentStatus)
                    || !Integer.valueOf(expectedDaysInArrears).equals(currentDaysInArrears);

            if (hasChanged) {
                contract.setStatus(expectedStatus);
                contract.setDaysInArrears(expectedDaysInArrears);
                updatedContracts.add(contract);
                updatedCount++;

                log.info("Updated loan contract id: {} status: {} -> {}, daysInArrears: {} -> {}",
                        contract.getId(), currentStatus, expectedStatus, currentDaysInArrears, expectedDaysInArrears);
            } else {
                unchangedCount++;

                log.info("No status change for loan contract id: {}. status={}, daysInArrears={}",
                        contract.getId(), currentStatus, currentDaysInArrears);
            }
        }

        if (updatedCount > 0) {
            log.info("Persisting {} updated loan contract(s).", updatedCount);
            loanContractDao.saveAll(updatedContracts);
        } else {
            log.info("No loan contracts required persistence update.");
        }

        log.info("Loan status update completed. Checked: {}, Updated: {}, Unchanged: {}, Skipped (no due date): {}",
                contracts.size(), updatedCount, unchangedCount, skippedNoDueDateCount);
    }
}
