package com.tezza.userservice.specification;

import com.tezza.userservice.criteria.SecurityQuestionCriteria;
import com.tezza.userservice.model.SecurityQuestion;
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

public class SecurityQuestionSpecification {
    public static Specification<SecurityQuestion> byCriteria(SecurityQuestionCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<SecurityQuestion> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getQuestion() != null) {
                addStringFilter(predicates, builder, root.get("question"), criteria.getQuestion());
            }
            if (criteria.getUserType() != null) {
                addStringFilter(predicates, builder, root.get("userType"), criteria.getUserType());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
