package com.mwananchigo.dispatcher.specification;

import com.mwananchigo.dispatcher.criteria.C2BTransactionCriteria;
import com.mwananchigo.dispatcher.model.C2BTransaction;
import com.mwananchigo.dispatcher.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;
import java.util.ArrayList;
import java.util.List;
import static com.mwananchigo.dispatcher.shared.util.SpecificationFilterUtils.*;

public class C2BTransactionSpecification {
    public static Specification<C2BTransaction> byCriteria(C2BTransactionCriteria criteria) {
        if (criteria == null) {
            return null;
        }
        return (Root<C2BTransaction> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }
            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getAmount() != null) {
                addBigDecimalFilter(predicates, builder, root.get("amount"), criteria.getAmount());
            }
            if (criteria.getMsisdn() != null) {
                addStringFilter(predicates, builder, root.get("msisdn"), criteria.getMsisdn());
            }
            if (criteria.getBusinessReferenceNumber() != null) {
                addStringFilter(predicates, builder, root.get("businessReferenceNumber"), criteria.getBusinessReferenceNumber());
            }
            if (criteria.getTransactionReference() != null) {
                addStringFilter(predicates, builder, root.get("transactionReference"), criteria.getTransactionReference());
            }
            if (criteria.getPaybillNumber() != null) {
                addStringFilter(predicates, builder, root.get("paybillNumber"), criteria.getPaybillNumber());
            }
            if (criteria.getCheckoutRequestID() != null) {
                addStringFilter(predicates, builder, root.get("checkoutRequestID"), criteria.getCheckoutRequestID());
            }
            if (criteria.getMerchantRequestID() != null) {
                addStringFilter(predicates, builder, root.get("merchantRequestID"), criteria.getMerchantRequestID());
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
            if (criteria.getOrigin() != null) {
                addStringFilter(predicates, builder, root.get("origin"), criteria.getOrigin());
            }
            if (criteria.getNationalId() != null) {
                addStringFilter(predicates, builder, root.get("nationalId"), criteria.getNationalId());
            }
            if (criteria.getTransactionCompletedAt() != null) {
                addInstantDateFilter(predicates, builder, root.get("transactionCompletedAt"), criteria.getTransactionCompletedAt());
            }
            if (criteria.getReceiverName() != null) {
                addStringFilter(predicates, builder, root.get("receiverName"), criteria.getReceiverName());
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

