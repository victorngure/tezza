package com.tezza.userservice.specification;

import com.tezza.userservice.criteria.CustomerCriteria;
import com.tezza.userservice.model.Customer;
import com.tezza.userservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.tezza.userservice.shared.util.SpecificationFilterUtils.addLocalDateFilter;
import static com.tezza.userservice.shared.util.SpecificationFilterUtils.addLongFilter;
import static com.tezza.userservice.shared.util.SpecificationFilterUtils.addStringFilter;

public final class CustomerSpecification {
    private CustomerSpecification() {
    }

    public static Specification<Customer> byCriteria(CustomerCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }
            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getCustomerNumber() != null) {
                addStringFilter(predicates, builder, root.get("customerNumber"), criteria.getCustomerNumber());
            }
            if (criteria.getFullNames() != null) {
                addStringFilter(predicates, builder, root.get("fullNames"), criteria.getFullNames());
            }
            if (criteria.getNationalId() != null) {
                addStringFilter(predicates, builder, root.get("nationalId"), criteria.getNationalId());
            }
            if (criteria.getPhoneNumber() != null) {
                addStringFilter(predicates, builder, root.get("phoneNumber"), criteria.getPhoneNumber());
            }
            if (criteria.getDob() != null) {
                addLocalDateFilter(predicates, builder, root.get("dob"), criteria.getDob());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
