package com.team13.softwarecraftmanship.domain.service;

import com.team13.softwarecraftmanship.domain.model.CardTier;
import com.team13.softwarecraftmanship.domain.model.CustomerCard;

public class SpendingBasedLoyaltyPolicy {

    public CardTier determineTier(CustomerCard card) {
        double spent = card.getTotalSpend();

        if (spent >= 1000) return CardTier.GOLD;
        if (spent >= 500) return CardTier.SILVER;
        return CardTier.BRONZE;
    }
}
