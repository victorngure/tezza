package com.tezza.userservice.service;

import com.tezza.userservice.criteria.PasswordResetRequestCriteria;
import com.tezza.userservice.dao.PasswordResetRequestDao;
import com.tezza.userservice.dao.UserDao;
import com.tezza.userservice.dto.PasswordResetRequestDTO;
import com.tezza.userservice.mapper.PasswordResetRequestMapper;
import com.tezza.userservice.model.PasswordResetRequest;
import com.tezza.userservice.model.User;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.specification.PasswordResetRequestSpecification;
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
public class PasswordResetRequestService {
    private static final Logger log = LoggerFactory.getLogger(PasswordResetRequestService.class);

    private final UserDao userDao;
    private final PasswordResetRequestDao passwordResetRequestDao;
    private final PasswordResetRequestMapper passwordResetRequestMapper;

    public PasswordResetRequestService(UserDao userDao,
                                       PasswordResetRequestDao passwordResetRequestDao,
                                       PasswordResetRequestMapper passwordResetRequestMapper) {
        this.userDao = userDao;
        this.passwordResetRequestDao = passwordResetRequestDao;
        this.passwordResetRequestMapper = passwordResetRequestMapper;
    }

    public PasswordResetRequestDTO save(PasswordResetRequestDTO passwordResetRequestDTO) {
        User user = validate(passwordResetRequestDTO);

        PasswordResetRequest passwordResetRequest = passwordResetRequestMapper.toEntity(passwordResetRequestDTO);
        passwordResetRequest.setUsername(user.getUsername());
        passwordResetRequest.setFullNames(user.getFullNames());
        passwordResetRequest.setUserType(user.getUserType());
        passwordResetRequest = passwordResetRequestDao.save(passwordResetRequest);

        return passwordResetRequestMapper.toDto(passwordResetRequest);
    }

    public PasswordResetRequestDTO update(PasswordResetRequestDTO passwordResetRequestDTO) {
        if (passwordResetRequestDTO.getId() == null) {
            throw new BadRequestException("Password reset request id is required.");
        }

        User user = validate(passwordResetRequestDTO);

        PasswordResetRequest passwordResetRequest = passwordResetRequestMapper.toEntity(passwordResetRequestDTO);
        passwordResetRequest.setUsername(user.getUsername());
        passwordResetRequest.setFullNames(user.getFullNames());
        passwordResetRequest.setUserType(user.getUserType());
        passwordResetRequest = passwordResetRequestDao.save(passwordResetRequest);

        return passwordResetRequestMapper.toDto(passwordResetRequest);
    }

    @Transactional(readOnly = true)
    public Page<PasswordResetRequestDTO> findByCriteria(PasswordResetRequestCriteria criteria, Pageable pageable) {
        Specification<PasswordResetRequest> specification = PasswordResetRequestSpecification.byCriteria(criteria);
        return passwordResetRequestDao.findAll(specification, pageable)
                .map(passwordResetRequestMapper::toDto);
    }

    @Transactional(readOnly = true)
    public long countByCriteria(PasswordResetRequestCriteria criteria) {
        Specification<PasswordResetRequest> specification = PasswordResetRequestSpecification.byCriteria(criteria);
        return passwordResetRequestDao.count(specification);
    }

    @Transactional(readOnly = true)
    public PasswordResetRequestDTO findOne(Long id) {
        return passwordResetRequestDao.findById(id)
                .map(passwordResetRequestMapper::toDto)
                .orElseThrow(() -> new BadRequestException("Password reset request not found with id " + id));
    }

    public void delete(Long id) {
        passwordResetRequestDao.deleteById(id);
    }

    private User validate(PasswordResetRequestDTO passwordResetRequestDTO) {
        if (passwordResetRequestDTO == null) {
            log.error("PasswordResetRequestDTO is null");
            throw new BadRequestException("Password reset request details are required.");
        }

        if (passwordResetRequestDTO.getUser() == null || passwordResetRequestDTO.getUser().getId() == null) {
            throw new BadRequestException("User is required.");
        }

        if (!StringUtils.hasText(passwordResetRequestDTO.getStatus())) {
            throw new BadRequestException("Status is required.");
        }

        if (passwordResetRequestDTO.getOtpVerified() == null) {
            throw new BadRequestException("otpVerified is required.");
        }

        if (passwordResetRequestDTO.getSecurityQuestionsVerified() == null) {
            throw new BadRequestException("securityQuestionsVerified is required.");
        }

        User user = userDao.findById(passwordResetRequestDTO.getUser().getId())
                .orElseThrow(() -> new BadRequestException("User not found with id " + passwordResetRequestDTO.getUser().getId()));

        if (StringUtils.hasText(passwordResetRequestDTO.getUsername())
                && !passwordResetRequestDTO.getUsername().equals(user.getUsername())) {
            throw new BadRequestException("Username does not match the selected user.");
        }

        if (StringUtils.hasText(passwordResetRequestDTO.getFullNames())
                && !passwordResetRequestDTO.getFullNames().equals(user.getFullNames())) {
            throw new BadRequestException("Full names do not match the selected user.");
        }

        if (StringUtils.hasText(passwordResetRequestDTO.getUserType())
                && !passwordResetRequestDTO.getUserType().equals(user.getUserType())) {
            throw new BadRequestException("User type does not match the selected user.");
        }

        return user;
    }
}
