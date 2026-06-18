package com.tezza.userservice.specification;

import com.tezza.userservice.criteria.CustomerReportCriteria;
import com.tezza.userservice.model.views.CustomerReport;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Path;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;
import tech.jhipster.service.filter.InstantFilter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import static com.tezza.userservice.shared.util.SpecificationFilterUtils.addInstantDateFilter;
import static com.tezza.userservice.shared.util.SpecificationFilterUtils.addBigDecimalFilter;
import static com.tezza.userservice.shared.util.SpecificationFilterUtils.addLongFilter;
import static com.tezza.userservice.shared.util.SpecificationFilterUtils.addStringFilter;

public class CustomerReportSpecification {

    public static Specification<CustomerReport> byCriteria(CustomerReportCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<CustomerReport> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getUserId() != null) {
                addLongFilter(predicates, builder, root.get("userId"), criteria.getUserId());
            }
            if (criteria.getExternalUserId() != null) {
                addStringFilter(predicates, builder, root.get("externalUserId"), criteria.getExternalUserId());
            }
            if (criteria.getFullNames() != null) {
                addStringFilter(predicates, builder, root.get("fullNames"), criteria.getFullNames());
            }
            if (criteria.getPhoneNumber() != null) {
                addStringFilter(predicates, builder, root.get("phoneNumber"), criteria.getPhoneNumber());
            }
            if (criteria.getNationalId() != null) {
                addStringFilter(predicates, builder, root.get("nationalId"), criteria.getNationalId());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }
            if (criteria.getCreatedAt() != null) {
                addInstantDateFilter(predicates, builder, root.get("createdAt"), criteria.getCreatedAt());
            }
            if (criteria.getLimitAmount() != null) {
                addBigDecimalFilter(predicates, builder, root.get("limitAmount"), criteria.getLimitAmount());
            }
            if (criteria.getLastRescoredAt() != null) {
                addInstantFilter(predicates, builder, root.get("lastRescoredAt"), criteria.getLastRescoredAt());
            }
            if (criteria.getCustomerType() != null) {
                addStringFilter(predicates, builder, root.get("customerType"), criteria.getCustomerType());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }

    private static void addInstantFilter(
            List<Predicate> predicates,
            CriteriaBuilder builder,
            Path<Instant> field,
            InstantFilter filter
    ) {
        if (filter.getEquals() != null) {
            predicates.add(builder.equal(field, filter.getEquals()));
        }
        if (filter.getGreaterThan() != null) {
            predicates.add(builder.greaterThan(field, filter.getGreaterThan()));
        }
        if (filter.getGreaterThanOrEqual() != null) {
            predicates.add(builder.greaterThanOrEqualTo(field, filter.getGreaterThanOrEqual()));
        }
        if (filter.getLessThan() != null) {
            predicates.add(builder.lessThan(field, filter.getLessThan()));
        }
        if (filter.getLessThanOrEqual() != null) {
            predicates.add(builder.lessThanOrEqualTo(field, filter.getLessThanOrEqual()));
        }
        if (filter.getIn() != null && !filter.getIn().isEmpty()) {
            predicates.add(field.in(filter.getIn()));
        }
    }
}
