package com.team13.softwarecraftmanship.infrastructure.adapter;

import com.team13.softwarecraftmanship.domain.model.Game;
import com.team13.softwarecraftmanship.domain.repository.GameRepository;
import com.team13.softwarecraftmanship.infrastructure.entity.GameEntity;
import com.team13.softwarecraftmanship.infrastructure.repository.JpaGameRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class GameRepositoryAdapter implements GameRepository {

    private final JpaGameRepository jpa;

    public GameRepositoryAdapter(JpaGameRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Game save(Game game) {
        GameEntity saved = jpa.save(GameEntity.fromDomain(game));
        return saved.toDomain();
    }

    @Override
    public List<Game> findAll() {
        return jpa.findAll().stream().map(GameEntity::toDomain).toList();
    }

    @Override
    public Optional<Game> findById(Long id) {
        return jpa.findById(id).map(GameEntity::toDomain);
    }

    @Override
    public List<Game> findByTitleIgnoreCase(String title) {
        return jpa.findByTitleIgnoreCase(title)  
                .stream()
                .map(GameEntity::toDomain)
                .toList();
    }

    @Override
    public Optional<Game> findByTitlePlatformAndSecondHand(String title, String platform, boolean secondHand) {
        return jpa.findByTitleIgnoreCaseAndPlatformIgnoreCaseAndSecondHand(title, platform, secondHand)
                .map(GameEntity::toDomain);
    }
}
