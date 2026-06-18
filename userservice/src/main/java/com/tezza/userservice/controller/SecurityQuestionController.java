package com.tezza.userservice.controller;

import com.tezza.userservice.criteria.SecurityQuestionCriteria;
import com.tezza.userservice.security.JwtUtil;
import com.tezza.userservice.dto.SecurityQuestionDTO;
import com.tezza.userservice.service.SecurityQuestionService;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.shared.generic.GenericResponse;
import com.tezza.userservice.shared.pagination.PaginatorUtil;
import com.tezza.userservice.shared.util.RetrieveToken;
import jakarta.servlet.http.HttpServletRequest;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/api/security-questions")
public class SecurityQuestionController {
    private final JwtUtil jwtUtil;
    private final SecurityQuestionService securityQuestionService;

    public SecurityQuestionController(JwtUtil jwtUtil, SecurityQuestionService securityQuestionService) {
        this.jwtUtil = jwtUtil;
        this.securityQuestionService = securityQuestionService;
    }

    @PostMapping("")
    public ResponseEntity<?> create(@RequestBody SecurityQuestionDTO securityQuestionDTO) {
        if (securityQuestionDTO.getId() != null) {
            throw new BadRequestException("new security question cannot already have an ID");
        }

        SecurityQuestionDTO result = securityQuestionService.save(securityQuestionDTO);
        return ResponseEntity.ok(GenericResponse.success("Security question saved successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody SecurityQuestionDTO securityQuestionDTO) {
        if (securityQuestionDTO.getId() == null || !id.equals(securityQuestionDTO.getId())) {
            throw new BadRequestException("Invalid security question id");
        }

        SecurityQuestionDTO result = securityQuestionService.update(securityQuestionDTO);
        return ResponseEntity.ok(GenericResponse.success("Security question updated successfully.", result));
    }

    @GetMapping("")
    public ResponseEntity<?> getAll(SecurityQuestionCriteria criteria, @ParameterObject Pageable pageable) {
        Page<SecurityQuestionDTO> page = securityQuestionService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @GetMapping("/count")
    public ResponseEntity<?> count(SecurityQuestionCriteria criteria) {
        Long count = securityQuestionService.countByCriteria(criteria);
        HashMap<String, Long> response = new HashMap<>();
        response.put("count", count);
        return ResponseEntity.ok(GenericResponse.success(null, response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        SecurityQuestionDTO dto = securityQuestionService.findOne(id);
        return ResponseEntity.ok(GenericResponse.success(null, dto));
    }

    @GetMapping("/setup")
    public ResponseEntity<?> getSetupQuestions(HttpServletRequest request) {
        List<SecurityQuestionDTO> questions = securityQuestionService.findSetupQuestions(getUserIdFromToken(request));
        return ResponseEntity.ok(GenericResponse.success(null, questions));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        securityQuestionService.delete(id);
        return ResponseEntity.ok(GenericResponse.success("Security question deleted successfully.", null));
    }

    private Long getUserIdFromToken(HttpServletRequest request) {
        String token = RetrieveToken.getToken(request);
        Long userId = jwtUtil.getUserIdFromToken(token);

        if (userId == null) {
            throw new BadRequestException("Invalid token: cannot extract user ID");
        }

        return userId;
    }
}
