package com.team13.softwarecraftmanship.infrastructure.adapter;

import com.team13.softwarecraftmanship.domain.model.Rental;
import com.team13.softwarecraftmanship.domain.repository.RentalRepository;
import com.team13.softwarecraftmanship.infrastructure.entity.RentalEntity;
import com.team13.softwarecraftmanship.infrastructure.repository.JpaRentalRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RentalRepositoryAdapter implements RentalRepository {

    private final JpaRentalRepository jpa;

    public RentalRepositoryAdapter(JpaRentalRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Rental save(Rental rental) {
        return jpa.save(RentalEntity.fromDomain(rental)).toDomain();
    }

    @Override
    public Rental findById(Long id) {
        return jpa.findById(id)
                .map(RentalEntity::toDomain)
                .orElse(null);
    }

    @Override
    public List<Rental> findByCustomerEmail(String email) {
        return jpa.findByCustomer_Email(email)
                .stream()
                .map(RentalEntity::toDomain)
                .toList();
    }

    @Override
    public List<Rental> findByGameTitle(String title) {
        return jpa.findByGame_Title(title)
                .stream()
                .map(RentalEntity::toDomain)
                .toList();
    }

    @Override
    public java.util.Optional<Rental> findReturnedByGameAndCustomer(Long gameId, Long customerId) {
        return jpa.findTopByGame_IdAndCustomer_IdAndReturnedTrueOrderByIdDesc(gameId, customerId)
                .map(RentalEntity::toDomain);
    }
}
