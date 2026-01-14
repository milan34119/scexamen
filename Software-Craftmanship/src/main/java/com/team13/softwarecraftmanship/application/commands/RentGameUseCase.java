package com.team13.softwarecraftmanship.application.commands;

import com.team13.softwarecraftmanship.application.handlers.UpdateCustomerSpendOnGameRentedHandler;
import com.team13.softwarecraftmanship.domain.events.DomainResult;
import com.team13.softwarecraftmanship.domain.events.GameRentedEvent;
import com.team13.softwarecraftmanship.domain.model.Customer;
import com.team13.softwarecraftmanship.domain.model.Game;
import com.team13.softwarecraftmanship.domain.model.Rental;
import com.team13.softwarecraftmanship.domain.repository.CustomerRepository;
import com.team13.softwarecraftmanship.domain.repository.GameRepository;
import com.team13.softwarecraftmanship.domain.repository.RentalRepository;

import java.time.LocalDate;

public class RentGameUseCase {

    private final GameRepository gameRepository;
    private final CustomerRepository customerRepository;
    private final RentalRepository rentalRepository;

    private final UpdateCustomerSpendOnGameRentedHandler eventHandler;

    public RentGameUseCase(GameRepository gameRepository,
                           CustomerRepository customerRepository,
                           RentalRepository rentalRepository,
                           UpdateCustomerSpendOnGameRentedHandler eventHandler) {
        this.gameRepository = gameRepository;
        this.customerRepository = customerRepository;
        this.rentalRepository = rentalRepository;
        this.eventHandler = eventHandler;
    }

    public Rental execute(Long gameId, Long customerId, LocalDate returnDate) {

        Game game = gameRepository.findById(gameId).orElse(null);
        if (game == null) {
            throw new IllegalArgumentException("Game not found: " + gameId);
        }

        Customer customer = customerRepository.findById(customerId);
        if (customer == null) {
            throw new IllegalArgumentException("Customer not found: " + customerId);
        }

        if (!game.isAvailableForRent()) {
            throw new IllegalStateException("Game not available for rent: " + game.getTitle());
        }

        if (game.getStockForRent() <= 0) {
            throw new IllegalStateException("No stock available for rent: " + game.getTitle());
        }

        double discountPct = customer.hasCustomerCard()
                ? (customer.getCustomerCard().getTier().getDiscountPercentage() / 100.0)
                : 0.0;

        double finalPrice = roundToCents(game.getRentPrice() * (1.0 - discountPct));

        game.decreaseRentStock();
        gameRepository.save(game);

        DomainResult<Rental> result = Rental.createNew(
                game,
                customer,
                LocalDate.now(),
                returnDate,
                finalPrice
        );

        Rental rentalToSave = result.entity();
        Rental savedRental = rentalRepository.save(rentalToSave);

        GameRentedEvent event = (GameRentedEvent) result.event();
        eventHandler.handle(event);

        return savedRental;
    }

    private double roundToCents(double amount) {
        return Math.round(amount * 100.0) / 100.0;
    }
}
