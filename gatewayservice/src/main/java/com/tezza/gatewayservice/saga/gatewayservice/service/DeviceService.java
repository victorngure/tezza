package com.tezza.gatewayservice.saga.gatewayservice.service;

import com.tezza.gatewayservice.saga.gatewayservice.criteria.DeviceCriteria;
import com.tezza.gatewayservice.saga.gatewayservice.dao.DeviceDao;
import com.tezza.gatewayservice.saga.gatewayservice.dto.DeviceDTO;
import com.tezza.gatewayservice.saga.gatewayservice.dto.InitRequestDTO;
import com.tezza.gatewayservice.saga.gatewayservice.dto.InitResponseDTO;
import com.tezza.gatewayservice.saga.gatewayservice.mapper.DeviceMapper;
import com.tezza.gatewayservice.saga.gatewayservice.model.Device;
import com.tezza.gatewayservice.shared.constants.Constants;
import com.tezza.gatewayservice.shared.exceptions.BadRequestException;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.pagination.PaginatorUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.Optional;
import java.util.UUID;

import static com.tezza.gatewayservice.saga.gatewayservice.specification.DeviceSpecification.createSpecification;

@Service
@Transactional
public class DeviceService {
    private static final Logger log = LoggerFactory.getLogger(DeviceService.class);
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    private final DeviceDao deviceDao;
    private final DeviceMapper deviceMapper;

    public DeviceService(DeviceDao deviceDao, DeviceMapper deviceMapper) {
        this.deviceDao = deviceDao;
        this.deviceMapper = deviceMapper;
    }

    public InitResponseDTO registerOrUpdateOnInit(InitRequestDTO request, String clientIpAddress) {
        log.info("Received request to init device : {}", request.getDeviceId());

        validateInitRequest(request);

        Instant now = Instant.now();
        Device device = deviceDao.findByDeviceId(request.getDeviceId()).orElseGet(Device::new);
        String clientToken = null;

        if (device.getId() == null) {
            device.setFirstSeen(now);
            device.setStatus(Constants.ACTIVE);
        }

        if (device.getClientId() == null || device.getClientId().isBlank()) {
            device.setClientId(generateClientId());
        }

        if (device.getClientTokenHash() == null || device.getClientTokenHash().isBlank()) {
            clientToken = generateClientToken();
            device.setClientTokenHash(hashClientToken(clientToken));
            device.setClientTokenIssuedAt(now);
        }

        device.setLastSeen(now);
        device.setLastIpAddress(clientIpAddress);
        device.setFcmToken(request.getFcmToken());
        device.setDeviceId(request.getDeviceId());
        device.setOperatingSystem(request.getOperatingSystem());
        device.setPlatform(request.getPlatform());
        device.setAppVersion(request.getAppVersion());
        device.setBuildNumber(request.getBuildNumber());

        Device savedDevice = deviceDao.save(device);
        return new InitResponseDTO(
                savedDevice.getDeviceId(),
                savedDevice.getClientId(),
                clientToken,
                savedDevice.getDeviceOwner(),
                savedDevice.getStatus()
        );
    }

    @Transactional(readOnly = true)
    public GenericResponse findByCriteria(DeviceCriteria criteria, Pageable pageable) {
        log.debug("Request to get Devices by criteria : {}", criteria);

        Page<DeviceDTO> page = deviceDao.findAll(createSpecification(criteria), pageable)
                .map(deviceMapper::toDto);

        return GenericResponse.success("Devices retrieved successfully.", PaginatorUtil.toPagedResponse(page));
    }

    @Transactional(readOnly = true)
    public GenericResponse findOne(Long id) {
        log.debug("Request to get Device : {}", id);

        return deviceDao.findById(id)
                .map(deviceMapper::toDto)
                .map(dto -> GenericResponse.success("Device retrieved successfully.", dto))
                .orElseGet(() -> GenericResponse.error(HttpStatus.NOT_FOUND, "Device not found", null));
    }

    @Transactional(readOnly = true)
    public Optional<Device> findByDeviceId(String deviceId) {
        return deviceDao.findByDeviceId(deviceId);
    }

    @Transactional(readOnly = true)
    public Optional<Device> findByClientId(String clientId) {
        return deviceDao.findByClientId(clientId);
    }

    @Transactional(readOnly = true)
    public Optional<Device> verifyClientCredentials(String clientId, String clientToken) {
        if (clientId == null || clientId.isBlank() || clientToken == null || clientToken.isBlank()) {
            return Optional.empty();
        }

        String hashedClientToken = hashClientToken(clientToken);
        return deviceDao.findByClientId(clientId)
                .filter(device -> hashedClientToken.equals(device.getClientTokenHash()));
    }

    public void bindDeviceOwner(String clientId, String deviceOwner) {
        if (clientId == null || clientId.isBlank() || deviceOwner == null || deviceOwner.isBlank()) {
            return;
        }

        deviceDao.findByClientId(clientId).ifPresent(device -> {
            device.setDeviceOwner(deviceOwner);
            deviceDao.save(device);
        });
    }

    @Transactional(readOnly = true)
    public Optional<String> findLatestFcmTokenByDeviceOwner(String deviceOwner) {
        if (deviceOwner == null || deviceOwner.isBlank()) {
            return Optional.empty();
        }

        return deviceDao.findAllByDeviceOwnerOrderByModifiedAtDesc(deviceOwner)
                .stream()
                .filter(device -> device.getPlatform() == null || !"WEB".equalsIgnoreCase(device.getPlatform()))
                .map(Device::getFcmToken)
                .filter(token -> token != null && !token.isBlank())
                .findFirst();
    }

    private void validateInitRequest(InitRequestDTO request) {
        if (request.getDeviceId() == null || request.getDeviceId().isBlank()) {
            throw new BadRequestException("deviceId is required");
        }
        if (request.getPlatform() == null || request.getPlatform().isBlank()) {
            throw new BadRequestException("platform is required");
        }
        if (request.getBuildNumber() == null) {
            throw new BadRequestException("buildNumber is required");
        }
    }

    private String generateClientId() {
        String clientId;
        do {
            clientId = UUID.randomUUID().toString();
        } while (deviceDao.existsByClientId(clientId));
        return clientId;
    }

    private String generateClientToken() {
        byte[] tokenBytes = new byte[32];
        SECURE_RANDOM.nextBytes(tokenBytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(tokenBytes);
    }

    private String hashClientToken(String clientToken) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(clientToken.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Unable to hash client token", e);
        }
    }

}
