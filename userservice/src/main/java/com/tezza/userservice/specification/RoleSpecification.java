package com.tezza.userservice.specification;

import com.tezza.userservice.criteria.RoleCriteria;
import com.tezza.userservice.model.Role;
import com.tezza.userservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.tezza.userservice.shared.util.SpecificationFilterUtils.*;

public class RoleSpecification {
    public static Specification<Role> byCriteria(RoleCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<Role> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }

            if (criteria.getName() != null) {
                addStringFilter(predicates, builder, root.get("name"), criteria.getName());
            }

            if (criteria.getDescription() != null) {
                addStringFilter(predicates, builder, root.get("description"), criteria.getDescription());
            }

            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
