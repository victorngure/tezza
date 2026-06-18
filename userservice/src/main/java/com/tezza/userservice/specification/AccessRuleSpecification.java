package com.tezza.userservice.specification;

import com.tezza.userservice.criteria.AccessRuleCriteria;
import com.tezza.userservice.model.AccessRule;
import com.tezza.userservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.tezza.userservice.shared.util.SpecificationFilterUtils.*;

public class AccessRuleSpecification {
    public static Specification<AccessRule> byCriteria(AccessRuleCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<AccessRule> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }

            if (criteria.getActions() != null) {
                addStringFilter(predicates, builder, root.get("actions"), criteria.getActions());
            }

            if (criteria.getModule() != null) {
                addStringFilter(predicates, builder, root.get("module"), criteria.getModule());
            }

            if (criteria.getScope() != null) {
                addStringFilter(predicates, builder, root.get("scope"), criteria.getScope());
            }

            if (criteria.getRoleId() != null) {
                Join<Object, Object> role = root.join("role", JoinType.LEFT);
                addLongFilter(predicates, builder, role.get("id"), criteria.getRoleId());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}

