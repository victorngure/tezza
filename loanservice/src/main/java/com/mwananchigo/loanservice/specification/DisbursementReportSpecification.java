package com.mwananchigo.loanservice.specification;

import com.mwananchigo.loanservice.criteria.DisbursementReportCriteria;
import com.mwananchigo.loanservice.model.views.DisbursementReportView;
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

public class DisbursementReportSpecification {

    public static Specification<DisbursementReportView> byCriteria(DisbursementReportCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<DisbursementReportView> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getLoanDisbursementId() != null) {
                addLongFilter(predicates, builder, root.get("loanDisbursementId"), criteria.getLoanDisbursementId());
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
            if (criteria.getAmountDisbursed() != null) {
                addBigDecimalFilter(predicates, builder, root.get("amountDisbursed"), criteria.getAmountDisbursed());
            }
            if (criteria.getDisbursementDate() != null) {
                addLocalDateTimeFilter(predicates, builder, root.get("disbursementDate"), criteria.getDisbursementDate());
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
            predicates.add(field.in(filter.getIn().stream().map(DisbursementReportSpecification::toLocalDateTime).toList()));
        }
    }

    private static LocalDateTime toLocalDateTime(Instant value) {
        return LocalDateTime.ofInstant(value, ZoneOffset.UTC);
    }
}
