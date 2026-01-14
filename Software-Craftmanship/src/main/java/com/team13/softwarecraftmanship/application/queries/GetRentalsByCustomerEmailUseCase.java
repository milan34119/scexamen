package com.team13.softwarecraftmanship.application.queries;

import com.team13.softwarecraftmanship.domain.model.Rental;
import com.team13.softwarecraftmanship.domain.repository.RentalRepository;

import java.util.List;

public class GetRentalsByCustomerEmailUseCase {
    private final RentalRepository rentalRepository;

    public GetRentalsByCustomerEmailUseCase(RentalRepository rentalRepository) {
        this.rentalRepository = rentalRepository;
    }

    public List<Rental> execute(String email) {
        return rentalRepository.findByCustomerEmail(email);
    }
}
