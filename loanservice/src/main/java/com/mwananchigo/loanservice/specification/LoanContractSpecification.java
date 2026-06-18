package com.mwananchigo.loanservice.specification;

import com.mwananchigo.loanservice.criteria.LoanContractCriteria;
import com.mwananchigo.loanservice.model.LoanContract;
import com.mwananchigo.loanservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.mwananchigo.loanservice.shared.util.SpecificationFilterUtils.*;

public class LoanContractSpecification {
    public static Specification<LoanContract> byCriteria(LoanContractCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<LoanContract> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getLoanApplicationId() != null) {
                // Join loanApplication and filter by its id
                Path<Long> loanAppIdPath = root.join("loanApplication", JoinType.LEFT).get("id");
                addLongFilter(predicates, builder, loanAppIdPath, criteria.getLoanApplicationId());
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
            if (criteria.getPhoneNumber() != null) {
                addStringFilter(predicates, builder, root.get("phoneNumber"), criteria.getPhoneNumber());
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
            if (criteria.getPrincipalAmount() != null) {
                addBigDecimalFilter(predicates, builder, root.get("principalAmount"), criteria.getPrincipalAmount());
            }
            if (criteria.getDisbursementAmount() != null) {
                addBigDecimalFilter(predicates, builder, root.get("disbursementAmount"), criteria.getDisbursementAmount());
            }
            if (criteria.getDisbursementDate() != null) {
                addInstantDateFilter(predicates, builder, root.get("disbursementDate"), criteria.getDisbursementDate());
            }
            if (criteria.getTenure() != null) {
                addStringFilter(predicates, builder, root.get("tenure"), criteria.getTenure());
            }
            if (criteria.getInstallmentFrequency() != null) {
                addStringFilter(predicates, builder, root.get("installmentFrequency"), criteria.getInstallmentFrequency());
            }
            if (criteria.getMaturityDate() != null) {
                addStringFilter(predicates, builder, root.get("maturityDate"), criteria.getMaturityDate());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }
            if(criteria.getLoanReference() != null) {
                addStringFilter(predicates, builder, root.get("loanReference"), criteria.getLoanReference());
            }
            if (criteria.getOutstandingPrincipal() != null) {
                addBigDecimalFilter(predicates, builder, root.get("outstandingPrincipal"), criteria.getOutstandingPrincipal());
            }
            if (criteria.getOutstandingInterest() != null) {
                addBigDecimalFilter(predicates, builder, root.get("outstandingInterest"), criteria.getOutstandingInterest());
            }
            if (criteria.getTotalOutstandingBalance() != null) {
                addBigDecimalFilter(predicates, builder, root.get("totalOutstandingBalance"), criteria.getTotalOutstandingBalance());
            }
            if (criteria.getAmountDue() != null) {
                addBigDecimalFilter(predicates, builder, root.get("amountDue"), criteria.getAmountDue());
            }
            if (criteria.getAmountPaid() != null) {
                addBigDecimalFilter(predicates, builder, root.get("amountPaid"), criteria.getAmountPaid());
            }
            if (criteria.getPenaltyAmount() != null) {
                addBigDecimalFilter(predicates, builder, root.get("penaltyAmount"), criteria.getPenaltyAmount());
            }
            if(criteria.getDueDate() != null) {
                addInstantDateFilter(predicates, builder, root.get("dueDate"), criteria.getDueDate());
            }
            if(criteria.getDaysInArrears() != null) {
                addIntegerFilter(predicates, builder, root.get("daysInArrears"), criteria.getDaysInArrears());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
