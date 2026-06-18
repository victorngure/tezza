package com.mwananchigo.loanservice.specification;

import com.mwananchigo.loanservice.criteria.LoanBookingRequestCriteria;
import com.mwananchigo.loanservice.model.LoanBookingRequest;
import com.mwananchigo.loanservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.mwananchigo.loanservice.shared.util.SpecificationFilterUtils.*;

public class LoanBookingRequestSpecification {
    public static Specification<LoanBookingRequest> byCriteria(LoanBookingRequestCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<LoanBookingRequest> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getMemberNumber() != null) {
                addStringFilter(predicates, builder, root.get("memberNumber"), criteria.getMemberNumber());
            }
            if (criteria.getAmount() != null) {
                addBigDecimalFilter(predicates, builder, root.get("amount"), criteria.getAmount());
            }
            if (criteria.getProductType() != null) {
                addStringFilter(predicates, builder, root.get("productType"), criteria.getProductType());
            }
            if (criteria.getLoanApplicationId() != null) {
                addLongFilter(predicates, builder, root.get("loanApplicationId"), criteria.getLoanApplicationId());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }
            if (criteria.getLoanApplicationReference() != null) {
                addStringFilter(predicates, builder, root.get("loanApplicationReference"), criteria.getLoanApplicationReference());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}

