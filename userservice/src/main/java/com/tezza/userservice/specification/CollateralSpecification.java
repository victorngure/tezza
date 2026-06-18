package com.tezza.userservice.specification;

import com.tezza.userservice.criteria.CollateralCriteria;
import com.tezza.userservice.model.Collateral;
import com.tezza.userservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.tezza.userservice.shared.util.SpecificationFilterUtils.*;

public class CollateralSpecification {
    public static Specification<Collateral> byCriteria(CollateralCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<Collateral> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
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
            if (criteria.getCollateralNumber() != null) {
                addStringFilter(predicates, builder, root.get("collateralNumber"), criteria.getCollateralNumber());
            }
            if (criteria.getCollateralType() != null) {
                addStringFilter(predicates, builder, root.get("collateralType"), criteria.getCollateralType());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }
            if (criteria.getLocation() != null) {
                addStringFilter(predicates, builder, root.get("location"), criteria.getLocation());
            }
            if (criteria.getIsDefault() != null) {
                addBooleanFilter(predicates, builder, root.get("isDefault"), criteria.getIsDefault());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}