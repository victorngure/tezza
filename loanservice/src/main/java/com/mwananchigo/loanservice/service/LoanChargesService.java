package com.mwananchigo.loanservice.service;

import com.mwananchigo.loanservice.criteria.LoanChargesCriteria;
import com.mwananchigo.loanservice.dao.LoanChargesDao;
import com.mwananchigo.loanservice.dto.LoanChargesDTO;
import com.mwananchigo.loanservice.dto.LoanContractDTO;
import com.mwananchigo.loanservice.dto.LoanDetailsDTO;
import com.mwananchigo.loanservice.mapper.LoanChargesMapper;
import com.mwananchigo.loanservice.shared.constants.Constants;
import com.mwananchigo.loanservice.specification.LoanChargesSpecification;
import com.mwananchigo.loanservice.shared.exceptions.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class LoanChargesService {

    private static final Logger log = LoggerFactory.getLogger(LoanChargesService.class);

    private final LoanChargesDao loanChargesDao;
    private final LoanChargesMapper loanChargesMapper;

    public LoanChargesService(LoanChargesDao loanChargesDao,
                              LoanChargesMapper loanChargesMapper) {
        this.loanChargesDao = loanChargesDao;
        this.loanChargesMapper = loanChargesMapper;
    }

    public LoanChargesDTO save(LoanChargesDTO dto) {
        log.debug("Saving new loan charge: {}", dto);
        var entity = loanChargesMapper.toEntity(dto);
        entity = loanChargesDao.save(entity);
        log.info("Loan charge saved with id: {}", entity.getId());
        return loanChargesMapper.toDto(entity);
    }

    public LoanChargesDTO update(Long id, LoanChargesDTO dto) {
        if (id == null) {
            log.error("Loan charge ID must not be null for update.");
            throw new BadRequestException("Loan charge ID must not be null for update.");
        }
        if(!loanChargesDao.existsById(id)) {
            log.error("Loan charge with id {} not found for update.", id);
            throw new BadRequestException("Loan charge with id " + id + " not found.");
        }

        var entity = loanChargesMapper.toEntity(dto);
        entity = loanChargesDao.save(entity);
        log.info("Loan charge updated with id: {}", entity.getId());
        return loanChargesMapper.toDto(entity);
    }

    public Page<LoanChargesDTO> findByCriteria(LoanChargesCriteria criteria, Pageable pageable) {
        log.debug("Finding loan charges by criteria: {}", criteria);
        var spec = LoanChargesSpecification.byCriteria(criteria);
        var page = loanChargesDao.findAll(spec, pageable)
                .map(entity -> loanChargesMapper.toDto(entity));
        log.info("Found {} loan charges", page.getTotalElements());
        return page;
    }

    public Optional<LoanChargesDTO> findOne(Long id) {
        log.debug("Finding loan charge by id: {}", id);
        return loanChargesDao.findById(id).map(entity -> loanChargesMapper.toDto(entity));
    }

    public void delete(Long id) {
        log.debug("Deleting loan charge id: {}", id);
        loanChargesDao.deleteById(id);
        log.info("Loan charge deleted with id: {}", id);
    }

    public List<LoanChargesDTO> postDisbursementSave(LoanDetailsDTO loanDetailsDTO, LoanContractDTO loanContractDTO) {
        log.info("Creating loan charges for loan disbursement id: {} and contract id: {}",
                loanDetailsDTO.getId(), loanContractDTO.getId());

        List<LoanChargesDTO> loanCharges = new ArrayList<>();

        LoanChargesDTO processingFee = new LoanChargesDTO();
        processingFee.setLoanContractId(loanContractDTO.getId());
        processingFee.setChargeName(Constants.PROCESSING_FEE);
        processingFee.setChargeValue(loanDetailsDTO.getProcessingFee().toString());

        LoanChargesDTO interest = new LoanChargesDTO();
        processingFee.setLoanContractId(loanContractDTO.getId());
        processingFee.setChargeName(Constants.INTEREST);
        processingFee.setChargeValue(loanDetailsDTO.getOutstandingInterest().toString());

        loanCharges.add(save(interest));
        loanCharges.add(save(processingFee));

        log.info("Processing fee and interest charges created for loan contract id: {}", loanContractDTO.getId());
        return loanCharges;
    }
}
