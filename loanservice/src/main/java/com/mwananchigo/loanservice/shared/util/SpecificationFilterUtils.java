package com.mwananchigo.loanservice.shared.util;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Path;
import jakarta.persistence.criteria.Predicate;
import tech.jhipster.service.filter.*;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.Date;
import java.util.List;

public final class SpecificationFilterUtils {

    private SpecificationFilterUtils() {
        // prevent instantiation
    }

    public static void addStringFilter(List<Predicate> predicates, CriteriaBuilder builder,
                                       Path<String> field, StringFilter filter) {
        if (filter.getEquals() != null) {
            predicates.add(builder.equal(field, filter.getEquals()));
        }
        if (filter.getContains() != null) {
            predicates.add(builder.like(builder.lower(field), "%" + filter.getContains().toLowerCase() + "%"));
        }
        if (filter.getIn() != null && !filter.getIn().isEmpty()) {
            predicates.add(field.in(filter.getIn()));
        }
    }

    public static void addLongFilter(List<Predicate> predicates, CriteriaBuilder builder,
                                     Path<Long> field, LongFilter filter) {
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

    public static <E extends Enum<E>> void addEnumFilter(List<Predicate> predicates, CriteriaBuilder builder,
                                                         Path<E> field, Filter<E> filter) {
        if (filter.getEquals() != null) {
            predicates.add(builder.equal(field, filter.getEquals()));
        }
        if (filter.getIn() != null && !filter.getIn().isEmpty()) {
            predicates.add(field.in(filter.getIn()));
        }
    }

    public static void addInstantDateFilter(List<Predicate> predicates, CriteriaBuilder builder,
                                            Path<Date> field, InstantFilter filter) {
        if (filter.getEquals() != null) {
            predicates.add(builder.equal(field, toTimestamp(filter.getEquals())));
        }
        if (filter.getGreaterThan() != null) {
            predicates.add(builder.greaterThan(field, toTimestamp(filter.getGreaterThan())));
        }
        if (filter.getGreaterThanOrEqual() != null) {
            predicates.add(builder.greaterThanOrEqualTo(field, toTimestamp(filter.getGreaterThanOrEqual())));
        }
        if (filter.getLessThan() != null) {
            predicates.add(builder.lessThan(field, toTimestamp(filter.getLessThan())));
        }
        if (filter.getLessThanOrEqual() != null) {
            predicates.add(builder.lessThanOrEqualTo(field, toTimestamp(filter.getLessThanOrEqual())));
        }
    }

    private static Timestamp toTimestamp(Instant instant) {
        return Timestamp.from(instant);
    }

    public static void addBooleanFilter(List<Predicate> predicates,
                                        CriteriaBuilder builder,
                                        Path<Boolean> field,
                                        BooleanFilter filter) {
        if (filter == null) {
            return;
        }

        if (filter.getEquals() != null) {
            predicates.add(builder.equal(field, filter.getEquals()));
        }
        if (filter.getIn() != null && !filter.getIn().isEmpty()) {
            predicates.add(field.in(filter.getIn()));
        }
        // Boolean filters rarely have "contains", "greaterThan", etc. — only equals/in
    }

    public static void addIntegerFilter(List<Predicate> predicates, CriteriaBuilder builder,
                                        Path<Integer> field, IntegerFilter filter) {
        if (filter == null) {
            return;
        }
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

    public static void addBigDecimalFilter(List<Predicate> predicates, CriteriaBuilder builder,
                                           Path<java.math.BigDecimal> field, BigDecimalFilter filter) {
        if (filter == null) {
            return;
        }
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

    public static void addLocalDateFilter(List<Predicate> predicates, CriteriaBuilder builder,
                                          Path<java.time.LocalDate> field, LocalDateFilter filter) {
        if (filter == null) {
            return;
        }
        if (filter.getEquals() != null) {
            predicates.add(builder.equal(field, filter.getEquals()));
        }
        if (filter.getGreaterThan() != null) {
            predicates.add(builder.greaterThan(field, filter.getGreaterThan()));
        }
        if (filter.getLessThan() != null) {
            predicates.add(builder.lessThan(field, filter.getLessThan()));
        }
        if (filter.getIn() != null && !filter.getIn().isEmpty()) {
            predicates.add(field.in(filter.getIn()));
        }
    }

}

