package com.mwananchigo.communicationservice.specification;

import com.mwananchigo.communicationservice.criteria.MessageCriteria;
import com.mwananchigo.communicationservice.model.Message;
import com.mwananchigo.communicationservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.mwananchigo.communicationservice.shared.util.SpecificationFilterUtils.*;

public final class MessageSpecification {

    private MessageSpecification() {
        //
    }

    public static Specification<Message> byCriteria(MessageCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<Message> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }
            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getPhoneNumber() != null) {
                addStringFilter(predicates, builder, root.get("phoneNumber"), criteria.getPhoneNumber());
            }
            if (criteria.getFcmToken() != null) {
                addStringFilter(predicates, builder, root.get("fcmToken"), criteria.getFcmToken());
            }
            if (criteria.getMessage() != null) {
                addStringFilter(predicates, builder, root.get("message"), criteria.getMessage());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }
            if (criteria.getChannel() != null) {
                addStringFilter(predicates, builder, root.get("channel"), criteria.getChannel());
            }
            if (criteria.getScheduledTime() != null) {
                addLocalDateTimeFilter(predicates, builder, root.get("scheduledTime"), criteria.getScheduledTime());
            }
            if (criteria.getRequestPayload() != null) {
                addStringFilter(predicates, builder, root.get("requestPayload"), criteria.getRequestPayload());
            }
            if (criteria.getResponsePayload() != null) {
                addStringFilter(predicates, builder, root.get("responsePayload"), criteria.getResponsePayload());
            }
            if (criteria.getCallbackPayload() != null) {
                addStringFilter(predicates, builder, root.get("callbackPayload"), criteria.getCallbackPayload());
            }
            if (criteria.getRequestId() != null) {
                addStringFilter(predicates, builder, root.get("requestId"), criteria.getRequestId());
            }
            if (criteria.getRetryCount() != null) {
                addIntegerFilter(predicates, builder, root.get("retryCount"), criteria.getRetryCount());
            }
            if (criteria.getRead() != null) {
                addBooleanFilter(predicates, builder, root.get("read"), criteria.getRead());
            }
            if (criteria.getReadAt() != null) {
                addLocalDateTimeFilter(predicates, builder, root.get("readAt"), criteria.getReadAt());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
