package com.tezza.gatewayservice.saga.gatewayservice.service;

import com.tezza.gatewayservice.saga.gatewayservice.criteria.MakerCheckerConfigCriteria;
import com.tezza.gatewayservice.saga.gatewayservice.dao.MakerCheckerConfigDao;
import com.tezza.gatewayservice.saga.gatewayservice.dto.MakerCheckerConfigDTO;
import com.tezza.gatewayservice.saga.gatewayservice.mapper.MakerCheckerConfigMapper;
import com.tezza.gatewayservice.saga.gatewayservice.model.MakerCheckerConfig;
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

import static com.tezza.gatewayservice.saga.gatewayservice.specification.MakerCheckerConfigSpecification.createSpecification;

@Service
@Transactional
public class MakerCheckerConfigService {
    private static final Logger log = LoggerFactory.getLogger(MakerCheckerConfigService.class);

    private final MakerCheckerConfigDao makerCheckerConfigDao;
    private final MakerCheckerConfigMapper makerCheckerConfigMapper;

    public MakerCheckerConfigService(MakerCheckerConfigDao makerCheckerConfigDao,
                                     MakerCheckerConfigMapper makerCheckerConfigMapper) {
        this.makerCheckerConfigDao = makerCheckerConfigDao;
        this.makerCheckerConfigMapper = makerCheckerConfigMapper;
    }

    public GenericResponse save(@Valid MakerCheckerConfigDTO request) {
        log.debug("Request to save MakerCheckerConfig : {}", request);

        if(request.getOperationKey() == null || request.getOperationKey().isEmpty()) {
            log.error("operationKey is null or empty");
            throw new BadRequestException("operationKey is null or empty");
        }

        if(makerCheckerConfigDao.existsByOperationKey(request.getOperationKey())) {
            log.error("operationKey is already exists : {}", request.getOperationKey());
            throw new BadRequestException("operationKey is already exists");
        }

        MakerCheckerConfig entity = makerCheckerConfigMapper.toEntity(request);
        entity.setId(null);
        if (entity.getAllowMultiplePendingRequestsPerCreator() == null) {
            entity.setAllowMultiplePendingRequestsPerCreator(true);
        }

        MakerCheckerConfig saved = makerCheckerConfigDao.save(entity);
        return GenericResponse.success("Maker checker config created successfully.",
                makerCheckerConfigMapper.toDto(saved));
    }

    public GenericResponse update(Long id, @Valid MakerCheckerConfigDTO request) {
        log.debug("Request to update MakerCheckerConfig : {}", id);

        MakerCheckerConfig existing = makerCheckerConfigDao.findById(id)
                .orElseThrow(() -> new BadRequestException("Maker checker config not found"));

        existing.setStatus(request.getStatus());
        existing.setTotalLevels(request.getTotalLevels());
        existing.setAllowSameUser(request.getAllowSameUser());
        existing.setAllowMultiplePendingRequestsPerCreator(
                request.getAllowMultiplePendingRequestsPerCreator() != null
                        ? request.getAllowMultiplePendingRequestsPerCreator()
                        : true
        );

        MakerCheckerConfig updated = makerCheckerConfigDao.save(existing);
        return GenericResponse.success("Maker checker config updated successfully.",
                makerCheckerConfigMapper.toDto(updated));
    }

    @Transactional(readOnly = true)
    public GenericResponse findByCriteria(MakerCheckerConfigCriteria criteria, Pageable pageable) {
        log.debug("Request to get MakerCheckerConfigs by criteria : {}", criteria);

        Page<MakerCheckerConfigDTO> page = makerCheckerConfigDao.findAll(createSpecification(criteria), pageable)
                .map(makerCheckerConfigMapper::toDto);

        return GenericResponse.success("Maker checker configs retrieved successfully.",
                PaginatorUtil.toPagedResponse(page));
    }

    @Transactional(readOnly = true)
    public GenericResponse countByCriteria(MakerCheckerConfigCriteria criteria) {
        log.debug("Request to count MakerCheckerConfigs by criteria : {}", criteria);

        long count = makerCheckerConfigDao.count(createSpecification(criteria));
        return GenericResponse.success("Maker checker configs counted successfully.", count);
    }

    @Transactional(readOnly = true)
    public GenericResponse findOne(Long id) {
        log.debug("Request to get MakerCheckerConfig : {}", id);

        return makerCheckerConfigDao.findById(id)
                .map(makerCheckerConfigMapper::toDto)
                .map(dto -> GenericResponse.success("Maker checker config retrieved successfully.", dto))
                .orElseGet(() -> GenericResponse.error(HttpStatus.NOT_FOUND, "Maker checker config not found", null));
    }
}
