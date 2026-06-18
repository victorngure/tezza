package com.tezza.gatewayservice.saga.gatewayservice.specification;

import com.tezza.gatewayservice.saga.gatewayservice.criteria.MakerCheckerConfigCriteria;
import com.tezza.gatewayservice.saga.gatewayservice.model.MakerCheckerConfig;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;

import static com.tezza.gatewayservice.shared.generic.GenericSpecification.addGenericFilters;
import static com.tezza.gatewayservice.shared.utils.SpecificationFilterUtils.addBooleanFilter;
import static com.tezza.gatewayservice.shared.utils.SpecificationFilterUtils.addIntegerFilter;
import static com.tezza.gatewayservice.shared.utils.SpecificationFilterUtils.addLongFilter;
import static com.tezza.gatewayservice.shared.utils.SpecificationFilterUtils.addStringFilter;

public final class MakerCheckerConfigSpecification {

    private MakerCheckerConfigSpecification() {
        //
    }

    public static Specification<MakerCheckerConfig> createSpecification(MakerCheckerConfigCriteria criteria) {
        return (root, query, builder) -> {
            if (criteria == null) {
                return builder.conjunction();
            }

            if (criteria.getDistinct() != null && query != null) {
                query.distinct(criteria.getDistinct());
            }

            var predicates = new ArrayList<Predicate>();

            addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getOperationKey() != null) {
                addStringFilter(predicates, builder, root.get("operationKey"), criteria.getOperationKey());
            }
            if (criteria.getTotalLevels() != null) {
                addIntegerFilter(predicates, builder, root.get("totalLevels"), criteria.getTotalLevels());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }
            if (criteria.getAllowSameUser() != null) {
                addBooleanFilter(predicates, builder, root.get("allowSameUser"), criteria.getAllowSameUser());
            }
            if (criteria.getAllowMultiplePendingRequestsPerCreator() != null) {
                addBooleanFilter(
                        predicates,
                        builder,
                        root.get("allowMultiplePendingRequestsPerCreator"),
                        criteria.getAllowMultiplePendingRequestsPerCreator()
                );
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
