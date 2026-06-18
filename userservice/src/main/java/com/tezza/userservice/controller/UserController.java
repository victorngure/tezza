package com.tezza.userservice.controller;

import com.tezza.userservice.criteria.UserCriteria;
import com.tezza.userservice.dto.UserDTO;
import com.tezza.userservice.dto.UserProfileDTO;
import com.tezza.userservice.security.JwtUtil;
import com.tezza.userservice.service.UserService;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.shared.generic.GenericResponse;
import com.tezza.userservice.shared.pagination.PaginatorUtil;
import com.tezza.userservice.shared.util.RetrieveToken;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    private final JwtUtil jwtUtil;

    private final UserService userService;

    public UserController(
            JwtUtil jwtUtil,
            UserService userService) {
        this.jwtUtil = jwtUtil;
        this.userService = userService;
    }

    @PostMapping("")
    public ResponseEntity<?> save(@RequestBody UserDTO userDTO) {
        log.debug("REST request to save User : {}", userDTO);

        UserDTO user = userService.createCustomer(userDTO);
        return ResponseEntity.ok(GenericResponse.success(null, user));
    }

    @PostMapping("/admin")
    public ResponseEntity<?> saveAdmin(@RequestBody UserDTO userDTO) {
        log.debug("REST request to save User : {}", userDTO);

        UserDTO user = userService.createAdmin(userDTO);
        return ResponseEntity.ok(GenericResponse.success("User saved successfully.", user));
    }

    @PutMapping("/{id}/details")
    public ResponseEntity<?> updateDetails(
            @PathVariable Long id,
            @RequestBody UserDTO userDTO,
            HttpServletRequest request
    ) {
        log.debug("REST request to update user details : {}", id);
        Long userId = getUserIdFromToken(request);

        UserDTO user = userService.updateDetails(id, userDTO, userId);
        return ResponseEntity.ok(GenericResponse.success("User saved successfully.", user));
    }

    @PutMapping("/{id}/unblock")
    public ResponseEntity<?> unblock(
            @PathVariable Long id,
            HttpServletRequest request
    ) {
        log.debug("REST request to unblock User : {}", id);
        Long userId = getUserIdFromToken(request);

        UserDTO user = userService.unblockUser(id, userId);
        return ResponseEntity.ok(GenericResponse.success("User unblocked successfully.", user));
    }

    @PutMapping("/{id}/loan-application")
    public ResponseEntity<?> updateCanApplyLoan(
            @PathVariable Long id,
            @RequestBody UserDTO requestBody,
            HttpServletRequest request
    ) {
        log.debug("REST request to update canApplyLoan for User : {}", id);
        Long userId = getUserIdFromToken(request);

        UserDTO user = userService.updateCanApplyLoan(id, requestBody.getCanApplyLoan(), userId);
        return ResponseEntity.ok(GenericResponse.success("User loan application status updated successfully.", user));
    }

    @PutMapping("/{id}/activation")
    public ResponseEntity<?> updateActivationStatus(
            @PathVariable Long id,
            @RequestBody UserDTO requestBody,
            HttpServletRequest request
    ) {
        log.debug("REST request to update activation status for User : {}", id);
        Long userId = getUserIdFromToken(request);

        UserDTO user = userService.updateActivationStatus(id, requestBody.getStatus(), userId);
        return ResponseEntity.ok(GenericResponse.success("User activation status updated successfully.", user));
    }

    @PutMapping("/deactivation")
    public ResponseEntity<?> deactivateUser(HttpServletRequest request) {
        log.debug("REST request to deactivate authenticated user");
        Long userId = getUserIdFromToken(request);

        UserDTO user = userService.deactivateUser(userId);
        return ResponseEntity.ok(GenericResponse.success("User deactivated successfully.", user));
    }

    @PutMapping("/{id}/password")
    public ResponseEntity<?> updatePassword(
            @PathVariable Long id,
            @RequestBody UserDTO requestBody,
            HttpServletRequest request
    ) {
        log.debug("REST request to update password/resetPassword for User : {}", id);
        Long userId = getUserIdFromToken(request);

        UserDTO user = userService.updatePassword(id, requestBody.getPassword(), userId);
        return ResponseEntity.ok(GenericResponse.success("User password details updated successfully.", user));
    }

    public Long getUserIdFromToken(HttpServletRequest request) {
        String token = RetrieveToken.getToken(request);
        Long userId = jwtUtil.getUserIdFromToken(token);

        if (userId == null) {
            log.error("Could not extract user ID from token");
            throw new BadRequestException("Invalid token: cannot extract user ID");
        }
        return userId;
    }

    @GetMapping("")
    public ResponseEntity<?> getAll(
            UserCriteria criteria,
            @ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get Users by criteria: {}", criteria);
        Page<UserDTO> users = userService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(users)));
    }

    @GetMapping("/count")
    public ResponseEntity<?> count(UserCriteria criteria) {
        log.debug("REST request to count users by criteria: {}", criteria);
        Long count = userService.countByCriteria(criteria);

        HashMap<String, Long> response = new HashMap<>();
        response.put("count", count);

        return ResponseEntity.ok(GenericResponse.success(null, response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getSingle(@PathVariable Long id, HttpServletRequest request) {
        log.debug("REST request to get User : {}", id);

        Long userId = getUserIdFromToken(request);
        UserDTO user = userService.findOne(id, userId);

        return ResponseEntity.ok(GenericResponse.success(null, user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        log.debug("REST request to delete User : {}", id);
        userService.delete(id);

        return ResponseEntity.ok(GenericResponse.success("User deleted successfully.", null));
    }

    @GetMapping("/{nationalId}/profile")
    public ResponseEntity<?> getUserDetails(@PathVariable String nationalId, HttpServletRequest request) {

        log.debug("REST request to get User Profile : {}", nationalId);

        String token = RetrieveToken.getToken(request);

        if(token == null || token.isEmpty()) {
            log.info("Unable to retrieve token.");
            throw new BadRequestException("Authorization token is missing");
        }

        UserProfileDTO userDetails = userService.getUserProfile(nationalId, token);
        return ResponseEntity.ok(GenericResponse.success(null, userDetails));
    }
}
