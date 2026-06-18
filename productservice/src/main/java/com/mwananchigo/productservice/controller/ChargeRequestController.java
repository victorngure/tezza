package com.mwananchigo.productservice.controller;

import com.mwananchigo.productservice.criteria.ChargeRequestCriteria;
import com.mwananchigo.productservice.dto.ChargeDTO;
import com.mwananchigo.productservice.dto.ChargeRequestDTO;
import com.mwananchigo.productservice.service.ChargeRequestService;
import com.mwananchigo.productservice.shared.generic.GenericResponse;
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
@RequestMapping("/api/charge-requests")
public class ChargeRequestController {
    private final Logger log = LoggerFactory.getLogger(ChargeRequestController.class);

    private final ChargeRequestService chargeRequestService;

    public ChargeRequestController(ChargeRequestService chargeRequestService) {
        this.chargeRequestService = chargeRequestService;
    }

    @PostMapping
    public ResponseEntity<?> createChargesRequest(@RequestBody ChargeRequestDTO chargesRequestDTO) throws BadRequestException {
        log.info("REST request to save ChargesRequest : {}", chargesRequestDTO);
        List<ChargeDTO> result = chargeRequestService.save(chargesRequestDTO);

        return ResponseEntity.ok(GenericResponse.success("ChargesRequest created successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateChargesRequest(@PathVariable Long id, @RequestBody ChargeRequestDTO chargesRequestDTO) {
        log.info("REST request to update ChargesRequest : {}", chargesRequestDTO);
        ChargeRequestDTO result = chargeRequestService.update(id, chargesRequestDTO);
        log.info("ChargesRequest updated with id: {}", result.getId());
        return ResponseEntity.ok(GenericResponse.success("ChargesRequest updated successfully.", result));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getChargesRequest(@PathVariable Long id) {
        log.info("REST request to get ChargesRequest : {}", id);
        ChargeRequestDTO result = chargeRequestService.findOne(id);
        log.info("ChargesRequest retrieved: {}", result);
        return ResponseEntity.ok(GenericResponse.success(null, result));
    }

    @GetMapping
    public ResponseEntity<?> getAllChargesRequests(ChargeRequestCriteria criteria, @ParameterObject Pageable pageable) {
        log.info("REST request to get ChargesRequests by criteria: {}", criteria);
        Page<ChargeRequestDTO> list = chargeRequestService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, list.getContent()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteChargesRequest(@PathVariable Long id) {
        log.info("REST request to delete ChargesRequest : {}", id);
        chargeRequestService.delete(id);
        log.info("ChargesRequest deleted: {}", id);
        return ResponseEntity.ok(GenericResponse.success("ChargesRequest deleted successfully.", null));
    }
}