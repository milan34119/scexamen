package com.team13.softwarecraftmanship.domain.repository;

import com.team13.softwarecraftmanship.domain.model.Rental;

import java.util.List;

public interface RentalRepository {
    Rental save(Rental rental);
    Rental findById(Long id);
    List<Rental> findByCustomerEmail(String email);
    List<Rental> findByGameTitle(String title);
    java.util.Optional<Rental> findReturnedByGameAndCustomer(Long gameId, Long customerId);
}
