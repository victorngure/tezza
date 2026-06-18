package com.mwananchigo.productservice.specification;

import com.mwananchigo.productservice.criteria.ProductCriteria;
import com.mwananchigo.productservice.model.Product;
import com.mwananchigo.productservice.shared.generic.GenericSpecification;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static com.mwananchigo.productservice.shared.util.SpecificationFilterUtils.*;

public class ProductSpecification {
    public static Specification<Product> byCriteria(ProductCriteria criteria) {
        if (criteria == null) {
            return null;
        }

        return (Root<Product> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            GenericSpecification.addGenericFilters(criteria, root, builder, predicates);

            if (criteria.getDistinct() != null && criteria.getDistinct()) {
                query.distinct(true);
            }

            if (criteria.getId() != null) {
                addLongFilter(predicates, builder, root.get("id"), criteria.getId());
            }
            if (criteria.getProductCode() != null) {
                addStringFilter(predicates, builder, root.get("productCode"), criteria.getProductCode());
            }
            if (criteria.getProductName() != null) {
                addStringFilter(predicates, builder, root.get("productName"), criteria.getProductName());
            }
            if (criteria.getProductType() != null) {
                addStringFilter(predicates, builder, root.get("productType"), criteria.getProductType());
            }
            if (criteria.getInstallments() != null) {
                addIntegerFilter(predicates, builder, root.get("installments"), criteria.getInstallments());
            }
            if (criteria.getMinimumAmount() != null) {
                addBigDecimalFilter(predicates, builder, root.get("minimumAmount"), criteria.getMinimumAmount());
            }
            if (criteria.getMaximumAmount() != null) {
                addBigDecimalFilter(predicates, builder, root.get("maximumAmount"), criteria.getMaximumAmount());
            }
            if (criteria.getInterestRate() != null) {
                addBigDecimalFilter(predicates, builder, root.get("interestRate"), criteria.getInterestRate());
            }
            if (criteria.getExternalStatus() != null) {
                addStringFilter(predicates, builder, root.get("externalStatus"), criteria.getExternalStatus());
            }
            if (criteria.getMinimumTenure() != null) {
                addIntegerFilter(predicates, builder, root.get("minimumTenure"), criteria.getMinimumTenure());
            }
            if (criteria.getMaximumTenure() != null) {
                addIntegerFilter(predicates, builder, root.get("maximumTenure"), criteria.getMaximumTenure());
            }
            if (criteria.getRepaymentFrequency() != null) {
                addStringFilter(predicates, builder, root.get("repaymentFrequency"), criteria.getRepaymentFrequency());
            }
            if (criteria.getInterestCalculationMethod() != null) {
                addStringFilter(predicates, builder, root.get("interestCalculationMethod"), criteria.getInterestCalculationMethod());
            }
            if (criteria.getPenaltyRate() != null) {
                addBigDecimalFilter(predicates, builder, root.get("penaltyRate"), criteria.getPenaltyRate());
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
