package com.mwananchigo.loanservice.service;

import com.mwananchigo.loanservice.criteria.LoanDisbursementCriteria;
import com.mwananchigo.loanservice.dao.LoanDisbursementDao;
import com.mwananchigo.loanservice.dto.LoanDetailsDTO;
import com.mwananchigo.loanservice.mapper.LoanDisbursementMapper;
import com.mwananchigo.loanservice.shared.exceptions.BadRequestException;
import com.mwananchigo.loanservice.specification.LoanDisbursementSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoanDisbursementService {
    private static final Logger log = LoggerFactory.getLogger(LoanDisbursementService.class);
    private final LoanDisbursementDao loanDisbursementDao;
    private final LoanDisbursementMapper loanDisbursementMapper;

    public LoanDisbursementService(LoanDisbursementDao loanDisbursementDao, LoanDisbursementMapper loanDisbursementMapper) {
        this.loanDisbursementDao = loanDisbursementDao;
        this.loanDisbursementMapper = loanDisbursementMapper;
    }

    public LoanDetailsDTO save(LoanDetailsDTO dto) {
        log.debug("Saving new loan disbursement: {}", dto);
        var entity = loanDisbursementMapper.toEntity(dto);
        entity = loanDisbursementDao.save(entity);
        log.info("Loan disbursement saved with id: {}", entity.getId());
        return loanDisbursementMapper.toDto(entity);
    }

    public LoanDetailsDTO update(Long id, LoanDetailsDTO dto) {
        if (id == null) {
            log.error("Loan disbursement ID must not be null for update.");
            throw new BadRequestException("Loan disbursement ID must not be null for update.");
        }
        if (!loanDisbursementDao.existsById(id)) {
            log.error("Loan disbursement with id {} not found for update.", id);
            throw new BadRequestException("Loan disbursement with id " + id + " not found.");
        }
        var entity = loanDisbursementMapper.toEntity(dto);
        entity = loanDisbursementDao.save(entity);
        log.info("Loan disbursement updated with id: {}", entity.getId());
        return loanDisbursementMapper.toDto(entity);
    }

    public Page<LoanDetailsDTO> findByCriteria(LoanDisbursementCriteria criteria, Pageable pageable) {
        log.debug("Finding loan disbursements by criteria: {}", criteria);
        var spec = LoanDisbursementSpecification.byCriteria(criteria);
        var page = loanDisbursementDao.findAll(spec, pageable).map(loanDisbursementMapper::toDto);
        log.info("Found {} loan disbursements", page.getTotalElements());
        return page;
    }

    public Optional<LoanDetailsDTO> findOne(Long id) {
        log.debug("Finding loan disbursement by id: {}", id);
        return loanDisbursementDao.findById(id).map(loanDisbursementMapper::toDto);
    }

    public void delete(Long id) {
        log.debug("Deleting loan disbursement id: {}", id);
        loanDisbursementDao.deleteById(id);
        log.info("Loan disbursement deleted with id: {}", id);
    }
}

