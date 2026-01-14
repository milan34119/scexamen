package com.team13.softwarecraftmanship.domain.model;

public class Promotion {

    private Long id;
    private String description;
    private double discountPercentage;

    public Promotion(Long id, String description, double discountPercentage) {
        this.id = id;
        this.description = description;
        this.discountPercentage = discountPercentage;
    }

    public double getDiscountPercentage() { 
        return discountPercentage; 
    }
    
    public String getDescription() { 
        return description; 
    }
    
}
