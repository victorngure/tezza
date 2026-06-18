package com.mwananchigo.productservice.specification;

import com.mwananchigo.productservice.criteria.ChargeRequestCriteria;
import com.mwananchigo.productservice.model.ChargeRequest;
import com.mwananchigo.productservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.mwananchigo.productservice.shared.util.SpecificationFilterUtils.addLongFilter;
import static com.mwananchigo.productservice.shared.util.SpecificationFilterUtils.addStringFilter;

public class ChargeRequestSpecification {
    public static Specification<ChargeRequest> byCriteria(ChargeRequestCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<ChargeRequest> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getProductCode() != null) {
                addStringFilter(predicates, builder, root.get("productCode"), criteria.getProductCode());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}