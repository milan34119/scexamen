package com.team13.softwarecraftmanship.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CustomerCardTest {

    @Test
    void constructorSetsTotalSpendTierAndInitialPoints() {
        CustomerCard card = new CustomerCard(120.0, CardTier.GOLD);

        assertEquals(120.0, card.getTotalSpend());
        assertEquals(CardTier.GOLD, card.getTier());
        // points = totalSpend / 10 (int)
        assertEquals(12, card.getPoints());
    }

    @Test
    void increaseSpendUpdatesTotalSpendAndPoints() {
        CustomerCard card = new CustomerCard(0.0, CardTier.BRONZE);

        card.increaseSpend(25.0);

        assertEquals(25.0, card.getTotalSpend());
        // 25 / 10 = 2 (int)
        assertEquals(2, card.getPoints());

        card.increaseSpend(9.99);
        // extra punten: 9.99 / 10 = 0 (int), dus nog steeds 2
        assertEquals(34.99, card.getTotalSpend(), 0.0001);
        assertEquals(2, card.getPoints());
    }

    @Test
    void setTierChangesTier() {
        CustomerCard card = new CustomerCard(50.0, CardTier.BRONZE);

        card.setTier(CardTier.SILVER);

        assertEquals(CardTier.SILVER, card.getTier());
    }
}
