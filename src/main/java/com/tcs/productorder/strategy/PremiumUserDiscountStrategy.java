package com.tcs.productorder.strategy;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component("premiumUserDiscountStrategy")
public class PremiumUserDiscountStrategy implements DiscountStrategy {
    
    private static final BigDecimal PREMIUM_DISCOUNT_RATE = new BigDecimal("0.10");
    
    @Override
    public BigDecimal calculateDiscount(BigDecimal orderTotal) {
        return orderTotal.multiply(PREMIUM_DISCOUNT_RATE)
                .setScale(2, RoundingMode.HALF_UP);
    }
    
    @Override
    public String getDescription() {
        return "10% premium user discount";
    }
}
