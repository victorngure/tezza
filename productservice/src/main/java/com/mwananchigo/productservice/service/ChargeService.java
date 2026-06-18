package com.mwananchigo.productservice.service;

import com.mwananchigo.productservice.criteria.ChargeCriteria;
import com.mwananchigo.productservice.dao.ChargeDao;
import com.mwananchigo.productservice.dao.ProductDao;
import com.mwananchigo.productservice.dto.ChargeDTO;
import com.mwananchigo.productservice.dto.ProductDTO;
import com.mwananchigo.productservice.dynamics.response.ChargeResponseBuilder;
import com.mwananchigo.productservice.mapper.ChargeMapper;
import com.mwananchigo.productservice.model.Charge;
import com.mwananchigo.productservice.model.Product;
import com.mwananchigo.productservice.specification.ChargeSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.apache.coyote.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class ChargeService {
    private final Logger log = LoggerFactory.getLogger(ChargeService.class);

    private final ChargeDao chargeDao;
    private final ProductDao productDao;
    private final ChargeMapper chargeMapper;

    public ChargeService(
            ChargeDao chargeDao,
            ProductDao productDao,
            ChargeMapper chargeMapper,
            ChargeResponseBuilder chargeResponseBuilder) {
        this.chargeDao = chargeDao;
        this.productDao = productDao;
        this.chargeMapper = chargeMapper;
    }

    public ChargeDTO save(ChargeDTO chargeDTO) {
        log.debug("Request to save Charge : {}", chargeDTO);
        Charge charge = chargeMapper.toEntity(chargeDTO);
        charge = chargeDao.save(charge);
        log.info("Charge saved with id: {}", charge.getId());
        return chargeMapper.toDto(charge);
    }

    @Transactional
    public List<ChargeDTO> bulkSave(List<ChargeDTO> chargeDTOS, String productCode) throws BadRequestException {
        log.debug("bulkSave chargeDTOS: {}", chargeDTOS);

        Product product = productDao.findByProductCode(productCode)
                .orElseThrow(() -> new BadRequestException("Product not found with code: " + productCode));

        chargeDao.deleteAllByProductProductCode(productCode);

        if (chargeDTOS == null || chargeDTOS.isEmpty()) {
            return new ArrayList<>();
        }

        List<ChargeDTO> result = new ArrayList<>();
        for (ChargeDTO dto : chargeDTOS) {
            Charge entity = chargeMapper.toEntity(dto);
            entity.setProduct(product);
            Charge saved = chargeDao.save(entity);
            result.add(chargeMapper.toDto(saved));
        }

        return result;
    }

    public ChargeDTO update(Long id, ChargeDTO chargeDTO) {
        if (id == null) {
            log.warn("id is null");
            throw new IllegalArgumentException("Charge ID must not be null for update.");
        }

        log.debug("Request to update Charge : {}", chargeDTO);
        if (!chargeDao.existsById(id)) {
            log.info("Charge not found with id : {}", id);
            throw new EntityNotFoundException("Charge not found with id: " + id);
        }
        Charge charge = chargeMapper.toEntity(chargeDTO);
        charge = chargeDao.save(charge);
        return chargeMapper.toDto(charge);
    }

    @Transactional(readOnly = true)
    public ChargeDTO findOne(Long id) {
        log.debug("Request to get Charge : {}", id);
        Charge charge = chargeDao.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Charge not found"));
        log.info("Charge found: {}", charge);
        return chargeMapper.toDto(charge);
    }

    @Transactional(readOnly = true)
    public Page<ChargeDTO> findByCriteria(ChargeCriteria criteria, Pageable pageable) {
        log.debug("Request to get Charges by criteria: {}", criteria);
        Specification<Charge> specification = ChargeSpecification.byCriteria(criteria);
        return chargeDao.findAll(specification, pageable)
                .map(chargeMapper::toDto);
    }

    public void delete(Long id) {
        log.debug("Request to delete Charge : {}", id);
        chargeDao.deleteById(id);
        log.info("Charge deleted: {}", id);
    }
}
