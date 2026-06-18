package com.tezza.userservice.service;

import com.tezza.userservice.criteria.SecurityQuestionCriteria;
import com.tezza.userservice.dao.SecurityQuestionDao;
import com.tezza.userservice.dao.UserDao;
import com.tezza.userservice.dto.SecurityQuestionDTO;
import com.tezza.userservice.mapper.SecurityQuestionMapper;
import com.tezza.userservice.model.SecurityQuestion;
import com.tezza.userservice.model.User;
import com.tezza.userservice.shared.constants.Constants;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.specification.SecurityQuestionSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@Transactional
public class SecurityQuestionService {
    private static final Logger log = LoggerFactory.getLogger(SecurityQuestionService.class);

    private final UserDao userDao;
    private final SecurityQuestionDao securityQuestionDao;
    private final SecurityQuestionMapper securityQuestionMapper;

    public SecurityQuestionService(UserDao userDao, SecurityQuestionDao securityQuestionDao, SecurityQuestionMapper securityQuestionMapper) {
        this.userDao = userDao;
        this.securityQuestionDao = securityQuestionDao;
        this.securityQuestionMapper = securityQuestionMapper;
    }

    public SecurityQuestionDTO save(SecurityQuestionDTO securityQuestionDTO) {
        validate(securityQuestionDTO);

        SecurityQuestion securityQuestion = securityQuestionMapper.toEntity(securityQuestionDTO);
        securityQuestion = securityQuestionDao.save(securityQuestion);

        return securityQuestionMapper.toDto(securityQuestion);
    }

    public SecurityQuestionDTO update(SecurityQuestionDTO securityQuestionDTO) {
        if (securityQuestionDTO.getId() == null) {
            throw new BadRequestException("Security question id is required.");
        }

        validate(securityQuestionDTO);

        SecurityQuestion securityQuestion = securityQuestionMapper.toEntity(securityQuestionDTO);
        securityQuestion = securityQuestionDao.save(securityQuestion);

        return securityQuestionMapper.toDto(securityQuestion);
    }

    @Transactional(readOnly = true)
    public Page<SecurityQuestionDTO> findByCriteria(SecurityQuestionCriteria criteria, Pageable pageable) {
        Specification<SecurityQuestion> specification = SecurityQuestionSpecification.byCriteria(criteria);
        return securityQuestionDao.findAll(specification, pageable)
                .map(securityQuestionMapper::toDto);
    }

    @Transactional(readOnly = true)
    public long countByCriteria(SecurityQuestionCriteria criteria) {
        Specification<SecurityQuestion> specification = SecurityQuestionSpecification.byCriteria(criteria);
        return securityQuestionDao.count(specification);
    }

    @Transactional(readOnly = true)
    public SecurityQuestionDTO findOne(Long id) {
        return securityQuestionDao.findById(id)
                .map(securityQuestionMapper::toDto)
                .orElseThrow(() -> new BadRequestException("Security question not found with id " + id));
    }

    @Transactional(readOnly = true)
    public List<SecurityQuestionDTO> findSetupQuestions(Long userId) {
        User user = userDao.findById(userId)
                .orElseThrow(() -> new BadRequestException("User not found with id " + userId));

        if (!StringUtils.hasText(user.getUserType())) {
            throw new BadRequestException("User type is required.");
        }

        return securityQuestionDao
                .findTop5ByStatusIgnoreCaseAndUserTypeIgnoreCaseOrderByIdAsc(
                        Constants.ACTIVE,
                        user.getUserType()
                ).stream()
                .map(q -> {
                    SecurityQuestionDTO dto = new SecurityQuestionDTO();
                    dto.setId(q.getId());
                    dto.setQuestion(q.getQuestion());
                    return dto;
                })
                .toList();
    }

    public void delete(Long id) {
        securityQuestionDao.deleteById(id);
    }

    private void validate(SecurityQuestionDTO securityQuestionDTO) {
        if (securityQuestionDTO == null) {
            log.error("SecurityQuestionDTO is null");
            throw new BadRequestException("Security question details are required.");
        }

        if (!StringUtils.hasText(securityQuestionDTO.getQuestion())) {
            throw new BadRequestException("Question is required.");
        }

        if (!StringUtils.hasText(securityQuestionDTO.getUserType())) {
            throw new BadRequestException("User type is required.");
        }

        if (!StringUtils.hasText(securityQuestionDTO.getStatus())) {
            throw new BadRequestException("Status is required.");
        }
    }
}
