package com.mwananchigo.dispatcher.specification;

import com.mwananchigo.dispatcher.criteria.AccountCriteria;
import com.mwananchigo.dispatcher.model.Account;
import com.mwananchigo.dispatcher.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.mwananchigo.dispatcher.shared.util.SpecificationFilterUtils.addBigDecimalFilter;
import static com.mwananchigo.dispatcher.shared.util.SpecificationFilterUtils.addLongFilter;
import static com.mwananchigo.dispatcher.shared.util.SpecificationFilterUtils.addStringFilter;

public class AccountSpecification {
    public static Specification<Account> byCriteria(AccountCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<Account> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }
            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getAccountNumber() != null) {
                addStringFilter(predicates, builder, root.get("accountNumber"), criteria.getAccountNumber());
            }
            if (criteria.getAccountName() != null) {
                addStringFilter(predicates, builder, root.get("accountName"), criteria.getAccountName());
            }
            if (criteria.getAccountType() != null) {
                addStringFilter(predicates, builder, root.get("accountType"), criteria.getAccountType());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }
            if (criteria.getWorkingAccountAvailable() != null) {
                addBigDecimalFilter(predicates, builder, root.get("workingAccountAvailable"), criteria.getWorkingAccountAvailable());
            }
            if (criteria.getUtilityAccountAvailable() != null) {
                addBigDecimalFilter(predicates, builder, root.get("utilityAccountAvailable"), criteria.getUtilityAccountAvailable());
            }
            if (criteria.getChargesPaidAccountAvailable() != null) {
                addBigDecimalFilter(predicates, builder, root.get("chargesPaidAccountAvailable"), criteria.getChargesPaidAccountAvailable());
            }
            if (criteria.getMerchantAccountAvailable() != null) {
                addBigDecimalFilter(predicates, builder, root.get("merchantAccountAvailable"), criteria.getMerchantAccountAvailable());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
