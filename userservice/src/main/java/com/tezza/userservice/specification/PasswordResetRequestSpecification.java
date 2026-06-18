package com.tezza.userservice.specification;

import com.tezza.userservice.criteria.PasswordResetRequestCriteria;
import com.tezza.userservice.model.PasswordResetRequest;
import com.tezza.userservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.tezza.userservice.shared.util.SpecificationFilterUtils.addBooleanFilter;
import static com.tezza.userservice.shared.util.SpecificationFilterUtils.addLongFilter;
import static com.tezza.userservice.shared.util.SpecificationFilterUtils.addStringFilter;

public class PasswordResetRequestSpecification {
    public static Specification<PasswordResetRequest> byCriteria(PasswordResetRequestCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<PasswordResetRequest> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getUserId() != null) {
                addLongFilter(predicates, builder, root.get("user").get("id"), criteria.getUserId());
            }
            if (criteria.getUsername() != null) {
                addStringFilter(predicates, builder, root.get("username"), criteria.getUsername());
            }
            if (criteria.getFullNames() != null) {
                addStringFilter(predicates, builder, root.get("fullNames"), criteria.getFullNames());
            }
            if (criteria.getUserType() != null) {
                addStringFilter(predicates, builder, root.get("userType"), criteria.getUserType());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }
            if (criteria.getOtpVerified() != null) {
                addBooleanFilter(predicates, builder, root.get("otpVerified"), criteria.getOtpVerified());
            }
            if (criteria.getSecurityQuestionsVerified() != null) {
                addBooleanFilter(predicates, builder, root.get("securityQuestionsVerified"), criteria.getSecurityQuestionsVerified());
            }
            if (criteria.getRemarks() != null) {
                addStringFilter(predicates, builder, root.get("remarks"), criteria.getRemarks());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
