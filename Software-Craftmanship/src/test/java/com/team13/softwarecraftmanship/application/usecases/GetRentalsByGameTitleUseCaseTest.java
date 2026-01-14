package com.team13.softwarecraftmanship.application.usecases;

import com.team13.softwarecraftmanship.application.queries.GetRentalsByGameTitleUseCase;
import com.team13.softwarecraftmanship.domain.model.Rental;
import com.team13.softwarecraftmanship.domain.repository.RentalRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GetRentalsByGameTitleUseCaseTest {

    @Mock
    RentalRepository rentalRepository;

    @InjectMocks
    GetRentalsByGameTitleUseCase useCase;

    @Test
    void returnsRentalsForGameTitle() {
        List<Rental> rentals = List.of(mock(Rental.class));

        when(rentalRepository.findByGameTitle("Halo")).thenReturn(rentals);

        List<Rental> result = useCase.execute("Halo");

        assertEquals(rentals, result);
        verify(rentalRepository).findByGameTitle("Halo");
    }
}
