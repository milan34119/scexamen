package com.team13.softwarecraftmanship.application.commands;

import com.team13.softwarecraftmanship.domain.model.Game;
import com.team13.softwarecraftmanship.domain.repository.GameRepository;

import java.time.LocalDate;

public class AddGameUseCase {

    private final GameRepository gameRepository;

    public AddGameUseCase(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public Game execute(String title, String platform, double price, boolean secondHand, LocalDate releaseDate, int stock) {
        return gameRepository.findByTitlePlatformAndSecondHand(title, platform, secondHand)
                .map(existing -> {
                    existing.increaseSaleStock();
                    return gameRepository.save(existing);
                })
                .orElseGet(() -> {
                    int initialSale = (stock > 0) ? stock : 1;
                    int initialRent = 0;
                    Game game = new Game.Builder()
                            .title(title)
                            .platform(platform)
                            .price(price)
                            .secondHand(secondHand)
                            .releaseDate(releaseDate)
                            .stockForSale(initialSale)
                            .stockForRent(initialRent)
                            .build();
                    return gameRepository.save(game);
                });
    }
}
