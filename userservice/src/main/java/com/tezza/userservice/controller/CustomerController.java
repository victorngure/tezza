package com.tezza.userservice.controller;

import com.tezza.userservice.criteria.CustomerCriteria;
import com.tezza.userservice.dto.CustomerDTO;
import com.tezza.userservice.service.CustomerService;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.shared.generic.GenericResponse;
import com.tezza.userservice.shared.pagination.PaginatorUtil;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("")
    public ResponseEntity<?> create(@RequestBody CustomerDTO customerDTO) {
        if (customerDTO.getId() != null) {
            throw new BadRequestException("New customer cannot already have an ID");
        }
        CustomerDTO result = customerService.save(customerDTO);
        return ResponseEntity.ok(GenericResponse.success("Customer saved successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody CustomerDTO customerDTO) {
        if (customerDTO.getId() != null && !id.equals(customerDTO.getId())) {
            throw new BadRequestException("Invalid customer id");
        }
        CustomerDTO result = customerService.update(id, customerDTO);
        return ResponseEntity.ok(GenericResponse.success("Customer updated successfully.", result));
    }

    @GetMapping("")
    public ResponseEntity<?> getAll(CustomerCriteria criteria, @ParameterObject Pageable pageable) {
        Page<CustomerDTO> page = customerService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @GetMapping("/count")
    public ResponseEntity<?> count(CustomerCriteria criteria) {
        HashMap<String, Long> response = new HashMap<>();
        response.put("count", customerService.countByCriteria(criteria));
        return ResponseEntity.ok(GenericResponse.success(null, response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return ResponseEntity.ok(GenericResponse.success(null, customerService.findOne(id)));
    }
}
