package com.tezza.userservice.controller;

import com.tezza.userservice.criteria.UserSecurityQuestionCriteria;
import com.tezza.userservice.security.JwtUtil;
import com.tezza.userservice.dto.PasswordResetRequestDTO;
import com.tezza.userservice.dto.SecurityQuestionDTO;
import com.tezza.userservice.dto.UserSecurityQuestionDTO;
import com.tezza.userservice.dto.UserSecurityQuestionValidationDTO;
import com.tezza.userservice.service.UserSecurityQuestionService;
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
@RequestMapping("/api/user-security-questions")
public class UserSecurityQuestionController {
    private final JwtUtil jwtUtil;
    private final UserSecurityQuestionService userSecurityQuestionService;

    public UserSecurityQuestionController(JwtUtil jwtUtil, UserSecurityQuestionService userSecurityQuestionService) {
        this.jwtUtil = jwtUtil;
        this.userSecurityQuestionService = userSecurityQuestionService;
    }

    @PostMapping("")
    public ResponseEntity<?> create(@RequestBody List<UserSecurityQuestionDTO> userSecurityQuestionDTOs, HttpServletRequest request) {
        Long userId = getUserIdFromToken(request);

        for (UserSecurityQuestionDTO userSecurityQuestionDTO : userSecurityQuestionDTOs) {
            if (userSecurityQuestionDTO.getId() != null) {
                throw new BadRequestException("new user security question cannot already have an ID");
            }
        }

        List<UserSecurityQuestionDTO> result = userSecurityQuestionService.save(userSecurityQuestionDTOs, userId);
        return ResponseEntity.ok(GenericResponse.success("User security questions saved successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody UserSecurityQuestionDTO userSecurityQuestionDTO) {
        if (userSecurityQuestionDTO.getId() == null || !id.equals(userSecurityQuestionDTO.getId())) {
            throw new BadRequestException("Invalid user security question id");
        }

        UserSecurityQuestionDTO result = userSecurityQuestionService.update(userSecurityQuestionDTO);
        return ResponseEntity.ok(GenericResponse.success("User security question updated successfully.", result));
    }

    @GetMapping("")
    public ResponseEntity<?> getAll(UserSecurityQuestionCriteria criteria, @ParameterObject Pageable pageable) {
        Page<UserSecurityQuestionDTO> page = userSecurityQuestionService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @GetMapping("/count")
    public ResponseEntity<?> count(UserSecurityQuestionCriteria criteria) {
        Long count = userSecurityQuestionService.countByCriteria(criteria);
        HashMap<String, Long> response = new HashMap<>();
        response.put("count", count);
        return ResponseEntity.ok(GenericResponse.success(null, response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        UserSecurityQuestionDTO dto = userSecurityQuestionService.findOne(id);
        return ResponseEntity.ok(GenericResponse.success(null, dto));
    }

    @GetMapping("/configured-for-reset")
    public ResponseEntity<?> getForPasswordReset(@RequestParam String username) {
        List<SecurityQuestionDTO> dtos = userSecurityQuestionService.findForPasswordReset(username);
        return ResponseEntity.ok(GenericResponse.success(null, dtos));
    }

    @PostMapping("/validate-for-reset")
    public ResponseEntity<?> validateForPasswordReset(@RequestParam String username,
                                                      @RequestBody List<UserSecurityQuestionValidationDTO> request) {
        PasswordResetRequestDTO result = userSecurityQuestionService.validateForPasswordReset(username, request);
        return ResponseEntity.ok(GenericResponse.success("Security questions validated successfully.", result));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        userSecurityQuestionService.delete(id);
        return ResponseEntity.ok(GenericResponse.success("User security question deleted successfully.", null));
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
