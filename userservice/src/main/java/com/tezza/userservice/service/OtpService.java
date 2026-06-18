package com.tezza.userservice.service;

import com.tezza.userservice.dao.OtpDao;
import com.tezza.userservice.dao.UserDao;
import com.tezza.userservice.dto.OTPDTO;
import com.tezza.userservice.dto.SmsDTO;
import com.tezza.userservice.mapper.OtpMapper;
import com.tezza.userservice.model.OTP;
import com.tezza.userservice.model.User;
import com.tezza.userservice.shared.constants.Constants;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.shared.util.CodeGenerator;
import com.tezza.userservice.shared.util.PeriodValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;

@Service
public class OtpService {
    private static final Logger log = LoggerFactory.getLogger(OtpService.class);

    private final OtpMapper otpMapper;
    private final OtpDao otpDao;
    private final RabbitTemplate rabbitTemplate;
    private final Queue smsQueue;
    private final UserDao userDao;

    public OtpService(OtpMapper otpMapper,
                      OtpDao otpDao,
                      UserDao userDao,
                      RabbitTemplate rabbitTemplate,
                      Queue smsQueue) {
        this.otpMapper = otpMapper;
        this.otpDao = otpDao;
        this.userDao = userDao;
        this.smsQueue = smsQueue;
        this.rabbitTemplate = rabbitTemplate;
    }

    public void save(OTPDTO otpDto) {
        log.debug("Saving OTP request for phone number: {}", otpDto.getPhoneNumber());

        if(!otpDto.getChannel().equals(Constants.SMS)) {
            log.error("Invalid otp channel");
            throw new BadRequestException("An error occurred while processing your request.");
        }

        if(otpDto.getPhoneNumber() == null || otpDto.getPhoneNumber().isEmpty())
        {
            log.info("Phone number is missing in the OTP request.");
            throw new BadRequestException("An error occurred while processing your request.");
        }

        invalidateOtherOtps(otpDto.getPhoneNumber());
        verifyOtpContext(otpDto);
        verifyOtpCount(otpDto.getPhoneNumber());

        User user = userDao.findByPhoneNumber(otpDto.getPhoneNumber())
                .orElseThrow(() -> new UsernameNotFoundException("An error occurred while processing your request."));

        otpDto.setStatus(Constants.PENDING);
        otpDto.setCode(CodeGenerator.generateOTP());

        OTP otp = otpMapper.toEntity(otpDto);
        otp.setUser(user);

        otpDao.save(otp);
        sendSms(otpMapper.toDto(otp));
    }

    public void verifyOtpCount(String phoneNumber) {
        log.info("Verifying OTP count for phone number: {}", phoneNumber);

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.HOUR_OF_DAY, -1);
        Date oneHourAgo = cal.getTime();

        Long otpCount = otpDao.countOtpsGeneratedAfter(oneHourAgo, phoneNumber);

        if(otpCount >= 10L) {
            log.warn("OTP request limit reached for the past hour.");
            throw new IllegalStateException("An error occurred while processing your request.");
        }
    }

    private void verifyOtpContext(OTPDTO otpDto) {
        log.info("Verifying OTP context for phone: {}", otpDto.getPhoneNumber());

        if(otpDto.getContext() == null || otpDto.getContext().isEmpty()) {
            log.info("OTP context is missing in the request.");
            throw new BadRequestException("Request malformed.");
        }

        switch (otpDto.getContext()) {
            case Constants.ACTIVATION_CONTEXT:
                if(!userDao.existsByPhoneNumberAndStatus(otpDto.getPhoneNumber(), Constants.PENDING_VERIFICATION)) {
                    log.info("No user found with phone number {} in PENDING_VERIFICATION status.", otpDto.getPhoneNumber());
                    throw new BadRequestException("Invalid request, please try again.");
                }
                break;
            case Constants.PASSWORD_RESET_CONTEXT:
                if(!userDao.existsByPhoneNumber(otpDto.getPhoneNumber())) {
                    log.info("No user found with phone number {} for password reset.", otpDto.getPhoneNumber());
                    throw new BadRequestException("Invalid request, please try again.");
                }
                break;
            default:
                log.info("Invalid OTP context provided: {}", otpDto.getContext());
                throw new BadRequestException("Invalid request, please try again.");
        }
    }

    private void invalidateOtherOtps(String phoneNumber) {
        log.info("Invalidating OTP request for phone number: {}", phoneNumber);
        Integer count = otpDao.invalidateOtpByPhone(phoneNumber);
        log.info("OTP count invalidate: {}", count);
    }

    public void sendSms(OTPDTO otpDto) {
        log.debug("Sending OTP SMS to phone number: {}", otpDto.getPhoneNumber());

        String message = String.format("Your OTP code is: %s", otpDto.getCode());

        SmsDTO smsDTO = new SmsDTO();

        smsDTO.setMessage(message);
        smsDTO.setPhoneNumber(otpDto.getPhoneNumber());

        rabbitTemplate.convertAndSend(smsQueue.getName(), smsDTO);
        log.info("OTP SMS request sent to queue for phone number: {}", otpDto.getPhoneNumber());
    }

    public Boolean verifyOtp(String phoneNumber, String code, String status) {
        OTP otp = otpDao.findByPhoneNumberAndStatusAndCode(phoneNumber, status, code)
                .orElseThrow(() -> new BadRequestException("Invalid OTP request, please try again."));

        if(PeriodValidator.olderThanOneHour(otp.getCreatedAt())) {
            throw new BadRequestException("OTP has expired");
        }

        otp.setStatus(Constants.USED);
        otpDao.save(otp);

        return true;
    }
}
