package com.mwananchigo.loanservice.specification;

import com.mwananchigo.loanservice.criteria.LoanRepaymentCriteria;
import com.mwananchigo.loanservice.model.LoanRepayment;
import com.mwananchigo.loanservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;
import java.util.ArrayList;
import java.util.List;
import static com.mwananchigo.loanservice.shared.util.SpecificationFilterUtils.*;

public class LoanRepaymentSpecification {
    public static Specification<LoanRepayment> byCriteria(LoanRepaymentCriteria criteria) {
        if (criteria == null) {
            return null;
        }
        return (Root<LoanRepayment> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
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
            if (criteria.getAmount() != null) {
                addBigDecimalFilter(predicates, builder, root.get("amount"), criteria.getAmount());
            }
            if (criteria.getPhoneNumber() != null) {
                addStringFilter(predicates, builder, root.get("phoneNumber"), criteria.getPhoneNumber());
            }
            if (criteria.getLoanReference() != null) {
                addStringFilter(predicates, builder, root.get("loanReference"), criteria.getLoanReference());
            }
            if (criteria.getTransactionId() != null) {
                addStringFilter(predicates, builder, root.get("transactionId"), criteria.getTransactionId());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }
            if (criteria.getStatusDescription() != null) {
                addStringFilter(predicates, builder, root.get("statusDescription"), criteria.getStatusDescription());
            }
            if (criteria.getRepaymentReference() != null) {
                addStringFilter(predicates, builder, root.get("repaymentReference"), criteria.getRepaymentReference());
            }
            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
