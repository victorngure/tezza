package com.tezza.gatewayservice.saga.gatewayservice.service;

import com.tezza.gatewayservice.saga.gatewayservice.criteria.AppVersionPolicyCriteria;
import com.tezza.gatewayservice.saga.gatewayservice.dao.AppVersionPolicyDao;
import com.tezza.gatewayservice.saga.gatewayservice.dto.AppVersionPolicyDTO;
import com.tezza.gatewayservice.saga.gatewayservice.mapper.AppVersionPolicyMapper;
import com.tezza.gatewayservice.saga.gatewayservice.model.AppVersionPolicy;
import com.tezza.gatewayservice.shared.exceptions.BadRequestException;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.pagination.PaginatorUtil;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static com.tezza.gatewayservice.saga.gatewayservice.specification.AppVersionPolicySpecification.createSpecification;

@Service
@Transactional
public class AppVersionPolicyService {
    private static final Logger log = LoggerFactory.getLogger(AppVersionPolicyService.class);

    private final AppVersionPolicyDao appVersionPolicyDao;
    private final AppVersionPolicyMapper appVersionPolicyMapper;

    public AppVersionPolicyService(AppVersionPolicyDao appVersionPolicyDao,
                                   AppVersionPolicyMapper appVersionPolicyMapper) {
        this.appVersionPolicyDao = appVersionPolicyDao;
        this.appVersionPolicyMapper = appVersionPolicyMapper;
    }

    public GenericResponse save(@Valid AppVersionPolicyDTO request) {
        log.debug("Request to save AppVersionPolicy : {}", request);

        validateRequest(request);

        if (appVersionPolicyDao.existsByPlatform(request.getPlatform())) {
            log.error("AppVersionPolicy already exists for platform : {}", request.getPlatform());
            throw new BadRequestException("App version policy already exists for platform");
        }

        AppVersionPolicy entity = appVersionPolicyMapper.toEntity(request);
        entity.setId(null);

        AppVersionPolicy saved = appVersionPolicyDao.save(entity);
        return GenericResponse.success("App version policy created successfully.",
                appVersionPolicyMapper.toDto(saved));
    }

    public GenericResponse update(Long id, @Valid AppVersionPolicyDTO request) {
        log.debug("Request to update AppVersionPolicy : {}", id);

        validateRequest(request);

        AppVersionPolicy existing = appVersionPolicyDao.findById(id)
                .orElseThrow(() -> new BadRequestException("App version policy not found"));

        if (!existing.getPlatform().equals(request.getPlatform()) && appVersionPolicyDao.existsByPlatform(request.getPlatform())) {
            log.error("AppVersionPolicy already exists for platform : {}", request.getPlatform());
            throw new BadRequestException("App version policy already exists for platform");
        }

        existing.setPlatform(request.getPlatform());
        existing.setMinimumSupportedBuildNumber(request.getMinimumSupportedBuildNumber());
        existing.setLatestBuildNumber(request.getLatestBuildNumber());
        existing.setUpdateUrl(request.getUpdateUrl());
        existing.setRemarks(request.getRemarks());
        existing.setStatus(request.getStatus());

        AppVersionPolicy updated = appVersionPolicyDao.save(existing);
        return GenericResponse.success("App version policy updated successfully.",
                appVersionPolicyMapper.toDto(updated));
    }

    @Transactional(readOnly = true)
    public GenericResponse findByCriteria(AppVersionPolicyCriteria criteria, Pageable pageable) {
        log.debug("Request to get AppVersionPolicies by criteria : {}", criteria);

        Page<AppVersionPolicyDTO> page = appVersionPolicyDao.findAll(createSpecification(criteria), pageable)
                .map(appVersionPolicyMapper::toDto);

        return GenericResponse.success("App version policies retrieved successfully.",
                PaginatorUtil.toPagedResponse(page));
    }

    @Transactional(readOnly = true)
    public GenericResponse countByCriteria(AppVersionPolicyCriteria criteria) {
        log.debug("Request to count AppVersionPolicies by criteria : {}", criteria);

        long count = appVersionPolicyDao.count(createSpecification(criteria));
        return GenericResponse.success("App version policies counted successfully.", count);
    }

    @Transactional(readOnly = true)
    public GenericResponse findOne(Long id) {
        log.debug("Request to get AppVersionPolicy : {}", id);

        return appVersionPolicyDao.findById(id)
                .map(appVersionPolicyMapper::toDto)
                .map(dto -> GenericResponse.success("App version policy retrieved successfully.", dto))
                .orElseGet(() -> GenericResponse.error(HttpStatus.NOT_FOUND, "App version policy not found", null));
    }

    private void validateRequest(AppVersionPolicyDTO request) {
        if (request.getPlatform() == null || request.getPlatform().isBlank()) {
            throw new BadRequestException("platform is required");
        }

        if (request.getMinimumSupportedBuildNumber() == null) {
            throw new BadRequestException("minimumSupportedBuildNumber is required");
        }

        if (request.getLatestBuildNumber() == null) {
            throw new BadRequestException("latestBuildNumber is required");
        }

        if (request.getLatestBuildNumber() < request.getMinimumSupportedBuildNumber()) {
            throw new BadRequestException("latestBuildNumber cannot be less than minimumSupportedBuildNumber");
        }

        if (request.getStatus() == null || request.getStatus().isBlank()) {
            throw new BadRequestException("status is required");
        }
    }
}
