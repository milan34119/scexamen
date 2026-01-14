package com.team13.softwarecraftmanship.domain.model;

public class CustomerCard {

    private double totalSpend;
    private CardTier tier;
    private int points;

    public CustomerCard(double totalSpend, CardTier tier) {
        this.totalSpend = totalSpend;
        this.tier = tier;
        this.points = (int)(totalSpend/10);
    }

    public double getTotalSpend() {
        return totalSpend;
    }

    public CardTier getTier() {
        return tier;
    }

    public int getPoints() { 
        return points;
    }

    public void increaseSpend(double amount) {
        this.totalSpend += amount;
        this.points += (int)(amount / 10);
    }

    public void setTier(CardTier tier) {
        this.tier = tier;
    }
}
