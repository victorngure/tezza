package com.tezza.userservice.service;

import com.tezza.userservice.criteria.UserCriteria;
import com.tezza.userservice.dao.UserDao;
import com.mwananchigo.userservice.dto.*;
import com.tezza.userservice.dto.*;
import com.tezza.userservice.events.ScoreCardNotification;
import com.tezza.userservice.mapper.UserMapper;
import com.tezza.userservice.model.Role;
import com.tezza.userservice.model.User;
import com.tezza.userservice.security.JwtUtil;
import com.tezza.userservice.shared.constants.Constants;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.mwananchigo.userservice.shared.util.*;
import com.tezza.userservice.shared.util.*;
import com.tezza.userservice.specification.UserSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Objects;

@Service
public class UserService {
    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    private final Queue smsQueue;
    private final UserDao userDao;
    private final JwtUtil jwtUtil;
    private final RoleService roleService;
    private final UserMapper userMapper;
    private final RabbitTemplate rabbitTemplate;
    private final ScoreCardService scoreCardService;
    private final CollateralService collateralService;
    private final OnboardingService onboardingService;
    private final LoanHistoryService loanHistoryService;
    private final BCryptPasswordEncoder passwordEncoder;
    private final CollateralRequestService  collateralRequestService;
    private final LoanHistoryRequestService loanHistoryRequestService;
    private final TelegramAlertService telegramAlertService;

    public UserService(Queue smsQueue,
                       UserDao userDao,
                       JwtUtil jwtUtil,
                       RoleService roleService,
                       UserMapper userMapper,
                       RabbitTemplate rabbitTemplate,
                       ScoreCardService scoreCardService,
                       CollateralService collateralService,
                       OnboardingService onboardingService,
                       LoanHistoryService loanHistoryService,
                       BCryptPasswordEncoder passwordEncoder,
                       CollateralRequestService collateralRequestService,
                       LoanHistoryRequestService loanHistoryRequestService,
                       TelegramAlertService telegramAlertService) {
        this.smsQueue = smsQueue;
        this.jwtUtil = jwtUtil;
        this.userDao = userDao;
        this.roleService = roleService;
        this.userMapper = userMapper;
        this.rabbitTemplate = rabbitTemplate;
        this.scoreCardService = scoreCardService;
        this.passwordEncoder = passwordEncoder;
        this.collateralService = collateralService;
        this.onboardingService = onboardingService;
        this.loanHistoryService = loanHistoryService;
        this.collateralRequestService = collateralRequestService;
        this.loanHistoryRequestService = loanHistoryRequestService;
        this.telegramAlertService = telegramAlertService;
    }

    public UserDTO createAdmin(UserDTO userDTO) {
        EmailValidator.ValidationResult emailResult = EmailValidator.validateEmail(userDTO.getEmail());
        PhoneNumberValidator.ValidationResult phoneNumberResult = PhoneNumberValidator.validatePhoneNumber(userDTO.getPhoneNumber());

        if (userDao.existsByUsernameOrEmailOrNationalIdOrPhoneNumber(
                userDTO.getUsername(),
                userDTO.getEmail(),
                userDTO.getNationalId(),
                userDTO.getPhoneNumber()
        )) {
            log.debug("User with same email, phone number or national id already exists.");
            throw new BadRequestException("User with same email, phone number or national id already exists.");
        }

        String password = PasswordGenerator.generateTemporaryCredential(Constants.ADMIN);

        String validatedPassword = PasswordValidator.isPasswordSecure(password);
        log.debug("Validated password: {}", validatedPassword);

        if (!validatedPassword.equals(Constants.SUCCESS)) {
            throw new BadRequestException(validatedPassword);
        }

        if (!emailResult.isValid()) {
            log.debug("Invalid email: {}", userDTO.getEmail());
            throw new BadRequestException("Invalid email: " + userDTO.getEmail());
        }

        if (!phoneNumberResult.isValid()) {
            log.debug("Invalid phone number: {}", userDTO.getPhoneNumber());
            throw new BadRequestException("Invalid phone number: " + userDTO.getPhoneNumber());
        }

        userDTO.setCanApplyLoan(Boolean.FALSE);
        userDTO.setUsername(userDTO.getEmail());
        userDTO.setUserType(Constants.ADMIN);
        userDTO.setStatus(Constants.PENDING_VERIFICATION);
        userDTO.setResetPassword(Boolean.TRUE);
        userDTO.setTotpEnabled(Boolean.FALSE);
        userDTO.setPasswordAttempts(0);
        userDTO.setSecurityQuestionAttempts(0);
        userDTO.setPassword(passwordEncoder.encode(password));
        userDTO.setUserId(CodeGenerator.generateCode(userDao, Constants.USERCODE + "-" + Constants.ADMIN_USER_CODE + "-"));

        UserDTO savedUser = save(userDTO);
        telegramAlertService.publishAdminCreated(savedUser);
        sendNewAccountSMS(FirstWordExtractor.getFirstWord(userDTO.getFullNames()),
                userDTO.getUsername(),
                password,
                userDTO.getPhoneNumber());

        return savedUser;
    }

    public UserDTO createCustomer(UserDTO userDTO) {
        PhoneNumberValidator.ValidationResult phoneNumberResult = PhoneNumberValidator.validatePhoneNumber(userDTO.getPhoneNumber());

        if (userDao.existsByPhoneNumberOrNationalId(
                userDTO.getPhoneNumber(),
                userDTO.getNationalId())) {
            log.debug("User with same phone number or national id already exists.");
            throw new BadRequestException("User with same email, phone number or national id already exists.");
        }

        OnboardingDTO onboardingDto = onboardingService.verify(userDTO);

        PINValidator.ValidationResult pinResult = PINValidator.validatePin(userDTO.getPassword());

        if (!pinResult.isValid()) {
            log.debug("Invalid PIN");
            throw new BadRequestException("Invalid PIN");
        }

        if (!phoneNumberResult.isValid()) {
            log.debug("Invalid phone number: {}", userDTO.getPhoneNumber());
            throw new BadRequestException("Invalid phone number: " + userDTO.getPhoneNumber());
        }

        userDTO.setCanApplyLoan(Boolean.FALSE);
        userDTO.setExternalUserId(onboardingDto.getExternalUserId());
        userDTO.setFullNames(onboardingDto.getFullNames());
        userDTO.setNationalId(onboardingDto.getNationalId());
        userDTO.setPhoneNumber(onboardingDto.getPhoneNumber());
        userDTO.setUsername(onboardingDto.getPhoneNumber());
        userDTO.setExternalStatus(onboardingDto.getExternalStatus());
        userDTO.setUserType(Constants.CUSTOMER);
        userDTO.setPasswordAttempts(0);
        userDTO.setSecurityQuestionAttempts(0);
        userDTO.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        userDTO.setUserId(CodeGenerator.generateCode(userDao, Constants.USERCODE + "-" + Constants.CUSTOMER_USER_CODE + "-"));
        userDTO.setResetPassword(false);
        userDTO.setBranch(onboardingDto.getBranch());

        RoleDTO roleDTO = roleService.findByName(Constants.DEFAULT_CUSTOMER_ROLE);
        userDTO.setRole(roleDTO);

        userDTO = save(userDTO);
        postSaveCustomerTasks(userDTO);

        return userDTO;
    }

    public void postSaveCustomerTasks(UserDTO userDTO) {
        log.info("Performing post-save tasks for customer with userId: {}", userDTO.getUserId());

        if(userDTO.getStatus().equals(Constants.ACTIVE)) {
            log.info("Customer is active, creating collateral record for userId: {}", userDTO.getUserId());

            CollateralRequestDTO collateralRequestDTO = new CollateralRequestDTO();
            collateralRequestDTO.setNationalId(userDTO.getNationalId());
            collateralRequestService.save(collateralRequestDTO);

            LoanHistoryRequestDTO loanHistoryRequestDTO = new LoanHistoryRequestDTO();
            loanHistoryRequestDTO.setNationalId(userDTO.getNationalId());
            loanHistoryRequestService.save(loanHistoryRequestDTO);
        }
    }

    public UserDTO save(UserDTO userDTO) {
        User user = userMapper.toEntity(userDTO);
        user = userDao.save(user);
        return userMapper.toDto(user);
    }

    public UserDTO update(UserDTO userDTO, Long userId) {
        User existingUser = resolveUserForUpdate(userDTO);

        userDTO = preUpdate(existingUser, userId, userDTO);

        if (userDTO.getFullNames() != null) {
            existingUser.setFullNames(userDTO.getFullNames());
        }
        if (userDTO.getEmail() != null) {
            existingUser.setEmail(userDTO.getEmail());
        }
        if (userDTO.getStatus() != null) {
            existingUser.setStatus(userDTO.getStatus());
        }

        if(userDTO.getCanApplyLoan() != null) {
            existingUser.setCanApplyLoan(userDTO.getCanApplyLoan());
        }

        if(userDTO.getPassword() != null) {
            existingUser.setPassword(userDTO.getPassword());
        }

        if(userDTO.getResetPassword() != null) {
            existingUser.setResetPassword(userDTO.getResetPassword());
        }

        if(userDTO.getSecurityQuestionAttempts() != null) {
            existingUser.setSecurityQuestionAttempts(userDTO.getSecurityQuestionAttempts());
        }

        if(userDTO.getRole() != null) {
            Role role = new Role();
            role.setId(userDTO.getRole().getId());

            existingUser.setRole(role);
        }

        User updatedUser = userDao.save(existingUser);
        return userMapper.toDto(updatedUser);
    }

    public UserDTO updateDetails(Long id, UserDTO updateRequest, Long actorUserId) {
        User existingUser = userDao.findById(id)
                .orElseThrow(() -> new BadRequestException("User with id does not exist: " + id));

        UserDTO userDTO = new UserDTO();
        userDTO.setId(existingUser.getId());
        userDTO.setUsername(existingUser.getUsername());
        userDTO.setFullNames(updateRequest.getFullNames());

        if(updateRequest.getRole() != null && updateRequest.getRole().getId() != null
            && roleService.existsById(updateRequest.getRole().getId()) && !existingUser.getUserType().equals(Constants.CUSTOMER)) {
            userDTO.setRole(updateRequest.getRole());
        }

        return update(userDTO, actorUserId);
    }

    public UserDTO unblockUser(Long id, Long actorUserId) {
        User existingUser = userDao.findById(id)
                .orElseThrow(() -> new BadRequestException("User with id does not exist: " + id));

        User actor = userDao.findById(actorUserId)
                .orElseThrow(() -> new BadRequestException("User with userId does not exist: " + actorUserId));

        if (!Constants.ADMIN.equals(actor.getUserType())) {
            throw new BadRequestException("Only admin users can unblock users.");
        }

        if (!Constants.BLOCKED.equals(existingUser.getStatus())) {
            throw new BadRequestException("Only blocked users can be unblocked.");
        }

        String temporaryPassword = PasswordGenerator.generateTemporaryCredential(existingUser.getUserType());

        UserDTO userDTO = new UserDTO();
        userDTO.setId(existingUser.getId());
        userDTO.setUsername(existingUser.getUsername());
        userDTO.setStatus(Constants.ACTIVE);
        userDTO.setResetPassword(Boolean.TRUE);
        userDTO.setSecurityQuestionAttempts(0);
        userDTO.setPassword(passwordEncoder.encode(temporaryPassword));

        UserDTO updatedUser = update(userDTO, actorUserId);

        sendUnblockingSms(
                FirstWordExtractor.getFirstWord(existingUser.getFullNames()),
                temporaryPassword,
                existingUser.getPhoneNumber()
        );

        return updatedUser;
    }

    public UserDTO updateCanApplyLoan(Long id, Boolean canApplyLoan, Long actorUserId) {
        if (canApplyLoan == null) {
            throw new BadRequestException("canApplyLoan is required.");
        }

        User existingUser = userDao.findById(id)
                .orElseThrow(() -> new BadRequestException("User with id does not exist: " + id));

        if (Boolean.TRUE.equals(canApplyLoan) && Constants.ADMIN.equals(existingUser.getUserType())) {
            log.error("Cannot set canApplyLoan=true for ADMIN. userId={}", existingUser.getUserId());
            throw new BadRequestException("Cannot enable loan application for admin user.");
        }

        if (Boolean.TRUE.equals(canApplyLoan)) {
            ScoreCardDTO scoreCardDTO = scoreCardService.findByCustomerId(existingUser.getId());

            if (scoreCardDTO == null
                    || scoreCardDTO.getLimitAmount() == null
                    || scoreCardDTO.getLimitAmount().compareTo(BigDecimal.ZERO) <= 0) {
                log.error("User has no scorecard; cannot enable loan application. userId={}", existingUser.getUserId());
                throw new BadRequestException("User does not have a score card, cannot enable loan application.");
            }
        }

        UserDTO userDTO = new UserDTO();
        userDTO.setId(existingUser.getId());
        userDTO.setUsername(existingUser.getUsername());
        userDTO.setCanApplyLoan(canApplyLoan);

        return update(userDTO, actorUserId);
    }

    public UserDTO updateActivationStatus(Long id, String status, Long actorUserId) {
        if (status == null || (!status.equals(Constants.ACTIVE) && !status.equals(Constants.INACTIVE))) {
            log.error("Invalid status value: {}", status);
            throw new BadRequestException("Status must be either 'ACTIVE' or 'INACTIVE'.");
        }

        User existingUser = userDao.findById(id)
                .orElseThrow(() -> new BadRequestException("User with id does not exist: " + id));

        UserDTO userDTO = new UserDTO();
        userDTO.setId(existingUser.getId());
        userDTO.setUsername(existingUser.getUsername());
        userDTO.setStatus(status);

        return update(userDTO, actorUserId);
    }

    public UserDTO deactivateUser(Long userId) {
        User existingUser = userDao.findById(userId)
                .orElseThrow(() -> new BadRequestException("User with id does not exist: " + userId));

        if (Constants.DEACTIVATED.equals(existingUser.getStatus())) {
            throw new BadRequestException("User is already deactivated.");
        }

        existingUser.setStatus(Constants.DEACTIVATED);
        existingUser.setCanApplyLoan(Boolean.FALSE);
        existingUser.setFcmToken(null);
        existingUser.setTokenVersion((existingUser.getTokenVersion() == null ? 0 : existingUser.getTokenVersion()) + 1);

        User updatedUser = userDao.save(existingUser);
        return userMapper.toDto(updatedUser);
    }

    public UserDTO updatePassword(Long id, String password, Long actorUserId) {
        if (password == null) {
            throw new BadRequestException("password is required.");
        }

        if(!Objects.equals(id, actorUserId)) {
            log.error("User with userId {} attempted to update password for another user with id {}.", actorUserId, id);
            throw new BadRequestException("You are not authorized to perform this operation.");
        }

        User existingUser = userDao.findById(id)
                .orElseThrow(() -> new BadRequestException("User with id does not exist: " + id));

        if(!existingUser.getResetPassword()) {
            log.error("Password update attempted for userId {} who is not flagged for password reset.", id);
            throw new BadRequestException("Password update is not allowed for this user.");
        }

        String userType = existingUser.getUserType();

        if (Constants.CUSTOMER.equals(userType)) {
            validateCustomerPin(password);
        } else if (Constants.ADMIN.equals(userType)) {
            validateAdminPassword(password);
        }

        if (passwordEncoder.matches(password, existingUser.getPassword())) {
            throw new BadRequestException("New password must be different from the current password.");
        }

        String encodedPassword = passwordEncoder.encode(password);

        UserDTO userDTO = new UserDTO();
        userDTO.setId(existingUser.getId());
        userDTO.setUsername(existingUser.getUsername());
        userDTO.setPassword(encodedPassword);
        userDTO.setResetPassword(Boolean.FALSE);

        return update(userDTO, actorUserId);
    }

    private void validateCustomerPin(String password) {
        PINValidator.ValidationResult pinResult = PINValidator.validatePin(password);
        log.debug("Validated PIN result: {}", pinResult);

        if (!pinResult.isValid()) {
            throw new BadRequestException("Invalid PIN.");
        }
    }

    private void validateAdminPassword(String password) {
        String validationResult = PasswordValidator.isPasswordSecure(password);
        log.debug("Validated password result: {}", validationResult);

        if (!Constants.SUCCESS.equals(validationResult)) {
            throw new BadRequestException(validationResult);
        }
    }

    public UserDTO preUpdate(User existingUser, Long userId, UserDTO updatedUser) {
        log.info("Verifying user update. targetUserId={}, actorUserId={}", existingUser.getId(), userId);

        User actor = userDao.findById(userId)
                .orElseThrow(() -> new BadRequestException("User with userId does not exist: " + userId));

        // Block updates for pending verification users
        if (Constants.PENDING_VERIFICATION.equals(existingUser.getStatus())) {
            log.info("Cannot update user in PENDING_VERIFICATION. userId={}", existingUser.getUserId());
            throw new BadRequestException("Cannot update user with pending verification status.");
        }

        // Customers can only update their own account
        if (Constants.CUSTOMER.equals(actor.getUserType())) {
            enforceCustomerCanOnlyUpdateSelf(existingUser, actor, userId);
        }

        return updatedUser;
    }

    private void enforceCustomerCanOnlyUpdateSelf(User existingUser, User actor, Long actorId) {
        if (!existingUser.getUsername().equals(actor.getUsername())) {
            log.info("Customer actor {} attempted to update another user. targetUsername={}, actorUsername={}",
                    actorId, existingUser.getUsername(), actor.getUsername());
            throw new BadRequestException("You are not authorized to perform this operation.");
        }
    }

    private User resolveUserForUpdate(UserDTO userDTO) {
        if (userDTO.getId() != null) {
            return userDao.findById(userDTO.getId())
                    .orElseThrow(() -> new BadRequestException("User with id does not exist: " + userDTO.getId()));
        }

        if (userDTO.getUsername() != null && !userDTO.getUsername().isBlank()) {
            return userDao.findByUsername(userDTO.getUsername())
                    .orElseThrow(() -> new BadRequestException("User with username does not exist: " + userDTO.getUsername()));
        }

        throw new BadRequestException("User id or username is required for update.");
    }

    @Transactional(readOnly = true)
    public Page<UserDTO> findByCriteria(UserCriteria criteria, Pageable pageable) {
        Specification<User> specification = UserSpecification.byCriteria(criteria);
        return userDao.findAll(specification, pageable)
                .map(userMapper::toDto);
    }

    @Transactional(readOnly = true)
    public long countByCriteria(UserCriteria criteria) {
        Specification<User> specification = UserSpecification.byCriteria(criteria);
        return userDao.count(specification);
    }

    @Transactional(readOnly = true)
    public UserDTO findOne(Long id, Long userId) {
        User user = verifySingleRead(id, userId);
        return userMapper.toDto(user);
    }

    public User verifySingleRead(Long id, Long userId) {
        log.info("Verifying user with userId: {}", userId);

        User loggedInUser = userDao.findById(userId)
                .orElseThrow(() -> new BadRequestException("User with userId does not exist: " + userId));

        User user = userDao.findById(id)
                .orElseThrow(() -> new BadRequestException("User with id does not exist: " + id));

        if(loggedInUser.getUserType().equals(Constants.CUSTOMER)) {
            if(!user.getUsername().equals(loggedInUser.getUsername())) {
                log.info("User with userId {} is trying to read another user's information.", userId);
                throw new BadRequestException("You are not authorized to perform this operation.");
            }
        }

        return user;
    }

    public void delete(Long id) {
        userDao.deleteById(id);
    }

    public UserProfileDTO getUserProfile(String nationalId, String token) {
        log.info("Get user profile with national id {}", nationalId);

        if(nationalId == null || nationalId.isEmpty()) {
            log.info("National ID is null or empty.");
            return null;
        }

        UserDTO userDTO = userDao.findByNationalId(nationalId)
                .map(userMapper::toDto)
                .orElseThrow(() -> new BadRequestException("User not found."));

        verifyGetUserProfile(userDTO, token);

        List<CollateralDTO> collateralDTOList = collateralService.getCollateralsByUserId(userDTO.getId());
        LoanHistoryDTO loanHistory = loanHistoryService.getLoanHistoryByUserIdAndStatus(userDTO.getId(), Constants.ACTIVE);

        UserProfileDTO userProfileDTO = new UserProfileDTO(userDTO, collateralDTOList, loanHistory);
        log.info("UserProfileDTO: {}", userProfileDTO);

        return userProfileDTO;
    }

    public void verifyGetUserProfile(UserDTO userDTO, String token) {
        log.info("Verifying access to user profile with national id: {}", userDTO.getNationalId());

        Long userId = jwtUtil.getUserIdFromToken(token);

        if(userId == null) {
            log.info("Could not extract user ID from token.");
            throw new BadRequestException("Invalid request, please login again.");
        }

        User loggedInUser = userDao.findById(userId)
                .orElseThrow(() -> new BadRequestException("An error occurred while processing request." ));

        if(loggedInUser.getUserType().equals(Constants.CUSTOMER)) {
            if(!userDTO.getUsername().equals(loggedInUser.getUsername())) {
                log.info("User with userId {} is trying to access another user's profile.", token);
                throw new BadRequestException("You are not authorized to perform this operation.");
            }
        }
    }

    public UserDTO findByUsername(String username) {
        return userDao.findByUsername(username)
                .map(userMapper::toDto)
                .orElseThrow(() -> new BadRequestException("User with username does not exist: " + username));
    }

    @EventListener
    public void handleSendScoreCardNotification(ScoreCardNotification event) {
        log.info("Received ScoreCardNotification event for user ID: {}", event.getUserId());

        if(event.getUserId() == null) {
            log.error("User ID is null in ScoreCardNotification event.");
            throw new BadRequestException("User ID is required for ScoreCardNotification event.");
        }

        User user = userDao.findById(event.getUserId())
                .orElseThrow(() -> new BadRequestException("User with ID does not exist: " + event.getUserId()));

        user.setCanApplyLoan(Boolean.TRUE);
        update(userMapper.toDto(user), user.getId());

        sendScoringSms(
                FirstWordExtractor.getFirstWord(user.getFullNames()),
                formatWithComma(event.getLimitAmount()),
                user.getPhoneNumber()
        );
    }

    public void sendScoringSms(String firstName, String amount, String phoneNumber) {
        log.info("Sending SMS to phone number: {}", phoneNumber);

        String message;

        if(amount == null || amount.equals("0")) {
            log.info("Score card limit amount is null or zero, sending notification to phone number: {}", phoneNumber);
            message = String.format(Constants.SCORE_CARD_SMS_FAILED,firstName);
        }

        else {
            log.info("Sending SMS to phone number: {}", phoneNumber);
            message = String.format(Constants.SCORE_CARD_SMS,firstName,amount);
        }

        SmsDTO smsDTO = new SmsDTO();

        smsDTO.setMessage(message);
        smsDTO.setPhoneNumber(phoneNumber);

        rabbitTemplate.convertAndSend(smsQueue.getName(), smsDTO);
        log.info("Sent SMS to phone number: {}", phoneNumber);
    }

    public void sendUnblockingSms(String firstName, String pin, String phoneNumber) {
        log.info("Sending SMS to phone number: {}", phoneNumber);

        String message = String.format(
                Constants.ACCOUNT_UNBLOCK_SMS,
                firstName,
                pin
        );

        SmsDTO smsDTO = new SmsDTO();

        smsDTO.setMessage(message);
        smsDTO.setPhoneNumber(phoneNumber);

        rabbitTemplate.convertAndSend(smsQueue.getName(), smsDTO);
        log.info("Sent SMS to phone number: {}", phoneNumber);
    }

    public static String formatWithComma(BigDecimal value) {
        if(value == null) {
            return "0";
        }

        long number = value.longValue();
        DecimalFormat formatter = new DecimalFormat("#,###");
        return formatter.format(number);
    }

    public void sendNewAccountSMS(String firstName, String username, String password, String phoneNumber) {
        log.info("Sending SMS to phone number: {}", phoneNumber);

        String message = String.format(Constants.ADMIN_ACCOUNT_CREATED_SMS, firstName, username, password);

        SmsDTO smsDTO = new SmsDTO();

        smsDTO.setMessage(message);
        smsDTO.setPhoneNumber(phoneNumber);

        rabbitTemplate.convertAndSend(smsQueue.getName(), smsDTO);
        log.info("Sent SMS to phone number: {}", phoneNumber);
    }
}
