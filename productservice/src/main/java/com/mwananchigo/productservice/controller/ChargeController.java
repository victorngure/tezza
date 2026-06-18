package com.mwananchigo.productservice.controller;

import com.mwananchigo.productservice.dto.ChargeDTO;
import com.mwananchigo.productservice.criteria.ChargeCriteria;
import com.mwananchigo.productservice.service.ChargeService;
import com.mwananchigo.productservice.shared.generic.GenericResponse;
import com.mwananchigo.productservice.shared.pagination.PaginatorUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/charges")
public class ChargeController {
    private final Logger log = LoggerFactory.getLogger(ChargeController.class);

    private final ChargeService chargeService;

    public ChargeController(ChargeService chargeService) {
        this.chargeService = chargeService;
    }

    @PostMapping
    public ResponseEntity<?> createCharge(@RequestBody ChargeDTO chargeDTO) {
        log.info("REST request to save Charge : {}", chargeDTO);
        ChargeDTO result = chargeService.save(chargeDTO);
        log.info("Charge created with id: {}", result.getId());
        return ResponseEntity.ok(GenericResponse.success("Charge created successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCharge(@PathVariable Long id, @RequestBody ChargeDTO chargeDTO) {
        log.info("REST request to update Charge : {}", chargeDTO);
        ChargeDTO result = chargeService.update(id, chargeDTO);
        log.info("Charge updated with id: {}", result.getId());
        return ResponseEntity.ok(GenericResponse.success("Charge updated successfully.", result));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCharge(@PathVariable Long id) {
        log.info("REST request to get Charge : {}", id);
        ChargeDTO result = chargeService.findOne(id);
        log.info("Charge retrieved: {}", result);
        return ResponseEntity.ok(GenericResponse.success(null, result));
    }

    @GetMapping
    public ResponseEntity<?> getAllCharges(ChargeCriteria criteria, @ParameterObject Pageable pageable) {
        log.info("REST request to get Charges by criteria: {}", criteria);
        Page<ChargeDTO> list = chargeService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(list)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCharge(@PathVariable Long id) {
        log.info("REST request to delete Charge : {}", id);
        chargeService.delete(id);
        log.info("Charge deleted: {}", id);
        return ResponseEntity.ok(GenericResponse.success("Charge deleted successfully.", null));
    }
}