package com.team13.softwarecraftmanship.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PromotionTest {

    @Test
    void constructorSetsFieldsCorrectly() {
        Promotion promotion = new Promotion(1L, "Summer sale", 20.0);

        assertEquals("Summer sale", promotion.getDescription());
        assertEquals(20.0, promotion.getDiscountPercentage());
    }
}
