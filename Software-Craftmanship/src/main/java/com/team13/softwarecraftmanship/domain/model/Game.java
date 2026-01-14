package com.team13.softwarecraftmanship.domain.model;

import java.time.LocalDate;

public class Game {
    private Long id;
    private String title;
    private String platform;
    private double price;
    private double rentPrice;
    private boolean secondHand;
    private LocalDate releaseDate;
    private boolean availableForSale;
    private boolean availableForRent;
    private int stockForSale;
    private int stockForRent;

    private Game(Builder builder) {
        this.id = builder.id;
        this.title = builder.title;
        this.platform = builder.platform;
        this.price = builder.price;
        this.rentPrice = builder.rentPrice;
        this.secondHand = builder.secondHand;
        this.releaseDate = builder.releaseDate;
        this.availableForSale = builder.availableForSale;
        this.availableForRent = builder.availableForRent;
        this.stockForSale = builder.stockForSale;
        this.stockForRent = builder.stockForRent;
        syncAvailabilityWithStock();
    }

public static class Builder {
    private Long id;
    private String title;
    private String platform;
    private double price;
    private double rentPrice;
    private boolean secondHand;
    private LocalDate releaseDate;
    private boolean availableForSale = true;
    private boolean availableForRent = true;
    private int stockForSale = 0;
    private int stockForRent = 0;

    public Builder id(Long id) {
        this.id = id;
        return this;
    }

    public Builder title(String title) {
        this.title = title;
        return this;
    }

    public Builder platform(String platform) {
        this.platform = platform;
        return this;
    }

    public Builder price(double price) {
        this.price = price;
        this.rentPrice = price * 0.15;   // <--- hier wordt rentPrice automatisch berekend (15% van verkoopprijs)
        return this;
    }

    public Builder secondHand(boolean secondHand) {
        this.secondHand = secondHand;
        return this;
    }

    public Builder releaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
        return this;
    }

    public Builder availableForSale(boolean availableForSale) {
        this.availableForSale = availableForSale;
        return this;
    }

    public Builder availableForRent(boolean availableForRent) {
        this.availableForRent = availableForRent;
        return this;
    }

    public Builder rentPrice(double rentPrice) {
        this.rentPrice = rentPrice;
    return this;
    }

    public Builder stockForSale(int stockForSale) { this.stockForSale = stockForSale; return this; }
    public Builder stockForRent(int stockForRent) { this.stockForRent = stockForRent; return this; }

    public Game build() {
        if (title == null || platform == null || releaseDate == null) {
            throw new IllegalStateException("Title, platform, and release date are required.");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        return new Game(this);
    }
}

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getPlatform() { return platform; }
    public double getPrice() { return price; }
    public double getRentPrice() { return rentPrice; }
    public boolean isSecondHand() { return secondHand; }
    public LocalDate getReleaseDate() { return releaseDate; }
    public boolean isAvailableForSale() { return availableForSale; }
    public boolean isAvailableForRent() { return availableForRent; }
    public int getStockForSale() { return stockForSale; }
    public int getStockForRent() { return stockForRent; }

    public void setId(Long id) { this.id = id; }
    public void setAvailableForSale(boolean availableForSale) { this.availableForSale = availableForSale; }
    public void setAvailableForRent(boolean availableForRent) { this.availableForRent = availableForRent; }
    public void setStockForSale(int value) { this.stockForSale = Math.max(0, value); syncAvailabilityWithStock(); }
    public void setStockForRent(int value) { this.stockForRent = Math.max(0, value); syncAvailabilityWithStock(); }

    public void markAsSold() { decreaseSaleStock(); }
    public void markAsRent() { decreaseRentStock(); }

    public void increaseSaleStock() { this.stockForSale += 1; syncAvailabilityWithStock(); }
    public void decreaseSaleStock() {
        if (this.stockForSale <= 0) { throw new IllegalStateException("No stock available for sale"); }
        this.stockForSale -= 1; syncAvailabilityWithStock();
    }
    public void increaseRentStock() { this.stockForRent += 1; syncAvailabilityWithStock(); }
    public void decreaseRentStock() {
        if (this.stockForRent <= 0) { throw new IllegalStateException("No stock available for rent"); }
        this.stockForRent -= 1; syncAvailabilityWithStock();
    }

    private void syncAvailabilityWithStock() {
        this.availableForSale = this.stockForSale > 0;
        this.availableForRent = this.stockForRent > 0;
    }

    @Override
    public String toString() {
        return title + " (" + platform + ") - €" + price + (secondHand ? " [2e hands]" : "");
    }
}
