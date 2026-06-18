package com.tezza.userservice.service;

import com.tezza.userservice.dao.CollateralDao;
import com.tezza.userservice.dao.PasswordResetRequestDao;
import com.tezza.userservice.dao.UserDao;
import com.tezza.userservice.dao.UserSecurityQuestionDao;
import com.mwananchigo.userservice.dto.*;
import com.tezza.userservice.dto.*;
import com.tezza.userservice.mapper.CollateralMapper;
import com.tezza.userservice.mapper.PasswordResetRequestMapper;
import com.tezza.userservice.mapper.UserMapper;
import com.tezza.userservice.model.Collateral;
import com.tezza.userservice.model.PasswordResetRequest;
import com.tezza.userservice.model.User;
import com.tezza.userservice.security.JwtUtil;
import com.tezza.userservice.shared.constants.Constants;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.shared.exceptions.UnauthorizedException;
import com.tezza.userservice.shared.util.EmailValidator;
import com.tezza.userservice.shared.util.FirstWordExtractor;
import com.tezza.userservice.shared.util.PasswordGenerator;
import com.tezza.userservice.shared.util.PhoneNumberValidator;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import java.util.Date;


@Service
public class AuthService {
    private static final Logger log = LoggerFactory.getLogger(AuthService.class);

    private final Queue smsQueue;
    private final UserDao userDao;
    private final PasswordResetRequestDao passwordResetRequestDao;
    private final JwtUtil jwtUtil;
    private final UserMapper userMapper;
    private final OtpService otpService;
    private final CollateralDao collateralDao;
    private final RabbitTemplate rabbitTemplate;
    private final CollateralMapper collateralMapper;
    private final LoanHistoryService loanHistoryService;
    private final BCryptPasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final CollateralRequestService  collateralRequestService;
    private final LoanHistoryRequestService loanHistoryRequestService;
    private final PasswordResetRequestMapper passwordResetRequestMapper;
    private final TelegramAlertService telegramAlertService;
    private final TokenRevocationService tokenRevocationService;
    private final UserSecurityQuestionDao userSecurityQuestionDao;
    private final TotpService totpService;

    private static final int MAX_PASSWORD_ATTEMPTS = 3;
    private static final int MAX_TOTP_ATTEMPTS = 3;
    private static final int TOTP_LOCK_MINUTES = 5;

    public AuthService(
            Queue smsQueue,
            UserDao userDao,
            PasswordResetRequestDao passwordResetRequestDao,
            JwtUtil jwtUtil,
            UserMapper userMapper,
            OtpService otpService,
            CollateralDao collateralDao,
            RabbitTemplate rabbitTemplate,
            CollateralMapper collateralMapper,
            LoanHistoryService loanHistoryService,
            BCryptPasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            CollateralRequestService collateralRequestService,
            LoanHistoryRequestService loanHistoryRequestService,
            PasswordResetRequestMapper passwordResetRequestMapper,
            TelegramAlertService telegramAlertService,
            TokenRevocationService tokenRevocationService,
            UserSecurityQuestionDao userSecurityQuestionDao,
            TotpService totpService
                       ) {
        this.smsQueue = smsQueue;
        this.userDao = userDao;
        this.passwordResetRequestDao = passwordResetRequestDao;
        this.jwtUtil = jwtUtil;
        this.userMapper = userMapper;
        this.otpService = otpService;
        this.collateralDao = collateralDao;
        this.rabbitTemplate = rabbitTemplate;
        this.collateralMapper = collateralMapper;
        this.loanHistoryService = loanHistoryService;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.collateralRequestService = collateralRequestService;
        this.loanHistoryRequestService = loanHistoryRequestService;
        this.passwordResetRequestMapper = passwordResetRequestMapper;
        this.telegramAlertService = telegramAlertService;
        this.tokenRevocationService = tokenRevocationService;
        this.userSecurityQuestionDao = userSecurityQuestionDao;
        this.totpService = totpService;
    }

    public ResponseEntity<?> authenticate(AuthRequestDTO authRequestDTO) {
        return authenticateByUserType(authRequestDTO, Constants.CUSTOMER);
    }

    public ResponseEntity<?> authenticateAdmin(AuthRequestDTO authRequestDTO) {
        return authenticateByUserType(authRequestDTO, Constants.ADMIN);
    }

    private ResponseEntity<?> authenticateByUserType(AuthRequestDTO authRequestDTO, String expectedUserType) {
        String username = authRequestDTO.getUsername();
        log.debug("REST request to authenticate User : {}", username);

        validateUsernameForAuth(username, expectedUserType);

        try {
            User user = authenticateAndLoadUser(username, authRequestDTO.getPassword());
            validateUserForAuthenticationMethod(user, expectedUserType);
            resetPasswordAttemptsIfNeeded(user);

            if (shouldRequireTotpChallenge(user, expectedUserType)) {
                validateTotpEligibleUser(user);
                ensureTotpNotLocked(user);
                return buildTotpRequiredResponse(user, jwtUtil.generateTotpChallengeToken(user));
            }

            String jwt = issueAccessToken(user);
            return postAuthentication(jwt, user);
        } catch (AuthenticationException ex) {
            handleFailedLogin(username);
            throw new BadRequestException("Invalid username or password");
        }
    }

    private void validateUsernameForAuth(String username, String expectedUserType) {
        if (Constants.CUSTOMER.equals(expectedUserType)) {
            PhoneNumberValidator.ValidationResult phoneNumberResult = PhoneNumberValidator.validatePhoneNumber(username);
            if (!phoneNumberResult.isValid()) {
                throw new BadRequestException("Invalid username: " + username);
            }
            return;
        }

        if (Constants.ADMIN.equals(expectedUserType)) {
            EmailValidator.ValidationResult emailResult = EmailValidator.validateEmail(username);
            if (!emailResult.isValid()) {
                throw new BadRequestException("Invalid username: " + username);
            }
            return;
        }

        throw new BadRequestException("Invalid authentication method.");
    }

    private User authenticateAndLoadUser(String username, String password) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password));

        log.debug("Authentication status : {}", authentication.isAuthenticated());

        SecurityContextHolder.getContext().setAuthentication(authentication);

        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        return userDao.findById(userDetails.getId())
                .orElseThrow(() -> new BadRequestException("User Not Found"));
    }

    private void validateUserForAuthenticationMethod(User user, String expectedUserType) {
        if (Constants.DEACTIVATED.equals(user.getStatus())) {
            throw new BadRequestException("User not found");
        }

        if (!expectedUserType.equals(user.getUserType())) {
            throw new BadRequestException("Invalid authentication method.");
        }
    }

    private boolean shouldRequireTotpChallenge(User user, String expectedUserType) {
        return Constants.ACTIVE.equals(user.getStatus())
                && Boolean.TRUE.equals(user.getTotpEnabled())
                && !Boolean.TRUE.equals(user.getResetPassword());
    }

    private String issueAccessToken(User user) {
        bumpTokenVersion(user);

        if (Boolean.TRUE.equals(user.getResetPassword())) {
            return jwtUtil.generateRestrictedToken(user);
        }

        return jwtUtil.generateToken(user);
    }

    public ResponseEntity<?> postAuthentication(String jwt, User user) {
        log.debug("Post authentication with jwt for user: {}", user.getUsername());

        if(user.getStatus() == null) {
            log.debug("User status is null: {}", user.getUsername());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid user status. Please contact support.");
        }

        if (Constants.DEACTIVATED.equals(user.getStatus())) {
            throw new BadRequestException("User not found");
        }

        if (user.getStatus().equals(Constants.ACTIVE)) {
            log.debug("User is active: {}", user.getUsername());

            CompletableFuture.runAsync(() -> {
                updateLastLoginDate(user);
            });

            AuthResponseDTO response = new AuthResponseDTO();

            response.setId(user.getId());
            response.setStatus(user.getStatus());
            response.setToken(jwt);
            response.setUsername(user.getUsername());
            response.setFullNames(user.getFullNames());
            response.setUserId(user.getUserId());
            response.setLastLoginDate(user.getLastLoginDate());
            response.setUserType(user.getUserType());
            response.setPhoneNumber(user.getPhoneNumber());
            response.setResetPassword(user.getResetPassword());
            response.setSetSecurityQuestions(hasSetSecurityQuestions(user));
            response.setTotpEnabled(user.getTotpEnabled());
            response.setTotpRequired(Boolean.FALSE);

            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        if(user.getStatus().equals(Constants.PENDING_VERIFICATION)) {
            log.info("User status is PENDING VERIFICATION");
            AuthResponseDTO response = new AuthResponseDTO();

            response.setStatus(Constants.PENDING_VERIFICATION);
            response.setUsername(user.getUsername());
            response.setFullNames(user.getFullNames());
            response.setUserId(user.getUserId());
            response.setUserType(user.getUserType());
            response.setPhoneNumber(user.getPhoneNumber());
            response.setSetSecurityQuestions(hasSetSecurityQuestions(user));
            response.setTotpEnabled(user.getTotpEnabled());
            response.setTotpRequired(Boolean.FALSE);

            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        if(user.getStatus().equals(Constants.BLOCKED)) {
            log.info("Status is BLOCKED for user: {}", user.getUsername());
            throw new UnauthorizedException("Account is blocked. Please contact support.");
        }
        else {
            log.debug("User is not active or has been deactivated: {} : {}", user.getUsername(), user.getStatus());

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("User is not active or has been deactivated");
        }
    }

    private ResponseEntity<?> buildTotpRequiredResponse(User user, String challengeToken) {
        AuthResponseDTO response = new AuthResponseDTO();
        response.setId(user.getId());
        response.setStatus(Constants.TOTP_REQUIRED);
        response.setToken(challengeToken);
        response.setUsername(user.getUsername());
        response.setFullNames(user.getFullNames());
        response.setUserId(user.getUserId());
        response.setUserType(user.getUserType());
        response.setPhoneNumber(user.getPhoneNumber());
        response.setResetPassword(user.getResetPassword());
        response.setSetSecurityQuestions(hasSetSecurityQuestions(user));
        response.setTotpEnabled(user.getTotpEnabled());
        response.setTotpRequired(Boolean.TRUE);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    public void updateLastLoginDate(User user) {
        log.debug("Updating last login date for user: {}", user.getUsername());

        Date currentDate = new Date();
        user.setLastLoginDate(currentDate);
        userDao.save(user);
    }

    private boolean hasSetSecurityQuestions(User user) {
        return user != null
                && user.getId() != null
                && userSecurityQuestionDao.existsByUserIdAndStatus(user.getId(), Constants.ACTIVE);
    }

    public ResponseEntity<?> activate(OTPDTO otpDTO) {
        log.debug("Activating user account for phone number: {}", otpDTO.getPhoneNumber());

        if (otpDTO.getPhoneNumber() == null || otpDTO.getPhoneNumber().isEmpty()) {
            log.info("Phone number is missing in the OTP request.");
            throw new BadRequestException("Phone number is required to activate account.");
        }

        if (otpDTO.getCode() == null || otpDTO.getCode().isEmpty()) {
            log.info("OTP code is missing in the request.");
            throw new BadRequestException("OTP code is required to activate account.");
        }

        User user = userDao.findByPhoneNumber(otpDTO.getPhoneNumber())
                .orElseThrow(() -> new BadRequestException("No user found with the provided phone number."));

        if (!Constants.PENDING_VERIFICATION.equals(user.getStatus())) {
            log.info("User account is not in valid state: {}", otpDTO.getPhoneNumber());
            throw new BadRequestException("User account is not in a valid state.");
        }

        if (!otpService.verifyOtp(otpDTO.getPhoneNumber(), otpDTO.getCode(), Constants.PENDING)) {
            log.info("OTP verification failed for phone number: {}", otpDTO.getPhoneNumber());
            throw new BadRequestException("OTP verification failed.");
        }

        user.setStatus(Constants.ACTIVE);
        user.setCanApplyLoan(Boolean.TRUE);
        user = userDao.save(user);
        UserDTO userDTO = userMapper.toDto(user);

        if(userDTO.getUserType().equals(Constants.CUSTOMER)) {
            log.info("Handling customer post-activation tasks for user: {}", userDTO.getPhoneNumber());

            CollateralRequestDTO collateralRequestDTO = new CollateralRequestDTO();
            collateralRequestDTO.setNationalId(userDTO.getNationalId());
            collateralRequestService.save(collateralRequestDTO);

            LoanHistoryRequestDTO loanHistoryRequestDTO = new LoanHistoryRequestDTO();
            loanHistoryRequestDTO.setNationalId(userDTO.getNationalId());
            loanHistoryRequestService.save(loanHistoryRequestDTO);
        }

        telegramAlertService.publishCustomerActivated(userDTO);

        return ResponseEntity.ok(userDTO);
    }

    public ResponseEntity<?> populateUserProfile(UserDTO userDTO) {
        List<Collateral> collaterals = collateralDao.findByUserId(userDTO.getId());
        LoanHistoryDTO loanHistory = loanHistoryService.getLoanHistoryByUserIdAndStatus(userDTO.getId(), Constants.ACTIVE);

        UserProfileDTO userProfileDTO = new UserProfileDTO(userDTO, collateralMapper.toDtoList(collaterals), loanHistory);
        log.info("UserProfileDTO: {}", userProfileDTO);

        return ResponseEntity.ok(userDTO);
    }

    private void resetPasswordAttemptsIfNeeded(User user) {
        Integer attempts = user.getPasswordAttempts();

        if (attempts != null && attempts > 0) {
            user.setPasswordAttempts(0);
            userDao.save(user);
        }
    }

    private void validateTotpEligibleUser(User user) {
        if (!Constants.ADMIN.equals(user.getUserType())) {
            throw new UnauthorizedException("TOTP authentication is only supported for admin users.");
        }

        if (user.getTotpSecret() == null || user.getTotpSecret().isBlank()) {
            throw new UnauthorizedException("TOTP is enabled but not configured correctly.");
        }
    }

    private void ensureTotpNotLocked(User user) {
        Date lockedUntil = user.getTotpLockedUntil();
        if (lockedUntil != null && lockedUntil.after(new Date())) {
            throw new UnauthorizedException("TOTP is temporarily locked. Please try again later.");
        }
    }

    private void handleFailedTotp(User user) {
        int attempts = user.getTotpFailedAttempts() == null ? 0 : user.getTotpFailedAttempts();
        attempts++;
        user.setTotpFailedAttempts(attempts);

        if (attempts >= MAX_TOTP_ATTEMPTS) {
            long lockMillis = TOTP_LOCK_MINUTES * 60L * 1000L;
            user.setTotpLockedUntil(new Date(System.currentTimeMillis() + lockMillis));
            user.setTotpFailedAttempts(0);
        }

        userDao.save(user);
    }

    private void resetTotpStateIfNeeded(User user) {
        boolean needsReset = (user.getTotpFailedAttempts() != null && user.getTotpFailedAttempts() > 0)
                || user.getTotpLockedUntil() != null;

        if (needsReset) {
            user.setTotpFailedAttempts(0);
            user.setTotpLockedUntil(null);
            userDao.save(user);
        }
    }

    private void handleFailedLogin(String username) {
        userDao.findByUsername(username).ifPresent(user -> {
            if (Constants.BLOCKED.equals(user.getStatus())) {
                return;
            }

            int attempts = user.getPasswordAttempts() == null ? 0 : user.getPasswordAttempts();
            attempts++;
            user.setPasswordAttempts(attempts);

            if (attempts >= MAX_PASSWORD_ATTEMPTS) {
                user.setStatus(Constants.BLOCKED);
            }

            userDao.save(user);
        });
    }

    public ResponseEntity<?> resetPassword(AuthRequestDTO authRequestDTO) {
        String username = authRequestDTO.getUsername();

        if(username == null || username.isEmpty()) {
            log.error("Username is null or empty");
            throw new BadRequestException("Username is required.");
        }

        log.info("Received password reset request for username: {}", username);

        PhoneNumberValidator.ValidationResult phoneNumberResult = PhoneNumberValidator.validatePhoneNumber(username);
        EmailValidator.ValidationResult emailResult = EmailValidator.validateEmail(username);

        if (!phoneNumberResult.isValid() && !emailResult.isValid()) {
            log.error("Invalid username : {}", username);
            throw new BadRequestException("Invalid username.");
        }

        Optional<User> optionalUser = userDao.findByUsername(username);

        if (optionalUser.isEmpty()) {
            log.info("No user found with the provided username: {}", username);
            return ResponseEntity.ok("Request processed successfully.");
        }

        User user = optionalUser.get();
        PasswordResetRequest passwordResetRequest = new PasswordResetRequest();

        passwordResetRequest.setUser(user);
        passwordResetRequest.setUsername(user.getUsername());
        passwordResetRequest.setFullNames(user.getFullNames());
        passwordResetRequest.setUserType(user.getUserType());
        passwordResetRequest.setStatus(Constants.PENDING);
        passwordResetRequest.setOtpVerified(Boolean.FALSE);
        passwordResetRequest.setSecurityQuestionsVerified(Boolean.FALSE);
        passwordResetRequest.setRemarks(null);
        passwordResetRequestDao.save(passwordResetRequest);

        sendPasswordResetOtp(user);

        passwordResetRequest.setStatus(Constants.OTP_SENT);
        passwordResetRequestDao.save(passwordResetRequest);

        return ResponseEntity.ok("Request processed successfully.");
    }

    public ResponseEntity<?> verifyPasswordResetOtp(PasswordResetOtpVerificationDTO request) {
        if (request == null || request.getUsername() == null || request.getUsername().isEmpty()) {
            throw new BadRequestException("Username is required.");
        }

        if (request.getCode() == null || request.getCode().isEmpty()) {
            throw new BadRequestException("OTP code is required.");
        }

        User user = userDao.findByUsername(request.getUsername())
                .orElseThrow(() -> new BadRequestException("Invalid request, please try again."));

        otpService.verifyOtp(user.getPhoneNumber(), request.getCode(), Constants.PENDING);

        PasswordResetRequest passwordResetRequest = passwordResetRequestDao.findTopByUserIdOrderByCreatedAtDesc(user.getId())
                .orElseThrow(() -> new BadRequestException("Password reset request not found."));

        passwordResetRequest.setOtpVerified(Boolean.TRUE);
        passwordResetRequest.setStatus(Constants.OTP_VERIFIED);
        passwordResetRequest = passwordResetRequestDao.save(passwordResetRequest);

        return ResponseEntity.ok(passwordResetRequestMapper.toDto(passwordResetRequest));
    }

    public ResponseEntity<?> completeResetPassword(PasswordResetRequestDTO request) {
        if (request == null || request.getId() == null) {
            throw new BadRequestException("Password reset request is required.");
        }

        PasswordResetRequest passwordResetRequest = passwordResetRequestDao.findById(request.getId())
                .orElseThrow(() -> new BadRequestException("Password reset request not found."));

        if (!Boolean.TRUE.equals(passwordResetRequest.getOtpVerified())
                || !Boolean.TRUE.equals(passwordResetRequest.getSecurityQuestionsVerified())
                || !Constants.QUESTIONS_VERIFIED.equals(passwordResetRequest.getStatus())) {
            throw new BadRequestException("Password reset request is not valid.");
        }

        User user = passwordResetRequest.getUser();

        String password = PasswordGenerator.generateTemporaryCredential(user.getUserType());

        user.setResetPassword(Boolean.TRUE);
        user.setPassword(passwordEncoder.encode(password));

        userDao.save(user);

        sendPinResetSms(
                FirstWordExtractor.getFirstWord(user.getFullNames()),
                password,
                user.getPhoneNumber()
        );

        return ResponseEntity.ok("Request processed successfully.");
    }
    
    private void bumpTokenVersion(User user) {
        Integer currentVersion = user.getTokenVersion() == null ? 0 : user.getTokenVersion();
        user.setTokenVersion(currentVersion + 1);
        userDao.save(user);
    }

    public ResponseEntity<?> logout(String token) {
        tokenRevocationService.revokeToken(token);
        return ResponseEntity.ok("Logout successful.");
    }

    public ResponseEntity<?> setupTotp(Long userId) {
        return ResponseEntity.ok(totpService.setupTotp(userId));
    }

    public ResponseEntity<?> enableTotp(Long userId, TotpEnableRequestDTO request) {
        return ResponseEntity.ok(totpService.enableTotp(userId, request));
    }

    public ResponseEntity<?> verifyTotp(Long userId, TotpVerifyRequestDTO request) {
        User user = userDao.findById(userId)
                .orElseThrow(() -> new BadRequestException("User Not Found"));

        validateTotpEligibleUser(user);
        ensureTotpNotLocked(user);

        try {
            totpService.verifyLoginCode(userId, request);
        } catch (BadRequestException ex) {
            handleFailedTotp(user);
            throw ex;
        }

        resetTotpStateIfNeeded(user);
        bumpTokenVersion(user);

        String jwt;

        if (Boolean.TRUE.equals(user.getResetPassword())) {
            jwt = jwtUtil.generateRestrictedToken(user);
        } else {
            jwt = jwtUtil.generateToken(user);
        }

        return postAuthentication(jwt, user);
    }

    public TokenIntrospectionDTO introspectToken(String token) {
        if (token == null || token.isBlank()) {
            throw new BadRequestException("Token is required");
        }

        boolean revoked = tokenRevocationService.isTokenRevoked(token);
        String username = jwtUtil.extractUsername(token);

        Integer currentTokenVersion = userDao.findByUsername(username)
                .map(user -> user.getTokenVersion() == null ? 0 : user.getTokenVersion())
                .orElse(null);

        return new TokenIntrospectionDTO(revoked, currentTokenVersion);
    }

    private void sendPasswordResetOtp(User user) {
        OTPDTO otpDTO = new OTPDTO();
        otpDTO.setPhoneNumber(user.getPhoneNumber());
        otpDTO.setChannel(Constants.SMS);
        otpDTO.setContext(Constants.PASSWORD_RESET_CONTEXT);
        otpService.save(otpDTO);
    }

    private void sendPinResetSms(String firstName, String password, String phoneNumber) {
        String message = String.format(Constants.PIN_RESET_SMS, firstName, password);

        SmsDTO smsDTO = new SmsDTO();
        smsDTO.setMessage(message);
        smsDTO.setPhoneNumber(phoneNumber);

        rabbitTemplate.convertAndSend(smsQueue.getName(), smsDTO);
    }
}
