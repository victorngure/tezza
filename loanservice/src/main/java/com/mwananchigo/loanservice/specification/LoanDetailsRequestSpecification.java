package com.mwananchigo.loanservice.specification;

import com.mwananchigo.loanservice.criteria.LoanDetailsRequestCriteria;
import com.mwananchigo.loanservice.model.LoanDetailsRequest;
import com.mwananchigo.loanservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.mwananchigo.loanservice.shared.util.SpecificationFilterUtils.*;

public class LoanDetailsRequestSpecification {
    public static Specification<LoanDetailsRequest> byCriteria(LoanDetailsRequestCriteria criteria) {
        if (criteria == null) {
            return null;
        }
        return (Root<LoanDetailsRequest> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);
            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }
            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getLoanApplicationReference() != null) {
                addStringFilter(predicates, builder, root.get("loanApplicationReference"), criteria.getLoanApplicationReference());
            }
            if (criteria.getLoanApplicationId() != null) {
                Path<Long> loanApplicationIdPath = root.join("loanApplication", JoinType.LEFT).get("id");
                addLongFilter(predicates, builder, loanApplicationIdPath, criteria.getLoanApplicationId());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }
            if (criteria.getLoanContractId() != null) {
                Path<Long> loanContractIdPath = root.join("loanContract", JoinType.LEFT).get("id");
                addLongFilter(predicates, builder, loanContractIdPath, criteria.getLoanContractId());
            }
            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
