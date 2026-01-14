package com.team13.softwarecraftmanship.web.dto;

import com.team13.softwarecraftmanship.domain.model.CardTier;

public record CustomerTierResponse(
        String tier,
        int discountPercentage,
        int points,
        double totalSpend

) {
    public CustomerTierResponse(CardTier tier, int points, double totalSpend) {
        this(tier.name(), tier.getDiscountPercentage(), points, totalSpend);
    }
}
