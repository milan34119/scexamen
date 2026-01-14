package com.team13.softwarecraftmanship.application.queries;

import com.team13.softwarecraftmanship.domain.model.Game;
import com.team13.softwarecraftmanship.domain.repository.GameRepository;

import java.util.List;
import java.util.stream.Collectors;

public class GetAvailableGamesUseCase {

    private final GameRepository gameRepository;

    public GetAvailableGamesUseCase(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public List<Game> execute() {
        return gameRepository.findAll()
                .stream()
                .filter(game -> game.isAvailableForRent() || game.isAvailableForSale())
                .collect(Collectors.toList());
    }
}
