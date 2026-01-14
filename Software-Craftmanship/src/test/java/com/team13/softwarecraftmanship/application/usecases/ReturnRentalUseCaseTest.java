package com.team13.softwarecraftmanship.application.usecases;

import com.team13.softwarecraftmanship.application.commands.ReturnRentalUseCase;
import com.team13.softwarecraftmanship.domain.model.*;
import com.team13.softwarecraftmanship.domain.repository.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ReturnRentalUseCaseTest {

    @Mock RentalRepository rentalRepository;
    @Mock GameRepository gameRepository;

    @InjectMocks ReturnRentalUseCase useCase;

    @Test
    void throwsWhenRentalNotFound() {
        when(rentalRepository.findById(1L)).thenReturn(null);

        assertThrows(IllegalArgumentException.class,
                () -> useCase.execute(1L));
    }

    @Test
    void throwsWhenAlreadyReturned() {
        Rental rental = mock(Rental.class);
        when(rentalRepository.findById(1L)).thenReturn(rental);
        when(rental.isReturned()).thenReturn(true);

        assertThrows(IllegalStateException.class,
                () -> useCase.execute(1L));
    }

    @Test
    void returnsGameAndAppliesLateFee() {
        Game game = mock(Game.class);
        Customer customer = mock(Customer.class);

        Rental rental = new Rental.Builder()
                .id(1L)
                .game(game)
                .customer(customer)
                .rentalDate(LocalDate.now().minusDays(10))
                .returnDate(LocalDate.now().minusDays(5))   // Exp return 5 days ago
                .price(10.0)
                .returned(false)
                .build();

        when(rentalRepository.findById(1L)).thenReturn(rental);
        when(rentalRepository.save(any(Rental.class))).thenAnswer(inv -> inv.getArgument(0));

        Rental updated = useCase.execute(1L);

        verify(game).increaseRentStock();
        verify(gameRepository).save(game);

        assertEquals(25.0, updated.getPrice());
        assertTrue(updated.isReturned());
    }
}
