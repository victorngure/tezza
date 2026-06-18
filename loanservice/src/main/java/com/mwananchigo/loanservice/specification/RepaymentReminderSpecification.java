package com.mwananchigo.loanservice.specification;

import com.mwananchigo.loanservice.criteria.RepaymentReminderCriteria;
import com.mwananchigo.loanservice.model.RepaymentReminder;
import com.mwananchigo.loanservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.mwananchigo.loanservice.shared.util.SpecificationFilterUtils.*;

public class RepaymentReminderSpecification {
    public static Specification<RepaymentReminder> byCriteria(RepaymentReminderCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<RepaymentReminder> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getName() != null) {
                addStringFilter(predicates, builder, root.get("name"), criteria.getName());
            }
            if (criteria.getDescription() != null) {
                addStringFilter(predicates, builder, root.get("description"), criteria.getDescription());
            }
            if (criteria.getDaysOffset() != null) {
                addIntegerFilter(predicates, builder, root.get("daysOffset"), criteria.getDaysOffset());
            }
            if (criteria.getTemplateCode() != null) {
                addStringFilter(predicates, builder, root.get("templateCode"), criteria.getTemplateCode());
            }
            if (criteria.getActive() != null) {
                addBooleanFilter(predicates, builder, root.get("active"), criteria.getActive());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
