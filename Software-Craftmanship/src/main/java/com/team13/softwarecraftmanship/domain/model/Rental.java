package com.team13.softwarecraftmanship.domain.model;

import java.time.LocalDate;

import com.team13.softwarecraftmanship.domain.events.DomainResult;
import com.team13.softwarecraftmanship.domain.events.GameRentedEvent;

public class Rental {

    private Long id;
    private Game game;
    private Customer customer;
    private LocalDate rentalDate;
    private LocalDate returnDate;
    private double price;
    private boolean returned;

    private Rental(Builder builder) {
        this.id = builder.id;
        this.game = builder.game;
        this.customer = builder.customer;
        this.rentalDate = builder.rentalDate;
        this.returnDate = builder.returnDate;
        this.price = builder.price;
        this.returned = builder.returned;
    }

    public static class Builder {
        private Long id;
        private Game game;
        private Customer customer;
        private LocalDate rentalDate;
        private LocalDate returnDate;
        private double price;
    private boolean returned = false;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder game(Game game) {
            this.game = game;
            return this;
        }

        public Builder customer(Customer customer) {
            this.customer = customer;
            return this;
        }

        public Builder rentalDate(LocalDate rentalDate) {
            this.rentalDate = rentalDate;
            return this;
        }

        public Builder returnDate(LocalDate returnDate) {
            this.returnDate = returnDate;
            return this;
        }

        public Builder price(double price) {
            this.price = price;
            return this;
        }

        public Builder returned(boolean returned) {
            this.returned = returned;
            return this;
        }

        public Rental build() {
            return new Rental(this);
        }
    }

    public Long getId() { return id; }
    public Game getGame() { return game; }
    public Customer getCustomer() { return customer; }
    public LocalDate getRentalDate() { return rentalDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public double getPrice() { return price; }
    public boolean isReturned() { return returned; }

    public void setId(Long id) { this.id = id; }

    // hier een static method om een nieuwe rental aan te maken en een event te returnen
    public static DomainResult<Rental> createNew(
        Game game,
        Customer customer,
        LocalDate rentalDate,
        LocalDate returnDate,
        double price
) {
    Rental rental = new Rental.Builder()
            .game(game)
            .customer(customer)
            .rentalDate(rentalDate)
            .returnDate(returnDate)
            .price(price)
            .returned(false)
            .build();

    GameRentedEvent event = new GameRentedEvent(
            game.getId(),
            customer.getId(),
            price
    );

    return new DomainResult<>(rental, event);
}

}
