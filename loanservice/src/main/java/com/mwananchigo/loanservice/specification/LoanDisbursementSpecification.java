package com.mwananchigo.loanservice.specification;

import com.mwananchigo.loanservice.criteria.LoanDisbursementCriteria;
import com.mwananchigo.loanservice.model.LoanDisbursement;
import com.mwananchigo.loanservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.mwananchigo.loanservice.shared.util.SpecificationFilterUtils.*;

public class LoanDisbursementSpecification {
    public static Specification<LoanDisbursement> byCriteria(LoanDisbursementCriteria criteria) {
        if (criteria == null) {
            return null;
        }
        return (Root<LoanDisbursement> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);
            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }
            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getLoanApplicationId() != null) {
                Path<Long> loanApplicationIdPath = root.join("loanApplication", JoinType.LEFT).get("id");
                addLongFilter(predicates, builder, loanApplicationIdPath, criteria.getLoanApplicationId());
            }
            if (criteria.getLoanContractId() != null) {
                Path<Long> loanContractIdPath = root.join("loanContract", JoinType.LEFT).get("id");
                addLongFilter(predicates, builder, loanContractIdPath, criteria.getLoanContractId());
            }
            if (criteria.getLoanNumber() != null) {
                addStringFilter(predicates, builder, root.get("loanNumber"), criteria.getLoanNumber());
            }
            if (criteria.getDisbursementStatus() != null) {
                addStringFilter(predicates, builder, root.get("disbursementStatus"), criteria.getDisbursementStatus());
            }
            if (criteria.getAmountDisbursed() != null) {
                addBigDecimalFilter(predicates, builder, root.get("amountDisbursed"), criteria.getAmountDisbursed());
            }
            if (criteria.getMpesaReferenceNumber() != null) {
                addStringFilter(predicates, builder, root.get("mpesaReferenceNumber"), criteria.getMpesaReferenceNumber());
            }
            if (criteria.getDisbursementDate() != null) {
                addStringFilter(predicates, builder, root.get("disbursementDate"), criteria.getDisbursementDate());
            }
            if (criteria.getProcessingFee() != null) {
                addBigDecimalFilter(predicates, builder, root.get("processingFee"), criteria.getProcessingFee());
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
            if (criteria.getInstallments() != null) {
                addLongFilter(predicates, builder, root.get("installments"), criteria.getInstallments());
            }
            if (criteria.getAmountDues() != null) {
                addBigDecimalFilter(predicates, builder, root.get("amountDues"), criteria.getAmountDues());
            }
            if (criteria.getAmountPaid() != null) {
                addBigDecimalFilter(predicates, builder, root.get("amountPaid"), criteria.getAmountPaid());
            }
            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}

