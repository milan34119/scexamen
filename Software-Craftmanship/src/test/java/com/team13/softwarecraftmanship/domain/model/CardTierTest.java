package com.team13.softwarecraftmanship.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CardTierTest {

    @Test
    void bronzeHasCorrectDiscount() {
        assertEquals(0, CardTier.BRONZE.getDiscountPercentage());
    }

    @Test
    void silverHasCorrectDiscount() {
        assertEquals(3, CardTier.SILVER.getDiscountPercentage());
    }

    @Test
    void goldHasCorrectDiscount() {
        assertEquals(5, CardTier.GOLD.getDiscountPercentage());
    }
}
