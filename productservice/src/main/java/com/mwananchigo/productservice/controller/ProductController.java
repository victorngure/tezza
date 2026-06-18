package com.mwananchigo.productservice.controller;

import com.mwananchigo.productservice.dto.ProductDTO;
import com.mwananchigo.productservice.criteria.ProductCriteria;
import com.mwananchigo.productservice.service.ProductService;
import com.mwananchigo.productservice.shared.generic.GenericResponse;
import com.mwananchigo.productservice.shared.pagination.PaginatorUtil;
import org.apache.coyote.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final Logger log = LoggerFactory.getLogger(ProductController.class);

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/sync")
    public ResponseEntity<?> sync() throws BadRequestException {
        log.info("REST request to sync products from external source");
        List<ProductDTO> result = productService.sync();

        return ResponseEntity.ok(GenericResponse.success("Product initialized successfully.", result));
    }

    @PostMapping
    public ResponseEntity<?> createProduct(@RequestBody ProductDTO productDTO) {
        log.info("REST request to save Product : {}", productDTO);
        ProductDTO result = productService.save(productDTO);
        log.info("Product created with id: {}", result.getId());

        return ResponseEntity.ok(GenericResponse.success("Product created successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Long id, @RequestBody ProductDTO productDTO) {
        log.info("REST request to update Product : {}", productDTO);
        ProductDTO result = productService.update(id, productDTO);
        log.info("Product updated with id: {}", result.getId());

        return ResponseEntity.ok(GenericResponse.success("Product updated successfully.", result));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProduct(@PathVariable Long id) {
        log.info("REST request to get Product : {}", id);
        ProductDTO result = productService.findOne(id);
        log.info("Product retrieved: {}", result);

        return ResponseEntity.ok(GenericResponse.success(null, result));
    }

    @GetMapping
    public ResponseEntity<?> getAllProducts(ProductCriteria criteria, @ParameterObject Pageable pageable) {
        log.info("REST request to get Products by criteria: {}", criteria);

        Page<ProductDTO> page = productService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        log.info("REST request to delete Product : {}", id);
        productService.delete(id);
        log.info("Product deleted: {}", id);

        return ResponseEntity.ok(GenericResponse.success("Product deleted successfully.", null));
    }
}