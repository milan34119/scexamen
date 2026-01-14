package com.team13.softwarecraftmanship.application.commands;

import com.team13.softwarecraftmanship.domain.model.Game;
import com.team13.softwarecraftmanship.domain.repository.GameRepository;

public class UpdateGameStockUseCase {

    private final GameRepository gameRepository;

    public UpdateGameStockUseCase(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public Game addToStock(Long gameId, int amount, String type) {
        Game game = gameRepository.findById(gameId)
                .orElseThrow(() -> new IllegalArgumentException("Game not found: " + gameId));

        if (amount == 0) return game;

        boolean toRent = type != null && type.equalsIgnoreCase("rent");

        if (toRent) {
            int newVal = Math.max(0, game.getStockForRent() + amount);
            game.setStockForRent(newVal);
        } else {
            int newVal = Math.max(0, game.getStockForSale() + amount);
            game.setStockForSale(newVal);
        }
        return gameRepository.save(game);
    }
}
