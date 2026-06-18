package com.mwananchigo.loanservice.service;

import com.mwananchigo.loanservice.criteria.LoanApplicationCriteria;
import com.mwananchigo.loanservice.dao.LoanApplicationDao;
import com.mwananchigo.loanservice.dto.LoanApplicationDTO;
import com.mwananchigo.loanservice.dto.LoanDisbursementClaimRequestDTO;
import com.mwananchigo.loanservice.dto.LoanContractDTO;
import com.mwananchigo.loanservice.events.UpdateLoanApplicationStatus;
import com.mwananchigo.loanservice.mapper.LoanApplicationMapper;
import com.mwananchigo.loanservice.model.LoanApplication;
import com.mwananchigo.loanservice.shared.constants.Constants;
import com.mwananchigo.loanservice.shared.exceptions.BadRequestException;
import com.mwananchigo.loanservice.specification.LoanApplicationSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Service
public class LoanApplicationService {
    private static final Logger log = LoggerFactory.getLogger(LoanApplicationService.class);

    @Value("${loan.application.prefix}")
    private String prefix;

    private final LoanApplicationDao loanApplicationDao;
    private final LoanContractService loanContractService;
    private final LoanApplicationMapper loanApplicationMapper;
    private final LoanBookingRequestService loanBookingRequestService;
    private final LoanTopupRequestService loanTopupRequestService;
    private final CustomerNotificationPublisher customerNotificationPublisher;

    public LoanApplicationService(
            LoanApplicationDao loanApplicationDao,
            LoanContractService loanContractService,
            LoanApplicationMapper loanApplicationMapper,
            LoanBookingRequestService loanBookingRequestService,
            LoanTopupRequestService loanTopupRequestService,
            CustomerNotificationPublisher customerNotificationPublisher) {
        this.loanApplicationDao = loanApplicationDao;
        this.loanContractService = loanContractService;
        this.loanApplicationMapper = loanApplicationMapper;
        this.loanBookingRequestService = loanBookingRequestService;
        this.loanTopupRequestService = loanTopupRequestService;
        this.customerNotificationPublisher = customerNotificationPublisher;
    }

    public LoanApplicationDTO save(LoanApplicationDTO loanApplicationDTO) {
        log.debug("Saving new loan application: {}", loanApplicationDTO);

        BigDecimal loanAmount = loanApplicationDTO.getAmount();
        String loanReference = generateLoanApplicationReference(loanApplicationDTO.getNationalId());

        loanApplicationDTO.setAmount(loanAmount.setScale(0, RoundingMode.UP));
        loanApplicationDTO.setLoanApplicationReference(loanReference);

        validateLoanApplications(loanApplicationDTO);

        loanApplicationDTO = updateLoanApplicationAmount(loanApplicationDTO);

        LoanApplication entity = loanApplicationMapper.toEntity(loanApplicationDTO);
        entity.setStatusCheckAttempts(0);
        entity.setLoanApplicationDate(LocalDate.now());
        entity.setStatus(Constants.PENDING_BOOKING);

        entity = loanApplicationDao.save(entity);
        log.info("Loan application saved with id: {}", entity.getId());

        LoanApplicationDTO savedDto = loanApplicationMapper.toDto(entity);

        log.info("Preparing loan booking request for loan application id: {}", entity.getId());
        prepareLoanBookingRequest(savedDto);

        return savedDto;
    }

    private void prepareLoanBookingRequest(LoanApplicationDTO loanApplicationDTO) {
        log.info("Preparing loan booking request for loan application id: {}", loanApplicationDTO.getId());

        if(loanApplicationDTO.getLoanApplicationType().equals(Constants.NEW_LOAN)) {
            loanBookingRequestService.prepareLoanBookingRequest(loanApplicationDTO);
        }
        else if(loanApplicationDTO.getLoanApplicationType().equals(Constants.TOP_UP)) {
            loanTopupRequestService.prepareLoanTopupRequest(loanApplicationDTO);
        }
        else {
            log.error("Invalid loan application type: {}", loanApplicationDTO.getLoanApplicationType());
            throw new BadRequestException("Invalid loan application type: " + loanApplicationDTO.getLoanApplicationType());
        }
    }

    private void validateLoanApplications(LoanApplicationDTO loanApplicationDTO) {
        log.info("Validating loan application: {}", loanApplicationDTO);

        List<String> pendingStatuses = List.of(Constants.PENDING_BOOKING, Constants.PENDING_DISBURSEMENT);
        if(loanApplicationDao.existsByCustomerIdAndStatusIn(loanApplicationDTO.getCustomerId(), pendingStatuses)) {
            log.error("Customer with id {} already has a loan application with status {}.", loanApplicationDTO.getCustomerId(), loanApplicationDTO.getStatus());
            throw new BadRequestException("Customer already has a pending loan application.");
        }

        LocalDate today = LocalDate.now();
        boolean hasDisbursedLoanToday = loanApplicationDao.existsByCustomerIdAndStatusAndLoanApplicationDate(
                loanApplicationDTO.getCustomerId(),
                Constants.DISBURSED,
                today
        );

        if (hasDisbursedLoanToday) {
            log.error("Customer with id {} has already received a loan disbursement today.", loanApplicationDTO.getCustomerId());
            throw new BadRequestException("You have already received a loan disbursement today. Please try again tomorrow.");
        }

        if(loanApplicationDao.existsByLoanApplicationReferenceAndStatus(loanApplicationDTO.getLoanApplicationReference(), Constants.DISBURSED)) {
            log.error("A loan application with reference {} has already been disbursed.", loanApplicationDTO.getLoanApplicationReference());
            throw new BadRequestException("A loan application with this reference has already been disbursed.");
        }

        if(loanApplicationDTO.getLoanApplicationType().equals(Constants.NEW_LOAN)) {
            log.info("Validating new loan application for customer id: {}", loanApplicationDTO.getCustomerId());
            loanContractService.validateNewLoan(loanApplicationDTO.getCustomerId());
        }

        else if(loanApplicationDTO.getLoanApplicationType().equals(Constants.TOP_UP)) {
            log.info("Validating loan top-up application for customer id: {}", loanApplicationDTO.getCustomerId());
            loanContractService.validateLoanTopup(loanApplicationDTO.getCustomerId(), loanApplicationDTO.getPreviousLoanApplicationReference(), loanApplicationDTO.getAmount());
        }

        else if(!loanApplicationDTO.getLoanApplicationType().equals(Constants.NEW_LOAN)
                && !loanApplicationDTO.getLoanApplicationType().equals(Constants.TOP_UP)) {
            log.error("Invalid loan application type: {}", loanApplicationDTO.getLoanApplicationType());
            throw new BadRequestException("Invalid loan application type.");
        }
    }

    public LoanApplicationDTO updateLoanApplicationAmount(LoanApplicationDTO loanApplicationDTO) {
        log.info("Updating loan application amount for top-up application: {}", loanApplicationDTO);

        loanApplicationDTO.setDisbursementAmount(loanApplicationDTO.getAmount());

        if(loanApplicationDTO.getLoanApplicationType().equals(Constants.TOP_UP)) {
            LoanContractDTO loanContractDTO = loanContractService.findByLoanReference(loanApplicationDTO.getPreviousLoanApplicationReference());

            BigDecimal outstandingBalance = loanContractDTO.getTotalOutstandingBalance();
            BigDecimal loanAmount = loanApplicationDTO.getAmount();
            BigDecimal newLoanAmount = loanAmount.add(outstandingBalance);

            loanApplicationDTO.setAmount(newLoanAmount.setScale(0, RoundingMode.UP));
        }

        log.info("Updated loan application amount to: {}", loanApplicationDTO.getAmount());
        return loanApplicationDTO;
    }

    public String generateLoanApplicationReference(String nationalId) {
        log.info("Generating loan application reference");

        if (nationalId == null || nationalId.isBlank()) {
            log.error("An error occurred while generating loan application reference: National ID is required.");
            throw new BadRequestException("National ID is required to generate reference.");
        }

        LocalDate today = LocalDate.now();
        String datePart = today.format(DateTimeFormatter.ofPattern("MMdd"));
        long todayLoanCount = loanApplicationDao.countByLoanApplicationDate(today);
        String sequencePart = String.format("%04d", todayLoanCount + 1);

        String reference = prefix + datePart + sequencePart;

        log.info("Generated loan application reference: {}", reference);
        return reference;
    }

    public LoanApplicationDTO update(Long id, LoanApplicationDTO loanApplicationDTO) {
        if (id == null) {
            log.error("Loan application ID must not be null for update.");
            throw new BadRequestException("Loan application ID must not be null for update.");
        }

        BigDecimal loanAmount = loanApplicationDTO.getAmount();
        loanApplicationDTO.setAmount(loanAmount.setScale(0, RoundingMode.UP));

        LoanApplication existingApplication = loanApplicationDao.findById(id)
                .orElseThrow(() -> new BadRequestException("Loan application not found with id " + id));

        String previousStatus = existingApplication.getStatus();
        assertValidStatusTransition(previousStatus, loanApplicationDTO.getStatus());

        existingApplication.setStatus(loanApplicationDTO.getStatus());
        loanApplicationDTO = loanApplicationMapper.toDto(loanApplicationDao.save(existingApplication));
        notifyIfLoanApplicationFailed(previousStatus, loanApplicationDTO);

        log.info("Loan application updated with id: {}", existingApplication.getId());
        return loanApplicationDTO;
    }

    public Page<LoanApplicationDTO> findByCriteria(LoanApplicationCriteria criteria, Pageable pageable) {
        log.debug("Finding loan applications by criteria: {}", criteria);
        var page = loanApplicationDao.findAll(
                        LoanApplicationSpecification.byCriteria(criteria), pageable)
                .map(loanApplicationMapper::toDto);
        log.info("Found {} loan applications", page.getTotalElements());
        return page;
    }

    public Optional<LoanApplicationDTO> findOne(Long id) {
        log.debug("Finding loan application by id: {}", id);
        return loanApplicationDao.findById(id)
                .map(loanApplicationMapper::toDto);
    }

    public List<LoanApplication> getPendingDisbursements() {
        log.info("Getting pending loan applications for disbursement");

        return loanApplicationDao.findTop500ByStatusAndStatusCheckAttemptsLessThan(
                Constants.PENDING_DISBURSEMENT,
                10
        );
    }

    public void delete(Long id) {
        log.debug("Deleting loan application by id: {}", id);
        loanApplicationDao.deleteById(id);
        log.info("Loan application deleted with id: {}", id);
    }

    public LoanApplicationDTO postDisbursementUpdate(Long loanApplicationId) {
        log.info("Updating loan application {} post disbursement", loanApplicationId);

        LoanApplicationDTO loanApplicationDTO = findOne(loanApplicationId)
                .orElseThrow(() -> new BadRequestException("Loan application with id " + loanApplicationId + " not found."));

        loanApplicationDTO.setStatus(Constants.DISBURSED);

        update(loanApplicationId, loanApplicationDTO);
        log.info("Loan application {} updated to DISBURSED", loanApplicationId);

        return loanApplicationDTO;
    }

    @Transactional
    public int claimForDisbursement(LoanDisbursementClaimRequestDTO request) {
        log.info("Attempting to claim loan application {} for disbursement", request.getLoanApplicationReference());

        if (request == null || request.getLoanApplicationReference() == null || request.getLoanApplicationReference().isBlank()) {
            log.info("Loan application reference is required to claim for disbursement.");
            throw new BadRequestException("Loan application reference is required.");
        }

        if (request.getDisbursementClaimId() == null || request.getDisbursementClaimId().isBlank()) {
            log.info("Disbursement claim id is required to claim for disbursement.");
            throw new BadRequestException("Disbursement claim id is required.");
        }

        return loanApplicationDao.claimForDisbursement(
                request.getLoanApplicationReference(),
                Constants.PENDING_DISBURSEMENT,
                request.getDisbursementClaimId()
        );
    }

    @Transactional
    public LoanApplicationDTO completeDisbursement(String loanApplicationReference, String claimId) {
        log.info("Completing disbursement for loan application reference {}", loanApplicationReference);

        if (loanApplicationReference == null || loanApplicationReference.isBlank()) {
            throw new BadRequestException("Loan application reference is required.");
        }

        if (claimId == null || claimId.isBlank()) {
            throw new BadRequestException("Disbursement claim id is required.");
        }

        LoanApplication loanApplication = loanApplicationDao.findByLoanApplicationReference(loanApplicationReference)
                .orElseThrow(() -> new BadRequestException("Loan application not found."));

        if (!Constants.PENDING_DISBURSEMENT.equals(loanApplication.getStatus())) {
            throw new BadRequestException("Loan application is not pending disbursement.");
        }

        if (loanApplication.getDisbursementClaimId() == null || !claimId.equals(loanApplication.getDisbursementClaimId())) {
            throw new BadRequestException("Disbursement claim id does not match.");
        }

        loanApplication.setStatus(Constants.DISBURSED);
        loanApplication = loanApplicationDao.save(loanApplication);
        return loanApplicationMapper.toDto(loanApplication);
    }

    @EventListener
    public void handleUpdateLoanApplicationtatus(UpdateLoanApplicationStatus event) {
        log.info("Received loan application event for loan application: {}", event.getLoanApplicationId());

        Optional<LoanApplicationDTO> loanApplicationDTO = findOne(event.getLoanApplicationId());

        if(loanApplicationDTO.isPresent()) {
            LoanApplicationDTO loanApplication = loanApplicationDTO.get();
            loanApplication.setStatus(event.getStatus());

            try {
                update(loanApplication.getId(), loanApplication);
            } catch (BadRequestException e) {
                throw new RuntimeException(e);
            }

            log.info("Loan application with id {} updated to {}", loanApplication.getId(), event.getStatus());
        } else {
            log.error("Loan application with id {} not found.", event.getLoanApplicationId());
        }
    }

    private void notifyIfLoanApplicationFailed(String previousStatus, LoanApplicationDTO loanApplicationDTO) {
        if (!Constants.FAILED.equalsIgnoreCase(loanApplicationDTO.getStatus())) {
            return;
        }

        if (Constants.FAILED.equalsIgnoreCase(previousStatus)) {
            return;
        }

        try {
            customerNotificationPublisher.sendAll(
                    loanApplicationDTO.getPhoneNumber(),
                    Constants.LOAN_APPLICATION_FAILED_MESSAGE
            );
        } catch (Exception e) {
            log.error("Failed to publish loan application failure notification for application {}",
                    loanApplicationDTO.getId(),
                    e);
        }
    }

    private static final List<String> STATUS_FLOW = List.of(
            Constants.PENDING,
            Constants.PENDING_BOOKING,
            Constants.PENDING_DISBURSEMENT,
            Constants.DISBURSED
    );

    private void assertValidStatusTransition(String currentStatus, String nextStatus) {
        log.info("Validating loan application status transition: {}", currentStatus);

        if (nextStatus == null || nextStatus.isBlank() || nextStatus.equals(currentStatus)) {
            return; // no change (or no status provided) => OK
        }

        // FAILED is a terminal error status for in-flight applications.
        if (Constants.FAILED.equals(nextStatus)) {
            if (List.of(
                    Constants.PENDING,
                    Constants.PENDING_BOOKING,
                    Constants.PENDING_DISBURSEMENT
            ).contains(currentStatus)) {
                return;
            }

            throw new BadRequestException("Invalid status transition from " + currentStatus + " to " + nextStatus);
        }

        int currentIndex = STATUS_FLOW.indexOf(currentStatus);
        int nextIndex = STATUS_FLOW.indexOf(nextStatus);

        if (currentIndex < 0) {
            throw new BadRequestException("Unknown current status: " + currentStatus);
        }
        if (nextIndex < 0) {
            throw new BadRequestException("Unknown target status: " + nextStatus);
        }

        // Prevent revert (going backwards)
        if (nextIndex < currentIndex) {
            throw new BadRequestException(
                    "Status cannot be reverted from " + currentStatus + " to " + nextStatus
            );
        }

        // Prevent skipping steps (optional but usually desired)
        if (nextIndex > currentIndex + 1) {
            throw new BadRequestException(
                    "Invalid status transition from " + currentStatus + " to " + nextStatus
                            + ". Next allowed status is " + STATUS_FLOW.get(currentIndex + 1)
            );
        }
    }

}
