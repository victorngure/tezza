package com.mwananchigo.loanservice.specification;

import com.mwananchigo.loanservice.criteria.LoanChargesCriteria;
import com.mwananchigo.loanservice.model.LoanCharges;
import com.mwananchigo.loanservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.mwananchigo.loanservice.shared.util.SpecificationFilterUtils.*;

public class LoanChargesSpecification {
    public static Specification<LoanCharges> byCriteria(LoanChargesCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<LoanCharges> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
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
            if (criteria.getChargeId() != null) {
                addLongFilter(predicates, builder, root.get("chargeId"), criteria.getChargeId());
            }
            if (criteria.getChargeName() != null) {
                addStringFilter(predicates, builder, root.get("chargeName"), criteria.getChargeName());
            }
            if (criteria.getChargeAmount() != null) {
                addStringFilter(predicates, builder, root.get("chargeAmount"), criteria.getChargeAmount());
            }
            if (criteria.getChargeValue() != null) {
                addStringFilter(predicates, builder, root.get("chargeValue"), criteria.getChargeValue());
            }
            if (criteria.getChargeMethod() != null) {
                addStringFilter(predicates, builder, root.get("chargeMethod"), criteria.getChargeMethod());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}

