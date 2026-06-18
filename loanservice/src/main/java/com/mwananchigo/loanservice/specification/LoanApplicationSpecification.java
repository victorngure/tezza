package com.mwananchigo.loanservice.specification;

import com.mwananchigo.loanservice.criteria.LoanApplicationCriteria;
import com.mwananchigo.loanservice.model.LoanApplication;
import com.mwananchigo.loanservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.mwananchigo.loanservice.shared.util.SpecificationFilterUtils.*;

public class LoanApplicationSpecification {
    public static Specification<LoanApplication> byCriteria(LoanApplicationCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<LoanApplication> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getCustomerId() != null) {
                addLongFilter(predicates, builder, root.get("customerId"), criteria.getCustomerId());
            }
            if (criteria.getCustomerName() != null) {
                addStringFilter(predicates, builder, root.get("customerName"), criteria.getCustomerName());
            }
            if (criteria.getNationalId() != null) {
                addStringFilter(predicates, builder, root.get("nationalId"), criteria.getNationalId());
            }
            if (criteria.getProductId() != null) {
                addLongFilter(predicates, builder, root.get("productId"), criteria.getProductId());
            }
            if (criteria.getProductName() != null) {
                addStringFilter(predicates, builder, root.get("productName"), criteria.getProductName());
            }
            if (criteria.getProductCode() != null) {
                addStringFilter(predicates, builder, root.get("productCode"), criteria.getProductCode());
            }
            if (criteria.getAmount() != null) {
                addBigDecimalFilter(predicates, builder, root.get("amount"), criteria.getAmount());
            }
            if (criteria.getLoanTerm() != null) {
                addIntegerFilter(predicates, builder, root.get("loanTerm"), criteria.getLoanTerm());
            }
            if (criteria.getRepaymentFrequency() != null) {
                addStringFilter(predicates, builder, root.get("repaymentFrequency"), criteria.getRepaymentFrequency());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }
            if (criteria.getRemarks() != null) {
                addStringFilter(predicates, builder, root.get("remarks"), criteria.getRemarks());
            }
            if (criteria.getLoanApplicationReference() != null) {
                addStringFilter(predicates, builder, root.get("loanApplicationReference"), criteria.getLoanApplicationReference());
            }
            if (criteria.getPhoneNumber() != null) {
                addStringFilter(predicates, builder, root.get("phoneNumber"), criteria.getPhoneNumber());
            }
            if (criteria.getStatusCheckAttempts() != null) {
                addIntegerFilter(predicates, builder, root.get("statusCheckAttempts"), criteria.getStatusCheckAttempts());
            }
            if( criteria.getLoanApplicationDate() != null) {
                addLocalDateFilter(predicates, builder, root.get("loanApplicationDate"), criteria.getLoanApplicationDate());
            }
            if(criteria.getLoanApplicationType() != null) {
                addStringFilter(predicates, builder, root.get("loanApplicationType"), criteria.getLoanApplicationType());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}