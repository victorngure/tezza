package com.tezza.userservice.service;

import com.tezza.userservice.criteria.UserSecurityQuestionCriteria;
import com.tezza.userservice.dao.PasswordResetRequestDao;
import com.tezza.userservice.dao.SecurityQuestionDao;
import com.tezza.userservice.dao.UserDao;
import com.tezza.userservice.dao.UserSecurityQuestionDao;
import com.tezza.userservice.model.SecurityQuestion;
import com.tezza.userservice.dto.SecurityQuestionDTO;
import com.tezza.userservice.dto.PasswordResetRequestDTO;
import com.tezza.userservice.dto.UserSecurityQuestionDTO;
import com.tezza.userservice.dto.UserSecurityQuestionValidationDTO;
import com.tezza.userservice.mapper.PasswordResetRequestMapper;
import com.tezza.userservice.mapper.UserSecurityQuestionMapper;
import com.tezza.userservice.model.PasswordResetRequest;
import com.tezza.userservice.model.User;
import com.tezza.userservice.model.UserSecurityQuestion;
import com.tezza.userservice.shared.constants.Constants;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.shared.util.PeriodValidator;
import com.tezza.userservice.specification.UserSecurityQuestionSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
@Transactional
public class UserSecurityQuestionService {
    private static final Logger log = LoggerFactory.getLogger(UserSecurityQuestionService.class);
    private static final int MAX_SECURITY_QUESTION_ATTEMPTS = 2;

    private final UserDao userDao;
    private final PasswordResetRequestDao passwordResetRequestDao;
    private final SecurityQuestionDao securityQuestionDao;
    private final UserSecurityQuestionDao userSecurityQuestionDao;
    private final UserSecurityQuestionMapper userSecurityQuestionMapper;
    private final PasswordResetRequestMapper passwordResetRequestMapper;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserSecurityQuestionService(UserDao userDao,
                                       PasswordResetRequestDao passwordResetRequestDao,
                                       SecurityQuestionDao securityQuestionDao,
                                       UserSecurityQuestionDao userSecurityQuestionDao,
                                       UserSecurityQuestionMapper userSecurityQuestionMapper,
                                       PasswordResetRequestMapper passwordResetRequestMapper,
                                       BCryptPasswordEncoder passwordEncoder) {
        this.userDao = userDao;
        this.passwordResetRequestDao = passwordResetRequestDao;
        this.securityQuestionDao = securityQuestionDao;
        this.userSecurityQuestionDao = userSecurityQuestionDao;
        this.userSecurityQuestionMapper = userSecurityQuestionMapper;
        this.passwordResetRequestMapper = passwordResetRequestMapper;
        this.passwordEncoder = passwordEncoder;
    }

    public List<UserSecurityQuestionDTO> save(List<UserSecurityQuestionDTO> userSecurityQuestionDTOs, Long userId) {
        if (userSecurityQuestionDTOs == null || userSecurityQuestionDTOs.isEmpty()) {
            throw new BadRequestException("User security questions are required.");
        }
        if (userSecurityQuestionDTOs.size() < 2) {
            throw new BadRequestException("At least 2 security questions must be answered.");
        }

        User user = userDao.findById(userId)
                .orElseThrow(() -> new BadRequestException("User not found with id " + userId));

        Set<Long> questionIds = new HashSet<>();
        List<UserSecurityQuestion> entities = new ArrayList<>();

        for (UserSecurityQuestionDTO userSecurityQuestionDTO : userSecurityQuestionDTOs) {
            validateForCreate(userSecurityQuestionDTO);

            Long securityQuestionId = userSecurityQuestionDTO.getSecurityQuestion().getId();
            if (!questionIds.add(securityQuestionId)) {
                throw new BadRequestException("Duplicate security question in request: " + securityQuestionId);
            }

            SecurityQuestion securityQuestion = securityQuestionDao.findById(securityQuestionId)
                    .orElseThrow(() -> new BadRequestException("Security question not found with id " + securityQuestionId));

            if (!Constants.ACTIVE.equalsIgnoreCase(securityQuestion.getStatus())) {
                throw new BadRequestException("Security question is not active: " + securityQuestionId);
            }

            if (StringUtils.hasText(securityQuestion.getUserType()) && StringUtils.hasText(user.getUserType())
                    && !securityQuestion.getUserType().equalsIgnoreCase(user.getUserType())) {
                throw new BadRequestException("Security question user type does not match the selected user.");
            }

            if (userSecurityQuestionDao.existsByUserIdAndSecurityQuestionId(userId, securityQuestionId)) {
                throw new BadRequestException("Security question already assigned to the user.");
            }

            UserSecurityQuestion userSecurityQuestion = userSecurityQuestionMapper.toEntity(userSecurityQuestionDTO);
            userSecurityQuestion.setUser(user);
            userSecurityQuestion.setSecurityQuestion(securityQuestion);
            userSecurityQuestion.setStatus(Constants.ACTIVE);
            userSecurityQuestion.setAnswerHash(passwordEncoder.encode(normalizeAnswer(userSecurityQuestionDTO.getAnswer())));
            entities.add(userSecurityQuestion);
        }

        return userSecurityQuestionMapper.toDto(userSecurityQuestionDao.saveAll(entities));
    }

    public UserSecurityQuestionDTO update(UserSecurityQuestionDTO userSecurityQuestionDTO) {
        if (userSecurityQuestionDTO.getId() == null) {
            throw new BadRequestException("User security question id is required.");
        }

        validate(userSecurityQuestionDTO);

        UserSecurityQuestion existing = userSecurityQuestionDao.findById(userSecurityQuestionDTO.getId())
                .orElseThrow(() -> new BadRequestException("User security question not found with id " + userSecurityQuestionDTO.getId()));

        Long userId = userSecurityQuestionDTO.getUser().getId();
        Long securityQuestionId = userSecurityQuestionDTO.getSecurityQuestion().getId();
        if ((!existing.getUser().getId().equals(userId) || !existing.getSecurityQuestion().getId().equals(securityQuestionId))
                && userSecurityQuestionDao.existsByUserIdAndSecurityQuestionId(userId, securityQuestionId)) {
            throw new BadRequestException("Security question already assigned to the user.");
        }

        UserSecurityQuestion userSecurityQuestion = userSecurityQuestionMapper.toEntity(userSecurityQuestionDTO);
        userSecurityQuestion = userSecurityQuestionDao.save(userSecurityQuestion);

        return userSecurityQuestionMapper.toDto(userSecurityQuestion);
    }

    @Transactional(readOnly = true)
    public Page<UserSecurityQuestionDTO> findByCriteria(UserSecurityQuestionCriteria criteria, Pageable pageable) {
        Specification<UserSecurityQuestion> specification = UserSecurityQuestionSpecification.byCriteria(criteria);
        return userSecurityQuestionDao.findAll(specification, pageable)
                .map(userSecurityQuestionMapper::toDto);
    }

    @Transactional(readOnly = true)
    public long countByCriteria(UserSecurityQuestionCriteria criteria) {
        Specification<UserSecurityQuestion> specification = UserSecurityQuestionSpecification.byCriteria(criteria);
        return userSecurityQuestionDao.count(specification);
    }

    @Transactional(readOnly = true)
    public UserSecurityQuestionDTO findOne(Long id) {
        return userSecurityQuestionDao.findById(id)
                .map(userSecurityQuestionMapper::toDto)
                .orElseThrow(() -> new BadRequestException("User security question not found with id " + id));
    }

    @Transactional(readOnly = true)
    public List<SecurityQuestionDTO> findForPasswordReset(String username) {
        if (!StringUtils.hasText(username)) {
            throw new BadRequestException("Username is required.");
        }

        User user = userDao.findByUsername(username)
                .orElseThrow(() -> new BadRequestException("Invalid request, please try again."));

        PasswordResetRequest passwordResetRequest = passwordResetRequestDao.findTopByUserIdOrderByCreatedAtDesc(user.getId())
                .orElseThrow(() -> new BadRequestException("Password reset request not found."));

        if (!Constants.OTP_VERIFIED.equals(passwordResetRequest.getStatus()) || !Boolean.TRUE.equals(passwordResetRequest.getOtpVerified())) {
            throw new BadRequestException("Password reset request is not ready for security questions.");
        }

        if (PeriodValidator.olderThanOneHour(passwordResetRequest.getCreatedAt())) {
            throw new BadRequestException("Password reset request has expired.");
        }

        return userSecurityQuestionDao.findByUserIdAndStatus(user.getId(), Constants.ACTIVE).stream()
                .map(userSecurityQuestion -> {
                    SecurityQuestionDTO dto = new SecurityQuestionDTO();
                    dto.setId(userSecurityQuestion.getId());
                    dto.setQuestion(userSecurityQuestion.getSecurityQuestion().getQuestion());
                    return dto;
                })
                .toList();
    }

    @Transactional(noRollbackFor = BadRequestException.class)
    public PasswordResetRequestDTO validateForPasswordReset(String username, List<UserSecurityQuestionValidationDTO> request) {
        if (!StringUtils.hasText(username)) {
            throw new BadRequestException("Username is required.");
        }

        if (request == null || request.isEmpty()) {
            throw new BadRequestException("Security question answers are required.");
        }

        if (request.size() < 2) {
            throw new BadRequestException("At least 2 security questions must be answered.");
        }

        User user = userDao.findByUsername(username)
                .orElseThrow(() -> new BadRequestException("Invalid request, please try again."));

        if (Constants.BLOCKED.equals(user.getStatus())) {
            throw new BadRequestException("User account is blocked.");
        }

        PasswordResetRequest passwordResetRequest = passwordResetRequestDao.findTopByUserIdOrderByCreatedAtDesc(user.getId())
                .orElseThrow(() -> new BadRequestException("Password reset request not found."));

        if (!Constants.OTP_VERIFIED.equals(passwordResetRequest.getStatus()) || !Boolean.TRUE.equals(passwordResetRequest.getOtpVerified())) {
            throw new BadRequestException("Password reset request is not ready for security questions.");
        }

        if (PeriodValidator.olderThanOneHour(passwordResetRequest.getCreatedAt())) {
            throw new BadRequestException("Password reset request has expired.");
        }

        List<UserSecurityQuestion> configuredQuestions = userSecurityQuestionDao.findByUserIdAndStatus(user.getId(), Constants.ACTIVE);
        if (configuredQuestions.isEmpty()) {
            throw new BadRequestException("No configured security questions found.");
        }

        Map<Long, UserSecurityQuestion> configuredById = new HashMap<>();
        for (UserSecurityQuestion configuredQuestion : configuredQuestions) {
            configuredById.put(configuredQuestion.getId(), configuredQuestion);
        }

        Set<Long> submittedIds = new HashSet<>();
        for (UserSecurityQuestionValidationDTO item : request) {
            if (item.getId() == null) {
                throw new BadRequestException("User security question id is required.");
            }

            if (!submittedIds.add(item.getId())) {
                throw new BadRequestException("Duplicate user security question submitted: " + item.getId());
            }

            UserSecurityQuestion configuredQuestion = configuredById.get(item.getId());
            if (configuredQuestion == null) {
                handleFailedSecurityQuestionAttempt(user);
            }

            if (StringUtils.hasText(item.getQuestion())
                    && !item.getQuestion().equals(configuredQuestion.getSecurityQuestion().getQuestion())) {
                handleFailedSecurityQuestionAttempt(user);
            }

            String normalizedAnswer = normalizeAnswer(item.getAnswer());
            if (!StringUtils.hasText(normalizedAnswer)) {
                handleFailedSecurityQuestionAttempt(user);
            }

            if (!passwordEncoder.matches(normalizedAnswer, configuredQuestion.getAnswerHash())) {
                handleFailedSecurityQuestionAttempt(user);
            }
        }

        user.setSecurityQuestionAttempts(0);
        userDao.save(user);

        passwordResetRequest.setSecurityQuestionsVerified(Boolean.TRUE);
        passwordResetRequest.setStatus(Constants.QUESTIONS_VERIFIED);
        passwordResetRequest = passwordResetRequestDao.save(passwordResetRequest);

        return passwordResetRequestMapper.toDto(passwordResetRequest);
    }

    private void handleFailedSecurityQuestionAttempt(User user) {
        int attempts = user.getSecurityQuestionAttempts() == null ? 0 : user.getSecurityQuestionAttempts();
        attempts++;
        user.setSecurityQuestionAttempts(attempts);

        if (attempts >= MAX_SECURITY_QUESTION_ATTEMPTS) {
            user.setStatus(Constants.BLOCKED);
        }

        userDao.save(user);

        if (Constants.BLOCKED.equals(user.getStatus())) {
            throw new BadRequestException("User account has been blocked due to too many failed security question attempts.");
        }

        throw new BadRequestException("Security question validation failed.");
    }

    public void delete(Long id) {
        userSecurityQuestionDao.deleteById(id);
    }

    private void validate(UserSecurityQuestionDTO userSecurityQuestionDTO) {
        if (userSecurityQuestionDTO == null) {
            log.error("UserSecurityQuestionDTO is null");
            throw new BadRequestException("User security question details are required.");
        }

        if (userSecurityQuestionDTO.getUser() == null || userSecurityQuestionDTO.getUser().getId() == null) {
            throw new BadRequestException("User is required.");
        }

        if (userSecurityQuestionDTO.getSecurityQuestion() == null || userSecurityQuestionDTO.getSecurityQuestion().getId() == null) {
            throw new BadRequestException("Security question is required.");
        }

        if (!StringUtils.hasText(userSecurityQuestionDTO.getAnswerHash())) {
            throw new BadRequestException("Answer hash is required.");
        }

        if (!StringUtils.hasText(userSecurityQuestionDTO.getStatus())) {
            throw new BadRequestException("Status is required.");
        }

        User user = userDao.findById(userSecurityQuestionDTO.getUser().getId())
                .orElseThrow(() -> new BadRequestException("User not found with id " + userSecurityQuestionDTO.getUser().getId()));

        securityQuestionDao.findById(userSecurityQuestionDTO.getSecurityQuestion().getId())
                .orElseThrow(() -> new BadRequestException("Security question not found with id " + userSecurityQuestionDTO.getSecurityQuestion().getId()));

        String questionUserType = userSecurityQuestionDTO.getSecurityQuestion().getUserType();
        if (StringUtils.hasText(questionUserType) && StringUtils.hasText(user.getUserType())
                && !questionUserType.equalsIgnoreCase(user.getUserType())) {
            throw new BadRequestException("Security question user type does not match the selected user.");
        }
    }

    private void validateForCreate(UserSecurityQuestionDTO userSecurityQuestionDTO) {
        if (userSecurityQuestionDTO == null) {
            throw new BadRequestException("User security question details are required.");
        }

        if (userSecurityQuestionDTO.getSecurityQuestion() == null || userSecurityQuestionDTO.getSecurityQuestion().getId() == null) {
            throw new BadRequestException("Security question is required.");
        }

        if (!StringUtils.hasText(userSecurityQuestionDTO.getAnswer())) {
            throw new BadRequestException("Answer is required.");
        }

        if (!StringUtils.hasText(normalizeAnswer(userSecurityQuestionDTO.getAnswer()))) {
            throw new BadRequestException("Answer cannot be blank.");
        }
    }

    private String normalizeAnswer(String answer) {
        if (answer == null) {
            return "";
        }

        return answer.trim().toLowerCase();
    }
}
