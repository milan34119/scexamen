package com.team13.softwarecraftmanship.application.queries;

import com.team13.softwarecraftmanship.domain.model.Game;
import com.team13.softwarecraftmanship.domain.repository.GameRepository;

import java.util.List;
import java.util.Optional;

public class FindGameByTitleUseCase {

    private final GameRepository gameRepository;

    public FindGameByTitleUseCase(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public List<Game> execute(String title) {
        return gameRepository.findByTitleIgnoreCase(title);
    }
}
