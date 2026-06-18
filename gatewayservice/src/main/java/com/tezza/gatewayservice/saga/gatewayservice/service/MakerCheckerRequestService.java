package com.tezza.gatewayservice.saga.gatewayservice.service;

import com.tezza.gatewayservice.saga.gatewayservice.criteria.MakerCheckerRequestCriteria;
import com.tezza.gatewayservice.saga.gatewayservice.dao.MakerCheckerRequestDao;
import com.tezza.gatewayservice.saga.gatewayservice.dto.MakerCheckerRequestDTO;
import com.tezza.gatewayservice.saga.gatewayservice.mapper.MakerCheckerRequestMapper;
import com.tezza.gatewayservice.saga.gatewayservice.model.MakerCheckerRequest;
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

import static com.tezza.gatewayservice.saga.gatewayservice.specification.MakerCheckerRequestSpecification.createSpecification;

@Service
@Transactional
public class MakerCheckerRequestService {
    private static final Logger log = LoggerFactory.getLogger(MakerCheckerRequestService.class);

    private final MakerCheckerRequestDao makerCheckerRequestDao;
    private final MakerCheckerRequestMapper makerCheckerRequestMapper;

    public MakerCheckerRequestService(MakerCheckerRequestDao makerCheckerRequestDao,
                                      MakerCheckerRequestMapper makerCheckerRequestMapper) {
        this.makerCheckerRequestDao = makerCheckerRequestDao;
        this.makerCheckerRequestMapper = makerCheckerRequestMapper;
    }

    public GenericResponse save(@Valid MakerCheckerRequestDTO request) {
        log.debug("Request to save MakerCheckerRequest : {}", request);

        MakerCheckerRequest entity = makerCheckerRequestMapper.toEntity(request);
        entity.setId(null);

        MakerCheckerRequest saved = makerCheckerRequestDao.save(entity);
        return GenericResponse.success("Maker checker request created successfully.",
                makerCheckerRequestMapper.toDto(saved));
    }

    public GenericResponse update(Long id, @Valid MakerCheckerRequestDTO request) {
        log.debug("Request to update MakerCheckerRequest : {}", id);

        MakerCheckerRequest existing = makerCheckerRequestDao.findById(id)
                .orElseThrow(() -> new BadRequestException("Maker checker request not found"));

        makerCheckerRequestMapper.partialUpdate(existing, request);
        existing.setId(id);

        MakerCheckerRequest updated = makerCheckerRequestDao.save(existing);
        return GenericResponse.success("Maker checker request updated successfully.",
                makerCheckerRequestMapper.toDto(updated));
    }

    @Transactional(readOnly = true)
    public GenericResponse findByCriteria(MakerCheckerRequestCriteria criteria, Pageable pageable) {
        log.debug("Request to get MakerCheckerRequests by criteria : {}", criteria);

        Page<MakerCheckerRequestDTO> page = makerCheckerRequestDao.findAll(createSpecification(criteria), pageable)
                .map(makerCheckerRequestMapper::toDto);

        return GenericResponse.success("Maker checker requests retrieved successfully.",
                PaginatorUtil.toPagedResponse(page));
    }

    @Transactional(readOnly = true)
    public GenericResponse countByCriteria(MakerCheckerRequestCriteria criteria) {
        log.debug("Request to count MakerCheckerRequests by criteria : {}", criteria);

        long count = makerCheckerRequestDao.count(createSpecification(criteria));
        return GenericResponse.success("Maker checker requests counted successfully.", count);
    }

    @Transactional(readOnly = true)
    public GenericResponse findOne(Long id) {
        log.debug("Request to get MakerCheckerRequest : {}", id);

        return makerCheckerRequestDao.findById(id)
                .map(makerCheckerRequestMapper::toDto)
                .map(dto -> GenericResponse.success("Maker checker request retrieved successfully.", dto))
                .orElseGet(() -> GenericResponse.error(HttpStatus.NOT_FOUND, "Maker checker request not found", null));
    }

    public GenericResponse delete(Long id) {
        log.debug("Request to delete MakerCheckerRequest : {}", id);

        if (!makerCheckerRequestDao.existsById(id)) {
            return GenericResponse.error(HttpStatus.NOT_FOUND, "Maker checker request not found", null);
        }

        makerCheckerRequestDao.deleteById(id);
        return GenericResponse.success("Maker checker request deleted successfully.", null);
    }
}
