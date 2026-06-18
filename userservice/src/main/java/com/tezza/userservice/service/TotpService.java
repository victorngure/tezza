package com.tezza.userservice.service;

import com.tezza.userservice.dao.UserDao;
import com.tezza.userservice.dao.UserTotpRecoveryCodeDao;
import com.tezza.userservice.dto.TotpEnableRequestDTO;
import com.tezza.userservice.dto.TotpEnableResponseDTO;
import com.tezza.userservice.dto.TotpSetupDTO;
import com.tezza.userservice.dto.TotpVerifyRequestDTO;
import com.tezza.userservice.model.User;
import com.tezza.userservice.model.UserTotpRecoveryCode;
import com.tezza.userservice.shared.constants.Constants;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.shared.util.TotpUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class TotpService {
    private static final String TOTP_ISSUER = "MwananchiGo";

    private final UserDao userDao;
    private final UserTotpRecoveryCodeDao userTotpRecoveryCodeDao;
    private final BCryptPasswordEncoder passwordEncoder;

    public TotpService(
            UserDao userDao,
            UserTotpRecoveryCodeDao userTotpRecoveryCodeDao,
            BCryptPasswordEncoder passwordEncoder
    ) {
        this.userDao = userDao;
        this.userTotpRecoveryCodeDao = userTotpRecoveryCodeDao;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public TotpSetupDTO setupTotp(Long userId) {
        User user = getUser(userId);
        validateAdminUser(user);

        if (Boolean.TRUE.equals(user.getTotpEnabled())) {
            throw new BadRequestException("TOTP is already enabled for this user.");
        }

//        if (user.getTotpSecret() != null && !user.getTotpSecret().isBlank()) {
//            throw new BadRequestException("TOTP setup is already pending for this user.");
//        }

        String secret = TotpUtils.generateSecret();
        user.setTotpSecret(secret);
        user.setTotpEnabled(Boolean.FALSE);
        user.setTotpEnabledAt(null);
        user.setTotpFailedAttempts(0);
        user.setTotpLockedUntil(null);
        userDao.save(user);

        String otpauthUrl = TotpUtils.buildOtpAuthUrl(TOTP_ISSUER, user.getUsername(), secret);
        return new TotpSetupDTO(secret, secret, otpauthUrl);
    }

    @Transactional
    public TotpEnableResponseDTO enableTotp(Long userId, TotpEnableRequestDTO request) {
        if (request == null || request.getCode() == null || request.getCode().isBlank()) {
            throw new BadRequestException("TOTP code is required.");
        }

        User user = getUser(userId);
        validateAdminUser(user);

        if (Boolean.TRUE.equals(user.getTotpEnabled())) {
            throw new BadRequestException("TOTP is already enabled for this user.");
        }

        if (user.getTotpSecret() == null || user.getTotpSecret().isBlank()) {
            throw new BadRequestException("TOTP setup has not been initiated for this user.");
        }

        if (!TotpUtils.verifyCode(user.getTotpSecret(), request.getCode())) {
            throw new BadRequestException("Invalid TOTP code.");
        }

        Date enabledAt = new Date();
        user.setTotpEnabled(Boolean.TRUE);
        user.setTotpEnabledAt(enabledAt);
        user.setTotpFailedAttempts(0);
        user.setTotpLockedUntil(null);
        userDao.save(user);

        userTotpRecoveryCodeDao.deleteByUser_Id(user.getId());
        List<String> recoveryCodes = TotpUtils.generateRecoveryCodes();
        userTotpRecoveryCodeDao.saveAll(buildRecoveryCodeEntities(user, recoveryCodes));

        return new TotpEnableResponseDTO(
                Boolean.TRUE,
                LocalDateTime.ofInstant(enabledAt.toInstant(), ZoneId.systemDefault()),
                recoveryCodes
        );
    }

    public void verifyLoginCode(Long userId, TotpVerifyRequestDTO request) {
        if (request == null || request.getCode() == null || request.getCode().isBlank()) {
            throw new BadRequestException("TOTP code is required.");
        }

        User user = getUser(userId);
        validateAdminUser(user);

        if (!Boolean.TRUE.equals(user.getTotpEnabled())) {
            throw new BadRequestException("TOTP is not enabled for this user.");
        }

        if (user.getTotpSecret() == null || user.getTotpSecret().isBlank()) {
            throw new BadRequestException("TOTP is enabled but not configured correctly.");
        }

        if (!TotpUtils.verifyCode(user.getTotpSecret(), request.getCode())) {
            throw new BadRequestException("Invalid TOTP code.");
        }
    }

    private List<UserTotpRecoveryCode> buildRecoveryCodeEntities(User user, List<String> recoveryCodes) {
        List<UserTotpRecoveryCode> entities = new ArrayList<>();
        for (String recoveryCode : recoveryCodes) {
            UserTotpRecoveryCode entity = new UserTotpRecoveryCode();
            entity.setUser(user);
            entity.setCodeHash(passwordEncoder.encode(recoveryCode));
            entity.setUsed(Boolean.FALSE);
            entity.setUsedAt(null);
            entities.add(entity);
        }
        return entities;
    }

    private User getUser(Long userId) {
        return userDao.findById(userId)
                .orElseThrow(() -> new BadRequestException("User with id does not exist: " + userId));
    }

    private void validateAdminUser(User user) {
        if (!Constants.ADMIN.equals(user.getUserType())) {
            throw new BadRequestException("TOTP is only available for admin users.");
        }
    }
}
