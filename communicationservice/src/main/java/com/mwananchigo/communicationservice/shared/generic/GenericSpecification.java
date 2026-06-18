package com.mwananchigo.communicationservice.shared.generic;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

import java.util.List;

import static com.mwananchigo.communicationservice.shared.util.SpecificationFilterUtils.*;

public class GenericSpecification {
    public static <T> void addGenericFilters(GenericCriteria criteria, Root<T> root,
                                             CriteriaBuilder builder, List<Predicate> predicates) {
        if (criteria.getCreatedAt() != null) {
            addInstantDateFilter(predicates, builder, root.get("createdAt"), criteria.getCreatedAt());
        }
        if (criteria.getModifiedAt() != null) {
            addInstantDateFilter(predicates, builder, root.get("modifiedAt"), criteria.getModifiedAt());
        }
        if (criteria.getCreatedBy() != null) {
            addStringFilter(predicates, builder, root.get("createdBy"), criteria.getCreatedBy());
        }
        if (criteria.getModifiedBy() != null) {
            addStringFilter(predicates, builder, root.get("modifiedBy"), criteria.getModifiedBy());
        }
    }
}
