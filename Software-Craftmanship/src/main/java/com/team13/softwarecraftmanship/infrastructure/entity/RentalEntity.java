package com.team13.softwarecraftmanship.infrastructure.entity;

import com.team13.softwarecraftmanship.domain.model.Rental;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "rentals")
public class RentalEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "game_id")
    private GameEntity game;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private CustomerEntity customer;

    private LocalDate rentalDate;
    private LocalDate returnDate;
    private double price;
    private boolean returned;

    public RentalEntity() {}

    public static RentalEntity fromDomain(Rental rental) {
        RentalEntity e = new RentalEntity();
        e.id = rental.getId();
        e.rentalDate = rental.getRentalDate();
        e.returnDate = rental.getReturnDate();
        e.price = rental.getPrice();
    e.returned = rental.isReturned();
        e.game = GameEntity.fromDomain(rental.getGame());
        e.customer = CustomerEntity.fromDomain(rental.getCustomer());
        return e;
    }

    public Rental toDomain() {
        return new Rental.Builder()
                .id(id)
                .game(game.toDomain())
                .customer(customer.toDomain())
                .rentalDate(rentalDate)
                .returnDate(returnDate)
                .price(price)
        .returned(returned)
                .build();
    }
}
