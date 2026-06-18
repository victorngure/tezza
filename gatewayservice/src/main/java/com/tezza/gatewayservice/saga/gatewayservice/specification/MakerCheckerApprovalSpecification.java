package com.tezza.gatewayservice.saga.gatewayservice.specification;

import com.tezza.gatewayservice.saga.gatewayservice.criteria.MakerCheckerApprovalCriteria;
import com.tezza.gatewayservice.saga.gatewayservice.model.MakerCheckerApproval;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;

import static com.tezza.gatewayservice.shared.generic.GenericSpecification.addGenericFilters;
import static com.tezza.gatewayservice.shared.utils.SpecificationFilterUtils.addIntegerFilter;
import static com.tezza.gatewayservice.shared.utils.SpecificationFilterUtils.addLongFilter;
import static com.tezza.gatewayservice.shared.utils.SpecificationFilterUtils.addStringFilter;

public final class MakerCheckerApprovalSpecification {

    private MakerCheckerApprovalSpecification() {
        //
    }

    public static Specification<MakerCheckerApproval> createSpecification(MakerCheckerApprovalCriteria criteria) {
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
            if (criteria.getMakerCheckerRequestId() != null) {
                addLongFilter(predicates, builder, root.join("makerCheckerRequest").get("id"), criteria.getMakerCheckerRequestId());
            }
            if (criteria.getLevel() != null) {
                addIntegerFilter(predicates, builder, root.get("level"), criteria.getLevel());
            }
            if (criteria.getRole() != null) {
                addStringFilter(predicates, builder, root.get("role"), criteria.getRole());
            }
            if (criteria.getApproverId() != null) {
                addLongFilter(predicates, builder, root.get("approverId"), criteria.getApproverId());
            }
            if (criteria.getApproverName() != null) {
                addStringFilter(predicates, builder, root.get("approverName"), criteria.getApproverName());
            }
            if (criteria.getApproverUsername() != null) {
                addStringFilter(predicates, builder, root.get("approverUsername"), criteria.getApproverUsername());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }
            if (criteria.getRemarks() != null) {
                addStringFilter(predicates, builder, root.get("remarks"), criteria.getRemarks());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
