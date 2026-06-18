package com.tezza.userservice.controller;

import com.tezza.userservice.criteria.RoleCriteria;
import com.tezza.userservice.dto.RoleDTO;
import com.tezza.userservice.service.RoleService;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.shared.generic.GenericResponse;
import com.tezza.userservice.shared.pagination.PaginatorUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springdoc.core.annotations.ParameterObject;

import java.util.HashMap;

@RestController
@RequestMapping("/api/roles")
public class RoleController {
    private static final Logger log = LoggerFactory.getLogger(RoleController.class);

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping("")
    public ResponseEntity<?> createRole(@RequestBody RoleDTO roleDTO) {
        log.debug("REST request to save Role : {}", roleDTO);

        if (roleDTO.getId() != null) {
            throw new BadRequestException("new role cannot already have an ID");
        }
        RoleDTO role = roleService.save(roleDTO);

        return ResponseEntity.ok(GenericResponse.success("Role saved successfully.", role));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateRole(
            @PathVariable Long id,
            @RequestBody RoleDTO roleDTO
    ) {
        log.debug("REST request to update Role : {}", id);
        if (roleDTO.getId() == null || !id.equals(roleDTO.getId())) {
            throw new BadRequestException("Invalid role id");
        }

        RoleDTO role = roleService.update(roleDTO);
        return ResponseEntity.ok(GenericResponse.success("Role updated successfully.", role));
    }

    @GetMapping("")
    public ResponseEntity<?> getAllRoles(
            RoleCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get Roles by criteria: {}", criteria);
        Page<RoleDTO> page = roleService.findByCriteria(criteria, pageable);

        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @GetMapping("/count")
    public ResponseEntity<?> countRoles(RoleCriteria criteria) {
        log.debug("REST request to count Roles by criteria: {}", criteria);

        Long count = roleService.countByCriteria(criteria);
        HashMap<String, Long> response = new HashMap<>();
        response.put("count", count);

        return ResponseEntity.ok(GenericResponse.success(null, response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getRole(@PathVariable Long id) {
        log.debug("REST request to get Role : {}", id);
        RoleDTO role = roleService.findOne(id);

        return ResponseEntity.ok(GenericResponse.success(null, role));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRole(@PathVariable Long id) {
        log.debug("REST request to delete Role : {}", id);
        roleService.delete(id);

        return ResponseEntity.ok(GenericResponse.success("Role deleted successfully.", null));
    }
}