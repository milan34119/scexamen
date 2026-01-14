package com.team13.softwarecraftmanship.infrastructure.repository;

import com.team13.softwarecraftmanship.infrastructure.entity.RentalEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaRentalRepository extends JpaRepository<RentalEntity, Long> {

    List<RentalEntity> findByCustomer_Email(String email);

    List<RentalEntity> findByGame_Title(String title);

    java.util.Optional<RentalEntity> findTopByGame_IdAndCustomer_IdAndReturnedTrueOrderByIdDesc(Long gameId, Long customerId);
}
