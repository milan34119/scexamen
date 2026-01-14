package com.team13.softwarecraftmanship.domain.model;

public enum CardTier {
    BRONZE(0),
    SILVER(3),
    GOLD(5);

    private final int discountPercentage;

    CardTier(int discountPercentage) {
        this.discountPercentage = discountPercentage;
    }

    public int getDiscountPercentage() {
        return discountPercentage;
    }
}
