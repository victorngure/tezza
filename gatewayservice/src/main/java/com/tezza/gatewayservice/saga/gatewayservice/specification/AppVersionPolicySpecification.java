package com.tezza.gatewayservice.saga.gatewayservice.specification;

import com.tezza.gatewayservice.saga.gatewayservice.criteria.AppVersionPolicyCriteria;
import com.tezza.gatewayservice.saga.gatewayservice.model.AppVersionPolicy;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;

import static com.tezza.gatewayservice.shared.generic.GenericSpecification.addGenericFilters;
import static com.tezza.gatewayservice.shared.utils.SpecificationFilterUtils.addIntegerFilter;
import static com.tezza.gatewayservice.shared.utils.SpecificationFilterUtils.addLongFilter;
import static com.tezza.gatewayservice.shared.utils.SpecificationFilterUtils.addStringFilter;

public final class AppVersionPolicySpecification {

    private AppVersionPolicySpecification() {
        //
    }

    public static Specification<AppVersionPolicy> createSpecification(AppVersionPolicyCriteria criteria) {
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
            if (criteria.getPlatform() != null) {
                addStringFilter(predicates, builder, root.get("platform"), criteria.getPlatform());
            }
            if (criteria.getMinimumSupportedBuildNumber() != null) {
                addIntegerFilter(
                        predicates,
                        builder,
                        root.get("minimumSupportedBuildNumber"),
                        criteria.getMinimumSupportedBuildNumber()
                );
            }
            if (criteria.getLatestBuildNumber() != null) {
                addIntegerFilter(predicates, builder, root.get("latestBuildNumber"), criteria.getLatestBuildNumber());
            }
            if (criteria.getUpdateUrl() != null) {
                addStringFilter(predicates, builder, root.get("updateUrl"), criteria.getUpdateUrl());
            }
            if (criteria.getRemarks() != null) {
                addStringFilter(predicates, builder, root.get("remarks"), criteria.getRemarks());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
