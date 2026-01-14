package com.team13.softwarecraftmanship.application.commands;

import com.team13.softwarecraftmanship.domain.model.Game;
import com.team13.softwarecraftmanship.domain.repository.GameRepository;

import java.util.List;
public class MarkGameAsSoldUseCase {

    private final GameRepository gameRepository;

    public MarkGameAsSoldUseCase(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public Game execute(Long gameId) {
        Game game = gameRepository.findById(gameId)
                .orElseThrow(() -> new IllegalArgumentException("Game not found with id: " + gameId));
        if (!game.isAvailableForSale() || game.getStockForSale() <= 0) {
            throw new IllegalStateException("Game not available for sale");
        }
        
        game.decreaseSaleStock();
        return gameRepository.save(game);
        

    }
}
