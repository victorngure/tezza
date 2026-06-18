package com.tezza.userservice.controller;

import com.tezza.userservice.criteria.CollateralCriteria;
import com.tezza.userservice.dto.CollateralDTO;
import com.tezza.userservice.service.CollateralService;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.shared.generic.GenericResponse;
import com.tezza.userservice.shared.pagination.PaginatorUtil;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/collaterals")
public class CollateralController {

    private final CollateralService collateralService;

    public CollateralController(CollateralService collateralService) {
        this.collateralService = collateralService;
    }

    @PostMapping
    public ResponseEntity<?> createCollateral(@Valid @RequestBody CollateralDTO collateralDTO) {
        CollateralDTO result = collateralService.save(collateralDTO);
        return ResponseEntity.ok(GenericResponse.success("Collateral saved successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCollateral(
            @PathVariable Long id,
            @Valid @RequestBody CollateralDTO collateralDTO) {
        collateralDTO.setId(id);
        CollateralDTO result = collateralService.update(collateralDTO);

        return ResponseEntity.ok(GenericResponse.success("Collateral updated successfully.", result));
    }

    @GetMapping
    public ResponseEntity<?> getAllCollaterals(
            CollateralCriteria criteria,
            @PageableDefault Pageable pageable) {
        Page<CollateralDTO> page = collateralService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCollateral(@PathVariable Long id) {
        CollateralDTO collateralDTO = collateralService.findOne(id)
                .orElseThrow(() -> new BadRequestException("Collateral not found with id " + id));
        return ResponseEntity.ok(GenericResponse.success(null, collateralDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCollateral(@PathVariable Long id) {
        collateralService.delete(id);
        return ResponseEntity.ok(GenericResponse.success("Collateral deleted successfully.", null));
    }
}