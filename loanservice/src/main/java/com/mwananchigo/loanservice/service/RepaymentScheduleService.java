package com.mwananchigo.loanservice.service;

import com.mwananchigo.loanservice.criteria.RepaymentScheduleCriteria;
import com.mwananchigo.loanservice.dao.RepaymentScheduleDao;
import com.mwananchigo.loanservice.dto.RepaymentScheduleDTO;
import com.mwananchigo.loanservice.mapper.RepaymentScheduleMapper;
import com.mwananchigo.loanservice.shared.constants.Constants;
import com.mwananchigo.loanservice.shared.exceptions.BadRequestException;
import com.mwananchigo.loanservice.specification.RepaymentScheduleSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class RepaymentScheduleService {

    private static final Logger log = LoggerFactory.getLogger(RepaymentScheduleService.class);

    private final RepaymentScheduleDao repaymentScheduleDao;
    private final RepaymentScheduleMapper repaymentScheduleMapper;
    private final LoanContractService loanContractService;

    public RepaymentScheduleService(RepaymentScheduleDao repaymentScheduleDao,
                                    RepaymentScheduleMapper repaymentScheduleMapper,
                                    LoanContractService loanContractService) {
        this.repaymentScheduleDao = repaymentScheduleDao;
        this.repaymentScheduleMapper = repaymentScheduleMapper;
        this.loanContractService = loanContractService;
    }

    public List<RepaymentScheduleDTO> bulkSave(List<RepaymentScheduleDTO> dtos)  {
        log.debug("Bulk saving repayment schedules: {}", dtos);

        if(dtos == null || dtos.isEmpty()) {
            log.warn("No repayment schedules to save.");
            throw new BadRequestException("No repayment schedules to save.");
        }
        var entities = dtos.stream()
                .map(repaymentScheduleMapper::toEntity)
                .toList();
        entities = repaymentScheduleDao.saveAll(entities);
        log.info("Bulk saved {} repayment schedules", entities.size());
        return entities.stream()
                .map(repaymentScheduleMapper::toDto)
                .toList();
    }

    public RepaymentScheduleDTO save(RepaymentScheduleDTO dto) {
        log.debug("Saving new repayment schedule: {}", dto);
        var entity = repaymentScheduleMapper.toEntity(dto);
        entity = repaymentScheduleDao.save(entity);
        log.info("Repayment schedule saved with id: {}", entity.getId());
        return repaymentScheduleMapper.toDto(entity);
    }

    public RepaymentScheduleDTO update(Long id, RepaymentScheduleDTO dto)  {
        if (id == null) {
            log.error("Repayment schedule ID must not be null for update.");
            throw new BadRequestException("Repayment schedule ID must not be null for update.");
        }
        if(!repaymentScheduleDao.existsById(id)) {
            log.error("Repayment schedule with id {} not found for update.", id);
            throw new BadRequestException("Repayment schedule with id " + id + " not found.");
        }
        var entity = repaymentScheduleMapper.toEntity(dto);
        entity = repaymentScheduleDao.save(entity);
        log.info("Repayment schedule updated with id: {}", entity.getId());
        return repaymentScheduleMapper.toDto(entity);
    }

    public Page<RepaymentScheduleDTO> findByCriteria(RepaymentScheduleCriteria criteria, Pageable pageable) {
        log.debug("Finding repayment schedules by criteria: {}", criteria);
        var spec = RepaymentScheduleSpecification.byCriteria(criteria);
        var page = repaymentScheduleDao.findAll(spec, pageable)
                .map(repaymentScheduleMapper::toDto);
        log.info("Found {} repayment schedules", page.getTotalElements());
        return page;
    }

    public Optional<RepaymentScheduleDTO> findOne(Long id) {
        log.debug("Finding repayment schedule by id: {}", id);
        return repaymentScheduleDao.findById(id).map(repaymentScheduleMapper::toDto);
    }

    public void delete(Long id) {
        log.debug("Deleting repayment schedule id: {}", id);
        repaymentScheduleDao.deleteById(id);
        log.info("Repayment schedule deleted with id: {}", id);
    }

    public void updateRepayment(String amount, Long loanContractId) {
        log.info("Updating repayment schedule for loanContractId={} with paymentAmount='{}'", loanContractId, amount);

        // 1) Parse and validate payment amount
        final BigDecimal paymentAmount;
        try {
            paymentAmount = new BigDecimal(amount);
        } catch (Exception e) {
            log.error("Invalid payment amount '{}' for loanContractId={}", amount, loanContractId);
            throw new BadRequestException("Invalid amount paid: " + amount);
        }

        if (paymentAmount.compareTo(BigDecimal.ZERO) <= 0) {
            log.warn("Rejected paymentAmount={} (must be > 0) for loanContractId={}", paymentAmount, loanContractId);
            throw new BadRequestException("Amount paid must be greater than zero.");
        }

        // 2) Load schedules for the loan contract
        List<RepaymentScheduleDTO> schedules = repaymentScheduleDao.findByLoanContractId(loanContractId)
                .stream()
                .map(repaymentScheduleMapper::toDto)
                .toList();

        if (schedules.isEmpty()) {
            log.warn("No repayment schedules found for loanContractId={}", loanContractId);
            throw new BadRequestException("No repayment schedules found for loan contract id: " + loanContractId);
        }

        log.info("Found {} total schedules for loanContractId={}", schedules.size(), loanContractId);

        // 3) Filter schedules that can receive payment (PENDING / PARTIALLY_PAID), and order them by installmentNumber
        List<RepaymentScheduleDTO> pendingSchedules = schedules.stream()
                .filter(s -> Constants.PENDING.equalsIgnoreCase(s.getStatus())
                        || Constants.PARTIALLY_PAID.equalsIgnoreCase(s.getStatus()))
                .sorted(Comparator.comparing(
                        RepaymentScheduleDTO::getInstallmentNumber,
                        Comparator.nullsLast(Comparator.naturalOrder())
                ))
                .toList();

        if (pendingSchedules.isEmpty()) {
            log.warn("No payable schedules (PENDING/PARTIALLY_PAID) found for loanContractId={}", loanContractId);
            throw new BadRequestException("No pending repayment schedule found for loan contract id: " + loanContractId);
        }

        log.info("Payable schedules count={} for loanContractId={}", pendingSchedules.size(), loanContractId);

        // 4) Apply payment from earliest installment forward
        BigDecimal remaining = paymentAmount;

        for (int i = 0; i < pendingSchedules.size() && remaining.compareTo(BigDecimal.ZERO) > 0; i++) {
            RepaymentScheduleDTO schedule = pendingSchedules.get(i);

            Long scheduleId = schedule.getId();
            Integer instNo = schedule.getInstallmentNumber();
            String statusBefore = schedule.getStatus();

            BigDecimal total = schedule.getTotalAmount();
            if (total == null || total.compareTo(BigDecimal.ZERO) <= 0) {
                log.warn("Skipping scheduleId={} instNo={} due to invalid totalAmount={}", scheduleId, instNo, total);
                continue;
            }

            BigDecimal alreadyPaid = schedule.getAmountPaid() == null ? BigDecimal.ZERO : schedule.getAmountPaid();
            if (alreadyPaid.compareTo(BigDecimal.ZERO) < 0) {
                log.warn("scheduleId={} instNo={} has negative amountPaid={}, normalizing to 0", scheduleId, instNo, alreadyPaid);
                alreadyPaid = BigDecimal.ZERO;
            }

            // Remaining balance on this installment = total - alreadyPaid
            BigDecimal balance = total.subtract(alreadyPaid);

            log.info(
                    "Processing scheduleId={} instNo={} statusBefore={} total={} alreadyPaid={} balance={} remainingPayment={}",
                    scheduleId, instNo, statusBefore, total, alreadyPaid, balance, remaining
            );

            // If it's already cleared, enforce PAID and move on
            if (balance.compareTo(BigDecimal.ZERO) <= 0) {
                schedule.setAmountPaid(total); // clamp
                schedule.setStatus(Constants.PAID);
                update(scheduleId, schedule);

                log.info("scheduleId={} instNo={} already cleared -> set status=PAID, amountPaid={}", scheduleId, instNo, total);
                continue;
            }

            // Apply what we can to this installment
            BigDecimal applied = remaining.min(balance);
            BigDecimal newPaid = alreadyPaid.add(applied);

            schedule.setAmountPaid(newPaid);

            if (newPaid.compareTo(total) >= 0) {
                schedule.setAmountPaid(total); // clamp
                schedule.setStatus(Constants.PAID);
            } else {
                schedule.setStatus(Constants.PARTIALLY_PAID);
            }

            update(scheduleId, schedule);

            log.info(
                    "Applied {} to scheduleId={} instNo={} -> statusAfter={} amountPaidAfter={} remainingBefore={} remainingAfter={}",
                    applied, scheduleId, instNo, schedule.getStatus(), schedule.getAmountPaid(), remaining, remaining.subtract(applied)
            );

            remaining = remaining.subtract(applied);

            // If we fully paid this installment, update loan due date to the next installment's due date
            if (Constants.PAID.equalsIgnoreCase(schedule.getStatus()) && i + 1 < pendingSchedules.size()) {
                RepaymentScheduleDTO repaymentScheduleDTO = pendingSchedules.get(i + 1);

                if (repaymentScheduleDTO.getDueDate() != null &&
                        repaymentScheduleDTO.getTotalAmount() != null &&
                        repaymentScheduleDTO.getTotalAmount().compareTo(BigDecimal.ZERO) > 0) {
                    loanContractService.updateContractRepayment(loanContractId, repaymentScheduleDTO);

                    log.info(
                            "Installment fully paid (scheduleId={} instNo={}); updated loanContractId={} dueDate to next installment instNo={} dueDate={}",
                            scheduleId, instNo, loanContractId, repaymentScheduleDTO.getInstallmentNumber(), repaymentScheduleDTO.getDueDate()
                    );
                } else {
                    log.warn(
                            "Next installment dueDate is null; cannot update loanContractId={} due date (next instNo={})",
                            loanContractId, repaymentScheduleDTO.getInstallmentNumber()
                    );
                }
            }
        }

        // 5) If there is leftover money after clearing all payable installments, log it.
        if (remaining.compareTo(BigDecimal.ZERO) > 0) {
            log.warn(
                    "PaymentAmount={} exceeds outstanding payable installment balances for loanContractId={}. Unallocated amount={}",
                    paymentAmount, loanContractId, remaining
            );
        } else {
            log.info("Payment fully allocated for loanContractId={}. paymentAmount={}", loanContractId, paymentAmount);
        }
    }
}

