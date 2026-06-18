package com.tezza.gatewayservice.saga.gatewayservice.service;

import com.tezza.gatewayservice.saga.gatewayservice.criteria.MakerCheckerApprovalCriteria;
import com.tezza.gatewayservice.saga.gatewayservice.dao.MakerCheckerApprovalDao;
import com.tezza.gatewayservice.saga.gatewayservice.dto.MakerCheckerApprovalDTO;
import com.tezza.gatewayservice.saga.gatewayservice.mapper.MakerCheckerApprovalMapper;
import com.tezza.gatewayservice.saga.gatewayservice.model.MakerCheckerApproval;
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

import static com.tezza.gatewayservice.saga.gatewayservice.specification.MakerCheckerApprovalSpecification.createSpecification;

@Service
@Transactional
public class MakerCheckerApprovalService {
    private static final Logger log = LoggerFactory.getLogger(MakerCheckerApprovalService.class);

    private final MakerCheckerApprovalDao makerCheckerApprovalDao;
    private final MakerCheckerApprovalMapper makerCheckerApprovalMapper;

    public MakerCheckerApprovalService(MakerCheckerApprovalDao makerCheckerApprovalDao,
                                       MakerCheckerApprovalMapper makerCheckerApprovalMapper) {
        this.makerCheckerApprovalDao = makerCheckerApprovalDao;
        this.makerCheckerApprovalMapper = makerCheckerApprovalMapper;
    }

    public GenericResponse save(@Valid MakerCheckerApprovalDTO request) {
        log.debug("Request to save MakerCheckerApproval : {}", request);

        MakerCheckerApproval entity = makerCheckerApprovalMapper.toEntity(request);
        entity.setId(null);

        MakerCheckerApproval saved = makerCheckerApprovalDao.save(entity);
        return GenericResponse.success("Maker checker approval created successfully.",
                makerCheckerApprovalMapper.toDto(saved));
    }

    public GenericResponse update(Long id, @Valid MakerCheckerApprovalDTO request) {
        log.debug("Request to update MakerCheckerApproval : {}", id);

        MakerCheckerApproval existing = makerCheckerApprovalDao.findById(id)
                .orElseThrow(() -> new BadRequestException("Maker checker approval not found"));

        makerCheckerApprovalMapper.partialUpdate(existing, request);
        existing.setId(id);

        MakerCheckerApproval updated = makerCheckerApprovalDao.save(existing);
        return GenericResponse.success("Maker checker approval updated successfully.",
                makerCheckerApprovalMapper.toDto(updated));
    }

    @Transactional(readOnly = true)
    public GenericResponse findByCriteria(MakerCheckerApprovalCriteria criteria, Pageable pageable) {
        log.debug("Request to get MakerCheckerApprovals by criteria : {}", criteria);

        Page<MakerCheckerApprovalDTO> page = makerCheckerApprovalDao.findAll(createSpecification(criteria), pageable)
                .map(makerCheckerApprovalMapper::toDto);

        return GenericResponse.success("Maker checker approvals retrieved successfully.",
                PaginatorUtil.toPagedResponse(page));
    }

    @Transactional(readOnly = true)
    public GenericResponse countByCriteria(MakerCheckerApprovalCriteria criteria) {
        log.debug("Request to count MakerCheckerApprovals by criteria : {}", criteria);

        long count = makerCheckerApprovalDao.count(createSpecification(criteria));
        return GenericResponse.success("Maker checker approvals counted successfully.", count);
    }

    @Transactional(readOnly = true)
    public GenericResponse findOne(Long id) {
        log.debug("Request to get MakerCheckerApproval : {}", id);

        return makerCheckerApprovalDao.findById(id)
                .map(makerCheckerApprovalMapper::toDto)
                .map(dto -> GenericResponse.success("Maker checker approval retrieved successfully.", dto))
                .orElseGet(() -> GenericResponse.error(HttpStatus.NOT_FOUND, "Maker checker approval not found", null));
    }

    public GenericResponse delete(Long id) {
        log.debug("Request to delete MakerCheckerApproval : {}", id);

        if (!makerCheckerApprovalDao.existsById(id)) {
            return GenericResponse.error(HttpStatus.NOT_FOUND, "Maker checker approval not found", null);
        }

        makerCheckerApprovalDao.deleteById(id);
        return GenericResponse.success("Maker checker approval deleted successfully.", null);
    }
}
