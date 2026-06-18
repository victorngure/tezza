package com.mwananchigo.loanservice.specification;

import com.mwananchigo.loanservice.criteria.QualifiedTopupReportCriteria;
import com.mwananchigo.loanservice.model.views.QualifiedTopupReportView;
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

public class QualifiedTopupReportSpecification {

    public static Specification<QualifiedTopupReportView> byCriteria(QualifiedTopupReportCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<QualifiedTopupReportView> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getLoanContractId() != null) {
                addLongFilter(predicates, builder, root.get("loanContractId"), criteria.getLoanContractId());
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
            if (criteria.getOutstandingBalance() != null) {
                addBigDecimalFilter(predicates, builder, root.get("outstandingBalance"), criteria.getOutstandingBalance());
            }
            if (criteria.getLoanLimit() != null) {
                addBigDecimalFilter(predicates, builder, root.get("loanLimit"), criteria.getLoanLimit());
            }
            if (criteria.getEligibleTopupAmount() != null) {
                addBigDecimalFilter(predicates, builder, root.get("eligibleTopupAmount"), criteria.getEligibleTopupAmount());
            }
            if (criteria.getProductName() != null) {
                addStringFilter(predicates, builder, root.get("productName"), criteria.getProductName());
            }
            if (criteria.getProductCode() != null) {
                addStringFilter(predicates, builder, root.get("productCode"), criteria.getProductCode());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }
            if (criteria.getLoanApplicationDate() != null) {
                addLocalDateTimeFilter(predicates, builder, root.get("loanApplicationDate"), criteria.getLoanApplicationDate());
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
            predicates.add(field.in(filter.getIn().stream().map(QualifiedTopupReportSpecification::toLocalDateTime).toList()));
        }
    }

    private static LocalDateTime toLocalDateTime(Instant value) {
        return LocalDateTime.ofInstant(value, ZoneOffset.UTC);
    }
}
