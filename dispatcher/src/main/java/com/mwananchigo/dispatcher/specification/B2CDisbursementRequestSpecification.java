package com.mwananchigo.dispatcher.specification;

import com.mwananchigo.dispatcher.criteria.B2CDisbursementRequestCriteria;
import com.mwananchigo.dispatcher.model.B2CDisbursementRequest;
import com.mwananchigo.dispatcher.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.mwananchigo.dispatcher.shared.util.SpecificationFilterUtils.addIntegerFilter;
import static com.mwananchigo.dispatcher.shared.util.SpecificationFilterUtils.addLongFilter;
import static com.mwananchigo.dispatcher.shared.util.SpecificationFilterUtils.addStringFilter;

public class B2CDisbursementRequestSpecification {
    public static Specification<B2CDisbursementRequest> byCriteria(B2CDisbursementRequestCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<B2CDisbursementRequest> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }
            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getDate() != null) {
                addStringFilter(predicates, builder, root.get("date"), criteria.getDate());
            }
            if (criteria.getRequestPayload() != null) {
                addStringFilter(predicates, builder, root.get("requestPayload"), criteria.getRequestPayload());
            }
            if (criteria.getResponsePayload() != null) {
                addStringFilter(predicates, builder, root.get("responsePayload"), criteria.getResponsePayload());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }
            if (criteria.getLoansRetrieved() != null) {
                addIntegerFilter(predicates, builder, root.get("loansRetrieved"), criteria.getLoansRetrieved());
            }
            if (criteria.getLoanReferencesRetrieved() != null) {
                addStringFilter(predicates, builder, root.get("loanReferencesRetrieved"), criteria.getLoanReferencesRetrieved());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
