package com.tezza.userservice.specification;

import com.tezza.userservice.criteria.OnboardingCriteria;
import com.tezza.userservice.model.Onboarding;
import com.tezza.userservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.tezza.userservice.shared.util.SpecificationFilterUtils.*;

public class OnboardingSpecification {
    public static Specification<Onboarding> byCriteria(OnboardingCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<Onboarding> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getPhoneNumber() != null) {
                addStringFilter(predicates, builder, root.get("phoneNumber"), criteria.getPhoneNumber());
            }
            if (criteria.getNationalId() != null) {
                addStringFilter(predicates, builder, root.get("nationalId"), criteria.getNationalId());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }
            if (criteria.getBranch() != null) {
                addStringFilter(predicates, builder, root.get("branch"), criteria.getBranch());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
