package com.mwananchigo.productservice.service;

import com.mwananchigo.productservice.dao.ProductDao;
import com.mwananchigo.productservice.dto.ProductDTO;
import com.mwananchigo.productservice.criteria.ProductCriteria;
import com.mwananchigo.productservice.dto.ProductRequestDTO;
import com.mwananchigo.productservice.model.Product;
import com.mwananchigo.productservice.mapper.ProductMapper;
import com.mwananchigo.productservice.shared.constants.Constants;
import com.mwananchigo.productservice.specification.ProductSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.apache.coyote.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductService {
    private final Logger log = LoggerFactory.getLogger(ProductService.class);

    private final ProductDao productDao;
    private final ProductMapper productMapper;
    private final ProductRequestService productRequestService;

    public ProductService(
            ProductDao productDao,
            ProductMapper productMapper,
            ProductRequestService productRequestService) {
        this.productDao = productDao;
        this.productMapper = productMapper;
        this.productRequestService = productRequestService;
    }

    public List<ProductDTO> sync() throws BadRequestException {
        log.debug("Sync Products");

        List<ProductDTO> productDTOS = productRequestService.initialize();
        return bulkSave(productDTOS);
    }

    @Transactional
    public List<ProductDTO> bulkSave(List<ProductDTO> productDTOs) {
        log.debug("bulkSave productDTOs: {}", productDTOs);

        if(productDTOs == null || productDTOs.isEmpty()) {
            log.warn("No products to save.");
            return new ArrayList<>();
        }

        List<ProductDTO> result = new ArrayList<>();

        for (ProductDTO dto : productDTOs) {
            Optional<Product> existing = productDao.findByProductCode(dto.getProductCode());



            Product entity;
            if (existing.isPresent()) {
                entity = productMapper.toEntity(dto);
                entity.setId(existing.get().getId());
                entity.setProductType(existing.get().getProductType());
            } else {
                entity = productMapper.toEntity(dto);
            }

            BigDecimal interestRate = dto.getInterestRate();
            if (interestRate != null && interestRate.compareTo(BigDecimal.ZERO) > 0) {
                log.warn("Negative interest rate for product code {}: {}", dto.getProductCode(), interestRate);
                BigDecimal monthlyInterestRate = interestRate.divide(BigDecimal.valueOf(12), 10, BigDecimal.ROUND_HALF_UP);
                entity.setInterestRate(monthlyInterestRate);
            }

            Product saved = productDao.save(entity);
            result.add(productMapper.toDto(saved));
        }

        return result;
    }

    public ProductDTO save(ProductDTO productDTO) {
        log.debug("Request to save Product : {}", productDTO);
        Product product = productMapper.toEntity(productDTO);
        product = productDao.save(product);
        log.info("Product saved with id: {}", product.getId());
        return productMapper.toDto(product);
    }

    public ProductDTO update(Long id, ProductDTO productDTO) {
        if(id == null) {
            log.warn("id is null");
            throw new IllegalArgumentException("Product ID must not be null for update.");
        }

        log.debug("Request to update Product : {}", productDTO);
        if(!productDao.existsById(id)) {
            log.info("Product not found with id : {}", id);
            throw new EntityNotFoundException("Product not found with id: " + id);
        }

        Product product = productMapper.toEntity(productDTO);
        product = productDao.save(product);

        return productMapper.toDto(product);
    }

    @Transactional(readOnly = true)
    public ProductDTO findOne(Long id) {
        log.debug("Request to get Product : {}", id);
        Product product = productDao.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Product not found"));
        log.info("Product found: {}", product);
        return productMapper.toDto(product);
    }

    @Transactional(readOnly = true)
    public Page<ProductDTO> findByCriteria(ProductCriteria criteria, Pageable pageable) {
        log.debug("Request to get Products by criteria: {}", criteria);

        Specification<Product> specification = ProductSpecification.byCriteria(criteria);
        return productDao.findAll(specification, pageable)
                .map(productMapper::toDto);
    }

    public void delete(Long id) {
        log.debug("Request to delete Product : {}", id);
        productDao.deleteById(id);
        log.info("Product deleted: {}", id);
    }
}