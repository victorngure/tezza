package com.tezza.gatewayservice.saga.gatewayservice.specification;

import com.tezza.gatewayservice.saga.gatewayservice.criteria.MakerCheckerRequestCriteria;
import com.tezza.gatewayservice.saga.gatewayservice.model.MakerCheckerRequest;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;

import static com.tezza.gatewayservice.shared.generic.GenericSpecification.addGenericFilters;
import static com.tezza.gatewayservice.shared.utils.SpecificationFilterUtils.addIntegerFilter;
import static com.tezza.gatewayservice.shared.utils.SpecificationFilterUtils.addLongFilter;
import static com.tezza.gatewayservice.shared.utils.SpecificationFilterUtils.addStringFilter;

public final class MakerCheckerRequestSpecification {

    private MakerCheckerRequestSpecification() {
        //
    }

    public static Specification<MakerCheckerRequest> createSpecification(MakerCheckerRequestCriteria criteria) {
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
            if (criteria.getModule() != null) {
                addStringFilter(predicates, builder, root.get("module"), criteria.getModule());
            }
            if (criteria.getOperation() != null) {
                addStringFilter(predicates, builder, root.get("operation"), criteria.getOperation());
            }
            if (criteria.getApiRoute() != null) {
                addStringFilter(predicates, builder, root.get("apiRoute"), criteria.getApiRoute());
            }
            if (criteria.getTargetService() != null) {
                addStringFilter(predicates, builder, root.get("targetService"), criteria.getTargetService());
            }
            if (criteria.getHttpMethod() != null) {
                addStringFilter(predicates, builder, root.get("httpMethod"), criteria.getHttpMethod());
            }
            if (criteria.getTotalSteps() != null) {
                addIntegerFilter(predicates, builder, root.get("totalSteps"), criteria.getTotalSteps());
            }
            if (criteria.getLevelOrder() != null) {
                addIntegerFilter(predicates, builder, root.get("levelOrder"), criteria.getLevelOrder());
            }
            if (criteria.getRequestHash() != null) {
                addStringFilter(predicates, builder, root.get("requestHash"), criteria.getRequestHash());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }
            if (criteria.getRequestBody() != null) {
                addStringFilter(predicates, builder, root.get("requestBody"), criteria.getRequestBody());
            }
            if (criteria.getRequesterName() != null) {
                addStringFilter(predicates, builder, root.get("requesterName"), criteria.getRequesterName());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
