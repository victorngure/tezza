package com.tezza.userservice.specification;

import com.tezza.userservice.criteria.LeadCriteria;
import com.tezza.userservice.model.Lead;
import com.tezza.userservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.tezza.userservice.shared.util.SpecificationFilterUtils.addLongFilter;
import static com.tezza.userservice.shared.util.SpecificationFilterUtils.addStringFilter;

public class LeadSpecification {
    public static Specification<Lead> byCriteria(LeadCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<Lead> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getFullNames() != null) {
                addStringFilter(predicates, builder, root.get("fullNames"), criteria.getFullNames());
            }
            if (criteria.getNationalId() != null) {
                addStringFilter(predicates, builder, root.get("nationalId"), criteria.getNationalId());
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

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
