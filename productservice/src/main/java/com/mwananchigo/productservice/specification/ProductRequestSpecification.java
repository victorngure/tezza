package com.mwananchigo.productservice.specification;

import com.mwananchigo.productservice.criteria.ProductRequestCriteria;
import com.mwananchigo.productservice.model.ProductRequest;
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

public class ProductRequestSpecification {
    public static Specification<ProductRequest> byCriteria(ProductRequestCriteria criteria) {
        if( criteria == null) {
            return null;
        }

        return (Root<ProductRequest> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }

            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }

            try {
                return builder.and(predicates.toArray(new Predicate[0]));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        };
    }
}
