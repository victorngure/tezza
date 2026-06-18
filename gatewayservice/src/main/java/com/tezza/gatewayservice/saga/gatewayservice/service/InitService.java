package com.tezza.gatewayservice.saga.gatewayservice.service;

import com.tezza.gatewayservice.saga.gatewayservice.dao.AppVersionPolicyDao;
import com.tezza.gatewayservice.saga.gatewayservice.dto.InitRequestDTO;
import com.tezza.gatewayservice.saga.gatewayservice.dto.InitResponseDTO;
import com.tezza.gatewayservice.saga.gatewayservice.model.AppVersionPolicy;
import com.tezza.gatewayservice.saga.gatewayservice.model.Device;
import com.tezza.gatewayservice.shared.constants.Constants;
import com.tezza.gatewayservice.shared.exceptions.BadRequestException;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class InitService {
    private static final Logger log = LoggerFactory.getLogger(InitService.class);

    private final DeviceService deviceService;
    private final AppVersionPolicyDao appVersionPolicyDao;

    public InitService(DeviceService deviceService, AppVersionPolicyDao appVersionPolicyDao) {
        this.deviceService = deviceService;
        this.appVersionPolicyDao = appVersionPolicyDao;
    }

    public GenericResponse initialize(InitRequestDTO request, String clientIpAddress) {
        log.debug("Request to initialize device : {}", request.getDeviceId());

        Device existingDevice = deviceService.findByDeviceId(request.getDeviceId()).orElse(null);
        if (existingDevice != null && Constants.REVOKED.equalsIgnoreCase(existingDevice.getStatus())) {
            return GenericResponse.error(
                    HttpStatus.FORBIDDEN,
                    "Unable to initialize device.",
                    new InitResponseDTO(
                            existingDevice.getDeviceId(),
                            existingDevice.getClientId(),
                            null,
                            existingDevice.getDeviceOwner(),
                            existingDevice.getStatus()
                    )
            );
        }

        AppVersionPolicy policy = appVersionPolicyDao.findFirstByPlatformIgnoreCaseAndStatus(request.getPlatform(), Constants.ACTIVE)
                .orElseThrow(() -> new BadRequestException("Active app version policy not found for platform"));

        if (request.getBuildNumber() < policy.getMinimumSupportedBuildNumber()) {
            return GenericResponse.error(
                    HttpStatus.UPGRADE_REQUIRED,
                    "Minimum app version not supported. Please update.",
                    null
            );
        }

        InitResponseDTO initResponse = deviceService.registerOrUpdateOnInit(request, clientIpAddress);

        return GenericResponse.success(
                "Initialization successful.",
                initResponse
        );
    }
}
