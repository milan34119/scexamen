package com.team13.softwarecraftmanship.domain.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class RentalTest {

    private Game sampleGame() {
        return new Game.Builder()
                .id(10L)
                .title("Mario Kart")
                .platform("Switch")
                .price(50.0)
                .stockForRent(1)
                .releaseDate(LocalDate.of(2017, 4, 28))
                .build();
    }

    private Customer sampleCustomer() {
        return new Customer.Builder()
                .id(20L)
                .name("Charlie")
                .email("charlie@example.com")
                .build();
    }

    @Test
    void builderCreatesRentalWithGivenFields() {
        Game game = sampleGame();
        Customer customer = sampleCustomer();
        LocalDate rentalDate = LocalDate.of(2024, 1, 10);
        LocalDate returnDate = LocalDate.of(2024, 1, 15);

        Rental rental = new Rental.Builder()
                .id(1L)
                .game(game)
                .customer(customer)
                .rentalDate(rentalDate)
                .returnDate(returnDate)
                .price(9.99)
                .build();

        assertEquals(1L, rental.getId());
        assertSame(game, rental.getGame());
        assertSame(customer, rental.getCustomer());
        assertEquals(rentalDate, rental.getRentalDate());
        assertEquals(returnDate, rental.getReturnDate());
        assertEquals(9.99, rental.getPrice());
        // default returned = false
        assertFalse(rental.isReturned());
    }

    @Test
    void builderCanSetReturnedFlag() {
        Rental rental = new Rental.Builder()
                .id(2L)
                .game(sampleGame())
                .customer(sampleCustomer())
                .rentalDate(LocalDate.now())
                .price(5.0)
                .returned(true)
                .build();

        assertTrue(rental.isReturned());
    }

    @Test
    void setIdUpdatesId() {
        Rental rental = new Rental.Builder()
                .game(sampleGame())
                .customer(sampleCustomer())
                .rentalDate(LocalDate.now())
                .price(5.0)
                .build();

        assertNull(rental.getId());

        rental.setId(99L);

        assertEquals(99L, rental.getId());
    }
}
