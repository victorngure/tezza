package com.mwananchigo.loanservice.specification;

import com.mwananchigo.loanservice.criteria.CollectionReportCriteria;
import com.mwananchigo.loanservice.model.views.CollectionReportView;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Path;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;
import tech.jhipster.service.filter.InstantFilter;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

import static com.mwananchigo.loanservice.shared.util.SpecificationFilterUtils.addBigDecimalFilter;
import static com.mwananchigo.loanservice.shared.util.SpecificationFilterUtils.addLongFilter;
import static com.mwananchigo.loanservice.shared.util.SpecificationFilterUtils.addStringFilter;

public class CollectionReportSpecification {

    public static Specification<CollectionReportView> byCriteria(CollectionReportCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<CollectionReportView> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getLoanRepaymentId() != null) {
                addLongFilter(predicates, builder, root.get("loanRepaymentId"), criteria.getLoanRepaymentId());
            }
            if (criteria.getLoanNo() != null) {
                addStringFilter(predicates, builder, root.get("loanNo"), criteria.getLoanNo());
            }
            if (criteria.getFullName() != null) {
                addStringFilter(predicates, builder, root.get("fullName"), criteria.getFullName());
            }
            if (criteria.getPhoneNumber() != null) {
                addStringFilter(predicates, builder, root.get("phoneNumber"), criteria.getPhoneNumber());
            }
            if (criteria.getNationalId() != null) {
                addStringFilter(predicates, builder, root.get("nationalId"), criteria.getNationalId());
            }
            if (criteria.getAmountPaid() != null) {
                addBigDecimalFilter(predicates, builder, root.get("amountPaid"), criteria.getAmountPaid());
            }
            if (criteria.getRepaymentDate() != null) {
                addLocalDateTimeFilter(predicates, builder, root.get("repaymentDate"), criteria.getRepaymentDate());
            }
            if (criteria.getMpesaReferenceNumber() != null) {
                addStringFilter(predicates, builder, root.get("mpesaReferenceNumber"), criteria.getMpesaReferenceNumber());
            }
            if (criteria.getProductName() != null) {
                addStringFilter(predicates, builder, root.get("productName"), criteria.getProductName());
            }
            if (criteria.getProductCode() != null) {
                addStringFilter(predicates, builder, root.get("productCode"), criteria.getProductCode());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }

    private static void addLocalDateTimeFilter(
            List<Predicate> predicates,
            CriteriaBuilder builder,
            Path<LocalDateTime> field,
            InstantFilter filter
    ) {
        if (filter.getEquals() != null) {
            predicates.add(builder.equal(field, toLocalDateTime(filter.getEquals())));
        }
        if (filter.getGreaterThan() != null) {
            predicates.add(builder.greaterThan(field, toLocalDateTime(filter.getGreaterThan())));
        }
        if (filter.getGreaterThanOrEqual() != null) {
            predicates.add(builder.greaterThanOrEqualTo(field, toLocalDateTime(filter.getGreaterThanOrEqual())));
        }
        if (filter.getLessThan() != null) {
            predicates.add(builder.lessThan(field, toLocalDateTime(filter.getLessThan())));
        }
        if (filter.getLessThanOrEqual() != null) {
            predicates.add(builder.lessThanOrEqualTo(field, toLocalDateTime(filter.getLessThanOrEqual())));
        }
        if (filter.getIn() != null && !filter.getIn().isEmpty()) {
            predicates.add(field.in(filter.getIn().stream().map(CollectionReportSpecification::toLocalDateTime).toList()));
        }
    }

    private static LocalDateTime toLocalDateTime(Instant value) {
        return LocalDateTime.ofInstant(value, ZoneOffset.UTC);
    }
}
