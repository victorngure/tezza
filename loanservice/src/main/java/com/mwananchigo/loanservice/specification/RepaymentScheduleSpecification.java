package com.mwananchigo.loanservice.specification;

import com.mwananchigo.loanservice.criteria.RepaymentScheduleCriteria;
import com.mwananchigo.loanservice.model.RepaymentSchedule;
import com.mwananchigo.loanservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.mwananchigo.loanservice.shared.util.SpecificationFilterUtils.*;

public class RepaymentScheduleSpecification {
    public static Specification<RepaymentSchedule> byCriteria(RepaymentScheduleCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<RepaymentSchedule> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getLoanContractId() != null) {
                Path<Long> loanContractIdPath = root.join("loanContract", JoinType.LEFT).get("id");
                addLongFilter(predicates, builder, loanContractIdPath, criteria.getLoanContractId());
            }
            if (criteria.getInstallmentNumber() != null) {
                addIntegerFilter(predicates, builder, root.get("installmentNumber"), criteria.getInstallmentNumber());
            }
            if (criteria.getDueDate() != null) {
                addStringFilter(predicates, builder, root.get("dueDate"), criteria.getDueDate());
            }
            if (criteria.getPrincipalAmount() != null) {
                addStringFilter(predicates, builder, root.get("principalAmount"), criteria.getPrincipalAmount());
            }
            if (criteria.getInterestAmount() != null) {
                addStringFilter(predicates, builder, root.get("interestAmount"), criteria.getInterestAmount());
            }
            if (criteria.getOtherCharges() != null) {
                addStringFilter(predicates, builder, root.get("otherCharges"), criteria.getOtherCharges());
            }
            if (criteria.getTotalAmount() != null) {
                addStringFilter(predicates, builder, root.get("totalAmount"), criteria.getTotalAmount());
            }
            if (criteria.getAmountPaid() != null) {
                addBigDecimalFilter(predicates, builder, root.get("amountPaid"), criteria.getAmountPaid());
            }
            if (criteria.getDatePaid() != null) {
                addLocalDateFilter(predicates, builder, root.get("datePaid"), criteria.getDatePaid());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}

