package com.tezza.userservice.specification;

import com.tezza.userservice.criteria.LoanHistoryCriteria;
import com.tezza.userservice.model.LoanHistory;
import com.tezza.userservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.tezza.userservice.shared.util.SpecificationFilterUtils.*;

public class LoanHistorySpecification {
    public static Specification<LoanHistory> byCriteria(LoanHistoryCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<LoanHistory> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getUserId() != null) {
                addLongFilter(predicates, builder, root.get("user").get("id"), criteria.getUserId());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }
            if (criteria.getTotalLoans() != null) {
                addLongFilter(predicates, builder, root.get("totalLoans"), criteria.getTotalLoans());
            }
            if (criteria.getActiveLoans() != null) {
                addLongFilter(predicates, builder, root.get("activeLoans"), criteria.getActiveLoans());
            }
            if (criteria.getCurrentLoanBalance() != null) {
                addBigDecimalFilter(predicates, builder, root.get("currentLoanBalance"), criteria.getCurrentLoanBalance());
            }
            if( criteria.getHighestApprovedAmount() != null) {
                addBigDecimalFilter(predicates, builder, root.get("highestApprovedAmount"), criteria.getHighestApprovedAmount());
            }
            if (criteria.getTotalLoanBalance() != null) {
                addBigDecimalFilter(predicates, builder, root.get("totalLoanBalance"), criteria.getTotalLoanBalance());
            }
            if (criteria.getCurrentDaysInArrears() != null) {
                addLongFilter(predicates, builder, root.get("currentDaysInArrears"), criteria.getCurrentDaysInArrears());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}