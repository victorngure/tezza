package com.mwananchigo.productservice.controller;

import com.mwananchigo.productservice.criteria.ProductRequestCriteria;
import com.mwananchigo.productservice.dto.ProductRequestDTO;
import com.mwananchigo.productservice.service.ProductRequestService;
import com.mwananchigo.productservice.shared.generic.GenericResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product-requests")
public class ProductRequestController {
    private static final Logger log = LoggerFactory.getLogger(ProductRequestController.class);

    private final ProductRequestService productRequestService;

    public ProductRequestController(ProductRequestService productRequestService) {
        this.productRequestService = productRequestService;
    }

    @PostMapping
    public ResponseEntity<?> createProductRequest(@RequestBody ProductRequestDTO dto) {
        log.info("REST request to create ProductRequest: {}", dto);
        ProductRequestDTO result = productRequestService.save(dto);

        return ResponseEntity.ok(GenericResponse.success("Product request saved successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProductRequest(
            @PathVariable Long id, @RequestBody ProductRequestDTO dto) {
        log.info("REST request to update ProductRequest with id {}: {}", id, dto);
        ProductRequestDTO result = productRequestService.update(id, dto);

        return ResponseEntity.ok(GenericResponse.success("Product updated saved successfully.", result));
    }

    @GetMapping
    public ResponseEntity<?> getAllProducts(ProductRequestCriteria criteria, @ParameterObject Pageable pageable) {
        log.info("REST request to get ProductRequests by criteria: {}", criteria);

        Page<ProductRequestDTO> list = productRequestService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, list.getContent()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProductRequest(@PathVariable Long id) {
        log.info("REST request to get ProductRequest with id {}", id);
        ProductRequestDTO dto = productRequestService.findOne(id);

        return ResponseEntity.ok(GenericResponse.success(null, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProductRequest(@PathVariable Long id) {
        log.info("REST request to delete ProductRequest with id {}", id);
        productRequestService.delete(id);
        return ResponseEntity.ok(GenericResponse.success("Product request deleted successfully.", null));
    }
}