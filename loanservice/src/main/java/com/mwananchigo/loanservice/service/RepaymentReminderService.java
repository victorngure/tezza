package com.mwananchigo.loanservice.service;

import com.mwananchigo.loanservice.criteria.RepaymentReminderCriteria;
import com.mwananchigo.loanservice.dao.LoanApplicationDao;
import com.mwananchigo.loanservice.dao.LoanContractDao;
import com.mwananchigo.loanservice.dao.RepaymentReminderDao;
import com.mwananchigo.loanservice.dto.LoanApplicationDTO;
import com.mwananchigo.loanservice.dto.RepaymentReminderDTO;
import com.mwananchigo.loanservice.dto.SmsDTO;
import com.mwananchigo.loanservice.mapper.RepaymentReminderMapper;
import com.mwananchigo.loanservice.model.LoanApplication;
import com.mwananchigo.loanservice.model.LoanContract;
import com.mwananchigo.loanservice.model.RepaymentReminder;
import com.mwananchigo.loanservice.shared.constants.Constants;
import com.mwananchigo.loanservice.shared.exceptions.BadRequestException;
import com.mwananchigo.loanservice.shared.util.FirstWordExtractor;
import com.mwananchigo.loanservice.specification.RepaymentReminderSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class RepaymentReminderService {
    private static final Logger log = LoggerFactory.getLogger(RepaymentReminderService.class);
    private static final ZoneId BUSINESS_ZONE = ZoneId.of("Africa/Nairobi");

    private final Queue smsQueue;
    private final RabbitTemplate rabbitTemplate;
    private final LoanContractDao loanContractDao;
    private final LoanApplicationDao loanApplicationDao;
    private final RepaymentReminderDao repaymentReminderDao;
    private final RepaymentReminderMapper repaymentReminderMapper;
    private final LoanApplicationService loanApplicationService;

    public RepaymentReminderService(Queue smsQueue,
                                    RabbitTemplate rabbitTemplate,
                                    LoanContractDao loanContractDao,
                                    LoanApplicationDao loanApplicationDao,
                                    RepaymentReminderDao repaymentReminderDao,
                                    RepaymentReminderMapper repaymentReminderMapper, LoanApplicationService loanApplicationService) {
        this.smsQueue = smsQueue;
        this.rabbitTemplate = rabbitTemplate;
        this.loanContractDao = loanContractDao;
        this.loanApplicationDao = loanApplicationDao;
        this.repaymentReminderDao = repaymentReminderDao;
        this.repaymentReminderMapper = repaymentReminderMapper;
        this.loanApplicationService = loanApplicationService;
    }

    public RepaymentReminderDTO save(RepaymentReminderDTO dto) {
        log.debug("Saving new repayment reminder configuration: {}", dto);
        var entity = repaymentReminderMapper.toEntity(dto);
        if (entity.getActive() == null) {
            entity.setActive(true);
        }
        entity = repaymentReminderDao.save(entity);
        log.info("Repayment reminder configuration saved with id: {}", entity.getId());
        return repaymentReminderMapper.toDto(entity);
    }

    public RepaymentReminderDTO update(Long id, RepaymentReminderDTO dto) {
        if (id == null) {
            log.error("Repayment reminder ID must not be null for update.");
            throw new BadRequestException("Repayment reminder ID must not be null for update.");
        }
        if (!repaymentReminderDao.existsById(id)) {
            log.error("Repayment reminder with id {} not found for update.", id);
            throw new BadRequestException("Repayment reminder with id " + id + " not found.");
        }

        var entity = repaymentReminderMapper.toEntity(dto);
        if (entity.getActive() == null) {
            entity.setActive(true);
        }
        entity = repaymentReminderDao.save(entity);
        log.info("Repayment reminder configuration updated with id: {}", entity.getId());
        return repaymentReminderMapper.toDto(entity);
    }

    public Page<RepaymentReminderDTO> findByCriteria(RepaymentReminderCriteria criteria, Pageable pageable) {
        log.debug("Finding repayment reminder configurations by criteria: {}", criteria);
        var spec = RepaymentReminderSpecification.byCriteria(criteria);
        var page = repaymentReminderDao.findAll(spec, pageable).map(repaymentReminderMapper::toDto);
        log.info("Found {} repayment reminder configurations", page.getTotalElements());
        return page;
    }

    public Optional<RepaymentReminderDTO> findOne(Long id) {
        log.debug("Finding repayment reminder configuration by id: {}", id);
        return repaymentReminderDao.findById(id).map(repaymentReminderMapper::toDto);
    }

    public void delete(Long id) {
        log.debug("Deleting repayment reminder configuration id: {}", id);
        repaymentReminderDao.deleteById(id);
        log.info("Repayment reminder configuration deleted with id: {}", id);
    }

    @Transactional(readOnly = true)
    public void processDailyRepaymentReminders() {
        LocalDate today = LocalDate.now(BUSINESS_ZONE);
        List<RepaymentReminder> activeReminders = repaymentReminderDao.findByActiveTrueOrderByDaysOffsetAsc();
        List<String> contractStatuses = Arrays.asList(Constants.ACTIVE, Constants.OVERDUE);

        if (activeReminders.isEmpty()) {
            log.info("No active repayment reminder configurations found for {}", today);
            return;
        }

        List<LoanContract> contracts = loanContractDao.findByStatusIn(contractStatuses);
        if (contracts.isEmpty()) {
            log.info("No ACTIVE/OVERDUE contracts found for repayment reminder run on {}", today);
            return;
        }

        log.info("Processing {} reminder config(s) against {} ACTIVE/OVERDUE contract(s) for {}",
                activeReminders.size(), contracts.size(), today);

        for (LoanContract contract : contracts) {
            if (contract.getDueDate() == null) {
                log.debug("Skipping loan contract id={} because dueDate is null", contract.getId());
                continue;
            }

            for (RepaymentReminder reminder : activeReminders) {
                if (reminder.getDaysOffset() == null) {
                    log.warn("Skipping reminder config id={} because daysOffset is null", reminder.getId());
                    continue;
                }

                LocalDate triggerDate = contract.getDueDate().plusDays(reminder.getDaysOffset());
                if (!today.equals(triggerDate)) {
                    continue;
                }

                sendReminderSms(reminder, contract);
            }
        }
    }

    private void sendReminderSms(RepaymentReminder reminder, LoanContract contract) {
        if (contract == null || contract.getLoanApplication() == null || contract.getLoanApplication().getId() == null) {
            log.warn("Skipping reminder for contract id={} because loan application reference is missing", contract.getId());
            return;
        }

        LoanApplicationDTO loanApplication = loanApplicationService.findOne(contract.getLoanApplication().getId())
                .orElse(null);

        if(loanApplication == null || loanApplication.getPhoneNumber() == null) {
            log.warn("Skipping reminder for contract id={} because loan application or phone number is missing", contract.getId());
            return;
        }

        if (contract.getAmountDue() == null || contract.getDueDate() == null) {
            log.warn("Skipping reminder for contract id={} because amountDue/dueDate is missing", contract.getId());
            return;
        }

        String firstName = FirstWordExtractor.getFirstWord(contract.getCustomerName());
        String dueDateText = contract.getDueDate().toString();
        String message = buildMessage(
                reminder.getTemplateCode(),
                reminder.getDaysOffset(),
                firstName,
                contract.getAmountDue().toPlainString(),
                dueDateText
        );

        SmsDTO smsDTO = new SmsDTO();

        smsDTO.setMessage(message);
        smsDTO.setPhoneNumber(loanApplication.getPhoneNumber());
        smsDTO.setScheduledAt(LocalDate.now(BUSINESS_ZONE).atTime(8, 0)); // Schedule for 8 AM on the trigger date

        rabbitTemplate.convertAndSend(smsQueue.getName(), smsDTO);
        log.info("Repayment reminder sms queued for contractId={}, phoneNumber={}, template={}",
                contract.getId(), loanApplication.getPhoneNumber(), reminder.getTemplateCode());
    }

    private String buildMessage(String templateCode, Integer daysOffset, String firstName, String amount, String dueDateText) {
        String code = templateCode == null ? "" : templateCode;
        switch (code) {
            case Constants.REPAYMENT_REMINDER_TEMPLATE_BEFORE_DUE_DATE:
                return String.format(Constants.LOAN_REPAYMENT_REMINDER_BEFORE_DUE_DATE_SMS, firstName, amount, dueDateText);
            case Constants.REPAYMENT_REMINDER_TEMPLATE_ON_DUE_DATE:
                return String.format(Constants.LOAN_REPAYMENT_REMINDER_ON_DUE_DATE_SMS, firstName, amount, dueDateText);
            case Constants.REPAYMENT_REMINDER_TEMPLATE_AFTER_DUE_DATE:
                return String.format(Constants.LOAN_REPAYMENT_REMINDER_AFTER_DUE_DATE_SMS, firstName, amount, dueDateText);
            default:
                return buildFallbackMessage(daysOffset, firstName, amount, dueDateText);
        }
    }

    private String buildFallbackMessage(Integer daysOffset, String firstName, String amount, String dueDateText) {
        int offset = daysOffset == null ? 0 : daysOffset;
        if (offset < 0) {
            return String.format(Constants.LOAN_REPAYMENT_REMINDER_BEFORE_DUE_DATE_SMS, firstName, amount, dueDateText);
        }
        if (offset == 0) {
            return String.format(Constants.LOAN_REPAYMENT_REMINDER_ON_DUE_DATE_SMS, firstName, amount, dueDateText);
        }
        return String.format(Constants.LOAN_REPAYMENT_REMINDER_AFTER_DUE_DATE_SMS, firstName, amount, dueDateText);
    }
}
