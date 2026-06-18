package com.tezza.userservice.specification;

import com.tezza.userservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;
import com.tezza.userservice.criteria.UserCriteria;
import com.tezza.userservice.model.User;

import java.util.ArrayList;
import java.util.List;

import static com.tezza.userservice.shared.util.SpecificationFilterUtils.*;

public class UserSpecification {
    public static Specification<User> byCriteria(UserCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<User> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getUserId() != null) {
                addStringFilter(predicates, builder, root.get("userId"), criteria.getUserId());
            }
            if (criteria.getExternalUserId() != null) {
                addStringFilter(predicates, builder, root.get("externalUserId"), criteria.getExternalUserId());
            }
            if (criteria.getFullNames() != null) {
                addStringFilter(predicates, builder, root.get("fullNames"), criteria.getFullNames());
            }
            if (criteria.getUsername() != null) {
                addStringFilter(predicates, builder, root.get("username"), criteria.getUsername());
            }
            if (criteria.getEmail() != null) {
                addStringFilter(predicates, builder, root.get("email"), criteria.getEmail());
            }
            if (criteria.getPhoneNumber() != null) {
                addStringFilter(predicates, builder, root.get("phoneNumber"), criteria.getPhoneNumber());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }
            if (criteria.getExternalStatus() != null) {
                addStringFilter(predicates, builder, root.get("externalStatus"), criteria.getExternalStatus());
            }
            if (criteria.getNationalId() != null) {
                addStringFilter(predicates, builder, root.get("nationalId"), criteria.getNationalId());
            }
            if (criteria.getUserType() != null) {
                addStringFilter(predicates, builder, root.get("userType"), criteria.getUserType());
            }
            if (criteria.getBranch() != null) {
                addStringFilter(predicates, builder, root.get("branch"), criteria.getBranch());
            }
            if (criteria.getTokenVersion() != null) {
                addIntegerFilter(predicates, builder, root.get("tokenVersion"), criteria.getTokenVersion());
            }
            if (criteria.getCanApplyLoan() != null) {
                addBooleanFilter(predicates, builder, root.get("canApplyLoan"), criteria.getCanApplyLoan());
            }
            if (criteria.getSecurityQuestionAttempts() != null) {
                addIntegerFilter(predicates, builder, root.get("securityQuestionAttempts"), criteria.getSecurityQuestionAttempts());
            }
            if (criteria.getTotpEnabled() != null) {
                addBooleanFilter(predicates, builder, root.get("totpEnabled"), criteria.getTotpEnabled());
            }
            if (criteria.getTotpEnabledAt() != null) {
                addInstantDateFilter(predicates, builder, root.get("totpEnabledAt"), criteria.getTotpEnabledAt());
            }
            if (criteria.getTotpFailedAttempts() != null) {
                addIntegerFilter(predicates, builder, root.get("totpFailedAttempts"), criteria.getTotpFailedAttempts());
            }
            if (criteria.getTotpLockedUntil() != null) {
                addInstantDateFilter(predicates, builder, root.get("totpLockedUntil"), criteria.getTotpLockedUntil());
            }
            if (criteria.getRoleId() != null) {
                addLongFilter(predicates, builder, root.get("roleId"), criteria.getRoleId());
            }

            try {
                return builder.and(predicates.toArray(new Predicate[0]));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        };
    }
}
