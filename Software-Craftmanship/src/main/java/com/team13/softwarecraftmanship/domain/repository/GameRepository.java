package com.team13.softwarecraftmanship.domain.repository;

import com.team13.softwarecraftmanship.domain.model.Game;

import java.util.List;
import java.util.Optional;

public interface GameRepository {
    Game save(Game game);
    List<Game> findAll();
    Optional<Game> findById(Long id);
    List<Game> findByTitleIgnoreCase(String title);
    Optional<Game> findByTitlePlatformAndSecondHand(String title, String platform, boolean secondHand);
}
