package com.mwananchigo.dispatcher.specification;

import com.mwananchigo.dispatcher.criteria.AccountBalanceRequestCriteria;
import com.mwananchigo.dispatcher.model.AccountBalanceRequest;
import com.mwananchigo.dispatcher.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.mwananchigo.dispatcher.shared.util.SpecificationFilterUtils.addBooleanFilter;
import static com.mwananchigo.dispatcher.shared.util.SpecificationFilterUtils.addLongFilter;
import static com.mwananchigo.dispatcher.shared.util.SpecificationFilterUtils.addStringFilter;

public class AccountBalanceRequestSpecification {
    public static Specification<AccountBalanceRequest> byCriteria(AccountBalanceRequestCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<AccountBalanceRequest> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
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
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }
            if (criteria.getCallbackReceived() != null) {
                addBooleanFilter(predicates, builder, root.get("callbackReceived"), criteria.getCallbackReceived());
            }
            if (criteria.getOriginatorConversationID() != null) {
                addStringFilter(predicates, builder, root.get("originatorConversationID"), criteria.getOriginatorConversationID());
            }
            if (criteria.getConversationID() != null) {
                addStringFilter(predicates, builder, root.get("conversationID"), criteria.getConversationID());
            }
            if (criteria.getRequestPayload() != null) {
                addStringFilter(predicates, builder, root.get("requestPayload"), criteria.getRequestPayload());
            }
            if (criteria.getResponsePayload() != null) {
                addStringFilter(predicates, builder, root.get("responsePayload"), criteria.getResponsePayload());
            }
            if (criteria.getCallbackBody() != null) {
                addStringFilter(predicates, builder, root.get("callbackBody"), criteria.getCallbackBody());
            }
            if (criteria.getResponseDescription() != null) {
                addStringFilter(predicates, builder, root.get("responseDescription"), criteria.getResponseDescription());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
