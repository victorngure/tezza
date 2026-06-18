package com.tezza.userservice.specification;

import com.tezza.userservice.criteria.ScoreCardCriteria;
import com.tezza.userservice.model.ScoreCard;
import com.tezza.userservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.tezza.userservice.shared.util.SpecificationFilterUtils.*;

public class ScoreCardSpecification {
    public static Specification<ScoreCard> byCriteria(ScoreCardCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<ScoreCard> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getScoringId() != null) {
                addLongFilter(predicates, builder, root.get("scoringId"), criteria.getScoringId());
            }
            if (criteria.getComprehensiveScoringId() != null) {
                addLongFilter(predicates, builder, root.get("comprehensiveScoringId"), criteria.getComprehensiveScoringId());
            }
            if (criteria.getUserId() != null) {
                addLongFilter(predicates, builder, root.get("user").get("id"), criteria.getUserId());
            }
            if (criteria.getCrbGrade() != null) {
                addStringFilter(predicates, builder, root.get("crbGrade"), criteria.getCrbGrade());
            }
            if (criteria.getTotalScore() != null) {
                addBigDecimalFilter(predicates, builder, root.get("totalScore"), criteria.getTotalScore());
            }
            if (criteria.getLimitAmount() != null) {
                addBigDecimalFilter(predicates, builder, root.get("limitAmount"), criteria.getLimitAmount());
            }
            if (criteria.getLimitCalculationStatus() != null) {
                addStringFilter(predicates, builder, root.get("limitCalculationStatus"), criteria.getLimitCalculationStatus());
            }
            if (criteria.getLimitCalculationMessage() != null) {
                addStringFilter(predicates, builder, root.get("limitCalculationMessage"), criteria.getLimitCalculationMessage());
            }
            if (criteria.getStatus() != null) {
                addStringFilter(predicates, builder, root.get("status"), criteria.getStatus());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}