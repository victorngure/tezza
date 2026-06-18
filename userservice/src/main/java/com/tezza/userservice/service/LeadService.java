package com.tezza.userservice.service;

import com.tezza.userservice.criteria.LeadCriteria;
import com.tezza.userservice.dao.LeadDao;
import com.tezza.userservice.dto.LeadDTO;
import com.tezza.userservice.mapper.LeadMapper;
import com.tezza.userservice.model.Lead;
import com.tezza.userservice.shared.constants.Constants;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.shared.util.EmailValidator;
import com.tezza.userservice.shared.util.PhoneNumberCleaner;
import com.tezza.userservice.shared.util.PhoneNumberValidator;
import com.tezza.userservice.specification.LeadSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@Transactional
public class LeadService {
    private static final Logger log = LoggerFactory.getLogger(AuthService.class);

    private final LeadDao leadDao;
    private final LeadMapper leadMapper;

    public LeadService(LeadDao leadDao, LeadMapper leadMapper) {
        this.leadDao = leadDao;
        this.leadMapper = leadMapper;
    }

    public LeadDTO save(LeadDTO leadDTO) {
        if(leadDTO == null || !StringUtils.hasText(leadDTO.getFullNames()) ||
                !StringUtils.hasText(leadDTO.getEmail()) ||
                !StringUtils.hasText(leadDTO.getPhoneNumber())
        ) {
            log.error("LeadDTO is null or empty");
            throw new BadRequestException("Invalid data, please fill all fields.");
        }

        if (!EmailValidator.validateEmail(leadDTO.getEmail()).isValid()) {
            log.error("Invalid email address.");
            throw new BadRequestException("Invalid email address.");
        }

        String phoneNumber = PhoneNumberCleaner.clean(leadDTO.getPhoneNumber());

        if (!PhoneNumberValidator.validatePhoneNumber(phoneNumber).isValid()) {
            log.error("Invalid phone number.");
            throw new BadRequestException("Invalid phone number.");
        }

        Lead lead = leadMapper.toEntity(leadDTO);

        lead.setStatus(Constants.PENDING);
        lead = leadDao.save(lead);
        return leadMapper.toDto(lead);
    }

    public LeadDTO update(LeadDTO leadDTO) {
        Lead lead = leadMapper.toEntity(leadDTO);
        lead = leadDao.save(lead);
        return leadMapper.toDto(lead);
    }

    @Transactional(readOnly = true)
    public Page<LeadDTO> findByCriteria(LeadCriteria criteria, Pageable pageable) {
        Specification<Lead> specification = LeadSpecification.byCriteria(criteria);
        return leadDao.findAll(specification, pageable)
                .map(leadMapper::toDto);
    }

    @Transactional(readOnly = true)
    public long countByCriteria(LeadCriteria criteria) {
        Specification<Lead> specification = LeadSpecification.byCriteria(criteria);
        return leadDao.count(specification);
    }

    @Transactional(readOnly = true)
    public LeadDTO findOne(Long id) {
        return leadDao.findById(id)
                .map(leadMapper::toDto)
                .orElse(new LeadDTO());
    }

    public void delete(Long id) {
        leadDao.deleteById(id);
    }
}
