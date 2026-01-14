package com.team13.softwarecraftmanship.application.queries;

import com.team13.softwarecraftmanship.domain.model.Game;
import com.team13.softwarecraftmanship.domain.repository.GameRepository;

import java.util.List;

public class GetAllGamesUseCase {

    private final GameRepository gameRepository;

    public GetAllGamesUseCase(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public List<Game> execute() {
        return gameRepository.findAll();
    }
}
