package com.tezza.userservice.controller;

import com.tezza.userservice.criteria.CollateralRequestCriteria;
import com.tezza.userservice.dto.CollateralRequestDTO;
import com.tezza.userservice.service.CollateralRequestService;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.shared.generic.GenericResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/collateral-request")
public class CollateralRequestController {

    private final CollateralRequestService collateralRequestService;

    public CollateralRequestController(CollateralRequestService collateralRequestService) {
        this.collateralRequestService = collateralRequestService;
    }

    @PostMapping
    public ResponseEntity<?> createCollateralRequest(@Valid @RequestBody CollateralRequestDTO collateralRequestDTO) {
        ResponseEntity<?> result = collateralRequestService.save(collateralRequestDTO);
        return ResponseEntity.ok(GenericResponse.success("Collateral request saved successfully.", result.getBody()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCollateralRequest(
            @PathVariable Long id,
            @Valid @RequestBody CollateralRequestDTO collateralRequestDTO) {
        collateralRequestDTO.setId(id);
        CollateralRequestDTO result = collateralRequestService.update(collateralRequestDTO);
        return ResponseEntity.ok(GenericResponse.success("Collateral request updated successfully.", result));
    }

    @GetMapping
    public ResponseEntity<?> getAllCollateralRequests(
            CollateralRequestCriteria criteria,
            @PageableDefault Pageable pageable) {
        Page<CollateralRequestDTO> page = collateralRequestService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, page.getContent()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCollateralRequest(@PathVariable Long id) {
        CollateralRequestDTO dto = collateralRequestService.findOne(id)
                .orElseThrow(() -> new BadRequestException("Collateral request not found with id " + id));
        return ResponseEntity.ok(GenericResponse.success(null, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCollateralRequest(@PathVariable Long id) {
        collateralRequestService.delete(id);
        return ResponseEntity.ok(GenericResponse.success("Collateral request deleted successfully.", null));
    }
}