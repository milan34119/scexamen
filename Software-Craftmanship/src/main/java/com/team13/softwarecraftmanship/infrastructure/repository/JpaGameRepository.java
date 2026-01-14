package com.team13.softwarecraftmanship.infrastructure.repository;

import com.team13.softwarecraftmanship.infrastructure.entity.GameEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaGameRepository extends JpaRepository<GameEntity, Long> {
    List<GameEntity> findByTitleIgnoreCase(String title);
    java.util.Optional<GameEntity> findByTitleIgnoreCaseAndPlatformIgnoreCaseAndSecondHand(String title, String platform, boolean secondHand);
}
