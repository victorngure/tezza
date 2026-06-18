package com.tezza.userservice.controller;

import com.tezza.userservice.criteria.PasswordResetRequestCriteria;
import com.tezza.userservice.dto.PasswordResetRequestDTO;
import com.tezza.userservice.service.PasswordResetRequestService;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.shared.generic.GenericResponse;
import com.tezza.userservice.shared.pagination.PaginatorUtil;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
@RequestMapping("/api/password-reset-requests")
public class PasswordResetRequestController {
    private final PasswordResetRequestService passwordResetRequestService;

    public PasswordResetRequestController(PasswordResetRequestService passwordResetRequestService) {
        this.passwordResetRequestService = passwordResetRequestService;
    }

    @PostMapping("")
    public ResponseEntity<?> create(@RequestBody PasswordResetRequestDTO passwordResetRequestDTO) {
        if (passwordResetRequestDTO.getId() != null) {
            throw new BadRequestException("new password reset request cannot already have an ID");
        }

        PasswordResetRequestDTO result = passwordResetRequestService.save(passwordResetRequestDTO);
        return ResponseEntity.ok(GenericResponse.success("Password reset request saved successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody PasswordResetRequestDTO passwordResetRequestDTO) {
        if (passwordResetRequestDTO.getId() == null || !id.equals(passwordResetRequestDTO.getId())) {
            throw new BadRequestException("Invalid password reset request id");
        }

        PasswordResetRequestDTO result = passwordResetRequestService.update(passwordResetRequestDTO);
        return ResponseEntity.ok(GenericResponse.success("Password reset request updated successfully.", result));
    }

    @GetMapping("")
    public ResponseEntity<?> getAll(PasswordResetRequestCriteria criteria, @ParameterObject Pageable pageable) {
        Page<PasswordResetRequestDTO> page = passwordResetRequestService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @GetMapping("/count")
    public ResponseEntity<?> count(PasswordResetRequestCriteria criteria) {
        Long count = passwordResetRequestService.countByCriteria(criteria);
        HashMap<String, Long> response = new HashMap<>();
        response.put("count", count);
        return ResponseEntity.ok(GenericResponse.success(null, response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        PasswordResetRequestDTO dto = passwordResetRequestService.findOne(id);
        return ResponseEntity.ok(GenericResponse.success(null, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        passwordResetRequestService.delete(id);
        return ResponseEntity.ok(GenericResponse.success("Password reset request deleted successfully.", null));
    }
}
