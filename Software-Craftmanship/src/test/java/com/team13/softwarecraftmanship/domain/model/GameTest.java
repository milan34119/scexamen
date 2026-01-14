package com.team13.softwarecraftmanship.domain.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    private Game.Builder baseBuilder() {
        return new Game.Builder()
                .id(1L)
                .title("The Witcher 3")
                .platform("PC")
                .price(60.0)
                .releaseDate(LocalDate.of(2015, 5, 19));
    }

    @Test
    void builderRequiresTitlePlatformAndReleaseDate() {
        Game.Builder builderMissingTitle = new Game.Builder()
                .platform("PC")
                .price(60.0)
                .releaseDate(LocalDate.now());

        assertThrows(IllegalStateException.class, builderMissingTitle::build);

        Game.Builder builderMissingPlatform = new Game.Builder()
                .title("Game")
                .price(60.0)
                .releaseDate(LocalDate.now());

        assertThrows(IllegalStateException.class, builderMissingPlatform::build);

        Game.Builder builderMissingRelease = new Game.Builder()
                .title("Game")
                .platform("PC")
                .price(60.0);

        assertThrows(IllegalStateException.class, builderMissingRelease::build);
    }

    @Test
    void builderRejectsNegativePrice() {
        Game.Builder builder = new Game.Builder()
                .title("Game")
                .platform("PC")
                .price(-5.0)
                .releaseDate(LocalDate.now());

        assertThrows(IllegalArgumentException.class, builder::build);
    }

    @Test
    void rentPriceIsCalculatedAsFifteenPercentOfPriceByDefault() {
        Game game = baseBuilder().build();

        assertEquals(60.0, game.getPrice());
        assertEquals(9.0, game.getRentPrice(), 0.0001); // 15% van 60
    }

    @Test
    void explicitRentPriceOverridesCalculatedOne() {
        Game game = baseBuilder()
                .rentPrice(12.5)
                .build();

        assertEquals(60.0, game.getPrice());
        assertEquals(12.5, game.getRentPrice(), 0.0001);
    }

    @Test
    void availabilityReflectsInitialStock() {
        Game game = baseBuilder()
                .stockForSale(0)
                .stockForRent(2)
                .build();

        assertFalse(game.isAvailableForSale());
        assertTrue(game.isAvailableForRent());
        assertEquals(0, game.getStockForSale());
        assertEquals(2, game.getStockForRent());
    }

    @Test
    void setStockForSaleAndRentClampToZeroAndUpdateAvailability() {
        Game game = baseBuilder()
                .stockForSale(1)
                .stockForRent(1)
                .build();

        assertTrue(game.isAvailableForSale());
        assertTrue(game.isAvailableForRent());

        game.setStockForSale(-10);
        game.setStockForRent(0);

        assertEquals(0, game.getStockForSale());
        assertEquals(0, game.getStockForRent());
        assertFalse(game.isAvailableForSale());
        assertFalse(game.isAvailableForRent());
    }

    @Test
    void increaseAndDecreaseSaleStockUpdateAvailability() {
        Game game = baseBuilder()
                .stockForSale(1)
                .stockForRent(0)
                .build();

        assertTrue(game.isAvailableForSale());
        assertFalse(game.isAvailableForRent());

        game.decreaseSaleStock(); 
        assertEquals(0, game.getStockForSale());
        assertFalse(game.isAvailableForSale());

        game.increaseSaleStock(); 
        assertEquals(1, game.getStockForSale());
        assertTrue(game.isAvailableForSale());
    }

    @Test
    void decreaseSaleStockThrowsWhenNoStock() {
        Game game = baseBuilder()
                .stockForSale(0)
                .build();

        assertThrows(IllegalStateException.class, game::decreaseSaleStock);
        assertThrows(IllegalStateException.class, game::markAsSold);
    }

    @Test
    void increaseAndDecreaseRentStockUpdateAvailability() {
        Game game = baseBuilder()
                .stockForSale(0)
                .stockForRent(1)
                .build();

        assertFalse(game.isAvailableForSale());
        assertTrue(game.isAvailableForRent());

        game.decreaseRentStock();
        assertEquals(0, game.getStockForRent());
        assertFalse(game.isAvailableForRent());

        game.increaseRentStock();
        assertEquals(1, game.getStockForRent());
        assertTrue(game.isAvailableForRent());
    }

    @Test
    void decreaseRentStockThrowsWhenNoStock() {
        Game game = baseBuilder()
                .stockForRent(0)
                .build();

        assertThrows(IllegalStateException.class, game::decreaseRentStock);
        assertThrows(IllegalStateException.class, game::markAsRent);
    }

    @Test
    void toStringContainsTitlePlatformAndPrice() {
        Game game = baseBuilder()
                .secondHand(true)
                .build();

        String text = game.toString();

        assertTrue(text.contains("The Witcher 3"));
        assertTrue(text.contains("PC"));
        assertTrue(text.contains("€60.0"));
        assertTrue(text.contains("2e hands"));
    }
}
