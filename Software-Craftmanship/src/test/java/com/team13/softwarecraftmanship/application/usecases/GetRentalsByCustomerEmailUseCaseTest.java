package com.team13.softwarecraftmanship.application.usecases;

import com.team13.softwarecraftmanship.application.queries.GetRentalsByCustomerEmailUseCase;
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
class GetRentalsByCustomerEmailUseCaseTest {

    @Mock
    RentalRepository rentalRepository;

    @InjectMocks
    GetRentalsByCustomerEmailUseCase useCase;

    @Test
    void returnsRentalsForEmail() {
        List<Rental> rentals = List.of(mock(Rental.class), mock(Rental.class));

        when(rentalRepository.findByCustomerEmail("test@example.com"))
                .thenReturn(rentals);

        List<Rental> result = useCase.execute("test@example.com");

        assertEquals(rentals, result);
        verify(rentalRepository).findByCustomerEmail("test@example.com");
    }
}
