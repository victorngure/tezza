package com.mwananchigo.dispatcher.specification;

import com.mwananchigo.dispatcher.criteria.B2CTransactionCriteria;
import com.mwananchigo.dispatcher.model.B2CTransaction;
import com.mwananchigo.dispatcher.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.mwananchigo.dispatcher.shared.util.SpecificationFilterUtils.*;

public class B2CTransactionSpecification {
    public static Specification<B2CTransaction> byCriteria(B2CTransactionCriteria criteria) {
        if (criteria == null) {
            return null;
        }
        return (Root<B2CTransaction> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }
            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getBusinessReferenceNumber() != null) {
                addStringFilter(predicates, builder, root.get("businessReferenceNumber"), criteria.getBusinessReferenceNumber());
            }
            if (criteria.getOriginatorConversationId() != null) {
                addStringFilter(predicates, builder, root.get("originatorConversationId"), criteria.getOriginatorConversationId());
            }
            if (criteria.getConversationId() != null) {
                addStringFilter(predicates, builder, root.get("conversationId"), criteria.getConversationId());
            }
            if (criteria.getAmount() != null) {
                addBigDecimalFilter(predicates, builder, root.get("amount"), criteria.getAmount());
            }
            if (criteria.getPaybillNumber() != null) {
                addStringFilter(predicates, builder, root.get("paybillNumber"), criteria.getPaybillNumber());
            }
            if (criteria.getMsisdn() != null) {
                addStringFilter(predicates, builder, root.get("msisdn"), criteria.getMsisdn());
            }
            if (criteria.getCommandId() != null) {
                addStringFilter(predicates, builder, root.get("commandId"), criteria.getCommandId());
            }
            if (criteria.getRemarks() != null) {
                addStringFilter(predicates, builder, root.get("remarks"), criteria.getRemarks());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }
            if (criteria.getStatusDescription() != null) {
                addStringFilter(predicates, builder, root.get("statusDescription"), criteria.getStatusDescription());
            }
            if (criteria.getTransactionId() != null) {
                addStringFilter(predicates, builder, root.get("transactionId"), criteria.getTransactionId());
            }
            if (criteria.getReceiverName() != null) {
                addStringFilter(predicates, builder, root.get("receiverName"), criteria.getReceiverName());
            }
            if (criteria.getTransactionCompletedAt() != null) {
                addInstantDateFilter(predicates, builder, root.get("transactionCompletedAt"), criteria.getTransactionCompletedAt());
            }
            if (criteria.getCallbackReceived() != null) {
                addBooleanFilter(predicates, builder, root.get("callbackReceived"), criteria.getCallbackReceived());
            }
            if (criteria.getDynamicsNotified() != null) {
                addBooleanFilter(predicates, builder, root.get("dynamicsNotified"), criteria.getDynamicsNotified());
            }
            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
