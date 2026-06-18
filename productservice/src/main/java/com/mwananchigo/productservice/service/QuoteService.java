package com.mwananchigo.productservice.service;

import com.mwananchigo.productservice.dao.ChargeDao;
import com.mwananchigo.productservice.dao.ProductDao;
import com.mwananchigo.productservice.dto.QuoteDTO;
import com.mwananchigo.productservice.model.Charge;
import com.mwananchigo.productservice.model.Product;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Service
public class QuoteService {
    private final Logger log = LoggerFactory.getLogger(QuoteService.class);

    private final ProductDao productDao;
    private final ChargeDao chargeDao;

    public QuoteService(ProductDao productDao, ChargeDao chargeDao) {
        this.productDao = productDao;
        this.chargeDao = chargeDao;
    }

    public QuoteDTO calculateQuote(QuoteDTO quoteDTO) {
        Product product = getProductByCode(quoteDTO.getProductCode());
        BigDecimal amountRequested = getAmountRequested(quoteDTO);
        List<Charge> charges = chargeDao.findByProductProductCode(quoteDTO.getProductCode());

        List<QuoteDTO.QuoteCharges> calculatedCharges = buildCalculatedCharges(charges, amountRequested);
        BigDecimal totalCharges = getTotalCharges(calculatedCharges);

        BigDecimal interestRate = getInterestRate(product);
        Integer tenure = product.getInstallments();

        BigDecimal interestAmount = calculateInterestAmount(amountRequested, interestRate);
        BigDecimal amountToReceive = calculateAmountToReceive(amountRequested, totalCharges);
        BigDecimal repaymentAmount = calculateRepaymentAmount(amountRequested, interestAmount, tenure);
        BigDecimal monthlyRepaymentAmount = calculateMonthlyRepaymentAmount(repaymentAmount, tenure);

        QuoteDTO response = buildQuoteResponse(
                product,
                amountRequested,
                amountToReceive,
                interestRate,
                interestAmount,
                totalCharges,
                repaymentAmount,
                monthlyRepaymentAmount,
                tenure,
                calculatedCharges
        );

        log.info(
                "Calculated quote for {}: Amount {}, Product Charges {}, Interest Rate {}, Interest {}, Net {}, Repayment {}, Monthly Repayment {}",
                product.getProductName(),
                amountRequested,
                totalCharges,
                interestRate,
                interestAmount,
                amountToReceive,
                repaymentAmount,
                monthlyRepaymentAmount
        );

        return response;
    }

    private Product getProductByCode(String productCode) {
        return productDao.findByProductCode(productCode)
                .orElseThrow(() -> new IllegalArgumentException("Invalid product code: " + productCode));
    }

    private BigDecimal getAmountRequested(QuoteDTO quoteDTO) {
        if (quoteDTO.getAmountRequested() == null) {
            throw new IllegalArgumentException("Amount requested is required.");
        }
        return quoteDTO.getAmountRequested();
    }

    private List<QuoteDTO.QuoteCharges> buildCalculatedCharges(List<Charge> charges, BigDecimal amountRequested) {
        List<QuoteDTO.QuoteCharges> calculatedCharges = new ArrayList<>();

        for (Charge charge : charges) {
            calculatedCharges.add(calculateCharge(charge, amountRequested));
        }

        return calculatedCharges;
    }

    private QuoteDTO.QuoteCharges calculateCharge(Charge charge, BigDecimal amountRequested) {
        BigDecimal chargeAmount = BigDecimal.ZERO;
        String chargeValue = "";
        String chargeType = "KSH";

        if ("% of Amount".equalsIgnoreCase(charge.getMethod())) {
            BigDecimal percentage = defaultToZero(charge.getPercentage());
            chargeAmount = percentageOf(amountRequested, percentage);
            chargeType = "%";
            chargeValue = percentage.toPlainString() + "%";
        } else if ("Flat Amount".equalsIgnoreCase(charge.getMethod())) {
            BigDecimal amount = defaultToZero(charge.getAmount());
            chargeAmount = amount;
            chargeType = "KSH";
            chargeValue = "KSH " + amount.toPlainString();
        }

        QuoteDTO.QuoteCharges quoteCharges = new QuoteDTO.QuoteCharges();
        quoteCharges.setChargeName(charge.getDescription());
        quoteCharges.setChargeType(chargeType);
        quoteCharges.setChargeValue(chargeValue);
        quoteCharges.setChargeAmount(chargeAmount);

        return quoteCharges;
    }

    private BigDecimal getTotalCharges(List<QuoteDTO.QuoteCharges> calculatedCharges) {
        return calculatedCharges.stream()
                .map(QuoteDTO.QuoteCharges::getChargeAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private BigDecimal getInterestRate(Product product) {
        return defaultToZero(product.getInterestRate());
    }

    private BigDecimal calculateInterestAmount(BigDecimal amountRequested, BigDecimal interestRate) {
        return percentageOf(amountRequested, interestRate);
    }

    private BigDecimal calculateAmountToReceive(BigDecimal amountRequested, BigDecimal totalCharges) {
        return amountRequested.subtract(totalCharges);
    }

    private BigDecimal calculateRepaymentAmount(BigDecimal amountRequested, BigDecimal interestAmount, Integer tenure) {
        if (tenure == null || tenure <= 0) {
            return amountRequested;
        }

        return amountRequested.add(interestAmount.multiply(BigDecimal.valueOf(tenure)));
    }

    private BigDecimal calculateMonthlyRepaymentAmount(BigDecimal repaymentAmount, Integer tenure) {
        if (tenure == null || tenure <= 0) {
            return BigDecimal.ZERO;
        }

        return repaymentAmount.divide(BigDecimal.valueOf(tenure), 2, RoundingMode.HALF_UP);
    }

    private QuoteDTO buildQuoteResponse(
            Product product,
            BigDecimal amountRequested,
            BigDecimal amountToReceive,
            BigDecimal interestRate,
            BigDecimal interestAmount,
            BigDecimal processingFee,
            BigDecimal repaymentAmount,
            BigDecimal monthlyRepaymentAmount,
            Integer tenure,
            List<QuoteDTO.QuoteCharges> calculatedCharges
    ) {
        QuoteDTO response = new QuoteDTO();
        response.setProductCode(product.getProductCode());
        response.setProductName(product.getProductName());
        response.setAmountRequested(amountRequested);
        response.setAmountToReceive(amountToReceive);
        response.setInterestRate(interestRate);
        response.setInterestAmount(interestAmount);
        response.setProcessingFee(processingFee);
        response.setRepaymentAmount(repaymentAmount);
        response.setMonthlyRepaymentAmount(monthlyRepaymentAmount);
        response.setTenure(tenure);
        response.setRepaymentFrequency(product.getRepaymentFrequency());
        response.setCharges(calculatedCharges);
        return response;
    }

    private BigDecimal percentageOf(BigDecimal baseAmount, BigDecimal percentage) {
        return baseAmount.multiply(percentage)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }

    private BigDecimal defaultToZero(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }
}
