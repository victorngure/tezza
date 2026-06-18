package com.mwananchigo.productservice.specification;

import com.mwananchigo.productservice.criteria.ChargeCriteria;
import com.mwananchigo.productservice.model.Charge;
import com.mwananchigo.productservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.mwananchigo.productservice.shared.util.SpecificationFilterUtils.*;

public class ChargeSpecification {
    public static Specification<Charge> byCriteria(ChargeCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<Charge> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getCode() != null) {
                addStringFilter(predicates, builder, root.get("code"), criteria.getCode());
            }
            if (criteria.getDescription() != null) {
                addStringFilter(predicates, builder, root.get("description"), criteria.getDescription());
            }
            if (criteria.getMethod() != null) {
                addStringFilter(predicates, builder, root.get("method"), criteria.getMethod());
            }
            if (criteria.getAmount() != null) {
                addBigDecimalFilter(predicates, builder, root.get("amount"), criteria.getAmount());
            }
            if (criteria.getPercentage() != null) {
                addBigDecimalFilter(predicates, builder, root.get("percentage"), criteria.getPercentage());
            }
            if (criteria.getProductId() != null) {
                addLongFilter(predicates, builder, root.join("product").get("id"), criteria.getProductId());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}