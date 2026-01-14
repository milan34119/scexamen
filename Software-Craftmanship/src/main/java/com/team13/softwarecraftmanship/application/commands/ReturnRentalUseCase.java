package com.team13.softwarecraftmanship.application.commands;

import com.team13.softwarecraftmanship.domain.model.Game;
import com.team13.softwarecraftmanship.domain.model.Rental;
import com.team13.softwarecraftmanship.domain.repository.GameRepository;
import com.team13.softwarecraftmanship.domain.repository.RentalRepository;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ReturnRentalUseCase {

    private final RentalRepository rentalRepository;
    private final GameRepository gameRepository;

    public ReturnRentalUseCase(RentalRepository rentalRepository, GameRepository gameRepository) {
        this.rentalRepository = rentalRepository;
        this.gameRepository = gameRepository;
    }

    public Rental execute(Long rentalId) {
        Rental existing = rentalRepository.findById(rentalId);
        if (existing == null) {
            throw new IllegalArgumentException("Rental not found: " + rentalId);
        }

        if (existing.isReturned()) {
            throw new IllegalStateException("Rental already returned");
        }

        Game game = existing.getGame();
        game.increaseRentStock();
        gameRepository.save(game);

        // check als customer te laat is met return, en bereken boete
        LocalDate expectedReturn = existing.getReturnDate();
        LocalDate actualReturn = LocalDate.now();
    
        // LocalDate actualReturn = LocalDate.now().plusDays(20); // test late return voor boete

        long daysLate = 0;
        if (expectedReturn != null && actualReturn.isAfter(expectedReturn)) {
            daysLate = ChronoUnit.DAYS.between(expectedReturn, actualReturn);
        }

        double finalPrice = existing.getPrice();
        if (daysLate > 0) {
            finalPrice = roundToCents(existing.getPrice() + (existing.getPrice() * 0.3 * daysLate));
        }

        // rental return date op vandaag zetten
        Rental updated = new Rental.Builder()
                .id(existing.getId())
                .game(game)
                .customer(existing.getCustomer())
                .rentalDate(existing.getRentalDate())
                .returnDate(actualReturn)
                .price(finalPrice)
                .returned(true)
                .build();

        return rentalRepository.save(updated);
    }

    private double roundToCents(double amount) {
        return Math.round(amount * 100.0) / 100.0;
    }
}
