package com.team13.softwarecraftmanship.application.usecases;

import com.team13.softwarecraftmanship.application.commands.RentGameUseCase;
import com.team13.softwarecraftmanship.application.commands.UpdateCustomerSpendUseCase;
import com.team13.softwarecraftmanship.domain.model.*;
import com.team13.softwarecraftmanship.domain.repository.CustomerRepository;
import com.team13.softwarecraftmanship.domain.repository.GameRepository;
import com.team13.softwarecraftmanship.domain.repository.RentalRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;

import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RentGameUseCaseTest {

    @Mock GameRepository gameRepository;
    @Mock CustomerRepository customerRepository;
    @Mock RentalRepository rentalRepository;
    @Mock UpdateCustomerSpendUseCase updateCustomerSpendUseCase;

    @InjectMocks RentGameUseCase useCase;

    @Test
    void throwsWhenGameNotFound() {
        when(gameRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> useCase.execute(1L, 2L, LocalDate.now()));
    }

    @Test
    void throwsWhenCustomerNotFound() {
        Game game = mock(Game.class);
        when(gameRepository.findById(1L)).thenReturn(Optional.of(game));
        when(customerRepository.findById(2L)).thenReturn(null);

        assertThrows(IllegalArgumentException.class,
                () -> useCase.execute(1L, 2L, LocalDate.now()));
    }

    @Test
    void throwsWhenGameNotAvailableForRent() {
        Game game = mock(Game.class);
        when(gameRepository.findById(1L)).thenReturn(Optional.of(game));
        when(customerRepository.findById(2L)).thenReturn(mock(Customer.class));
        when(game.isAvailableForRent()).thenReturn(false);

        assertThrows(IllegalStateException.class,
                () -> useCase.execute(1L, 2L, LocalDate.now()));
    }

    @Test
    void throwsWhenNoStockForRent() {
        Game game = mock(Game.class);
        Customer customer = mock(Customer.class);

        when(gameRepository.findById(1L)).thenReturn(Optional.of(game));
        when(customerRepository.findById(2L)).thenReturn(customer);

        when(game.isAvailableForRent()).thenReturn(true);
        when(game.getStockForRent()).thenReturn(0);

        assertThrows(IllegalStateException.class,
                () -> useCase.execute(1L, 2L, LocalDate.now()));
    }

    @Test
    void rentsGameAndAppliesDiscountAndUpdatesSpend() {
        Game game = mock(Game.class);
        Customer customer = mock(Customer.class);
        CustomerCard card = new CustomerCard(0, CardTier.GOLD);

        when(gameRepository.findById(1L)).thenReturn(Optional.of(game));
        when(customerRepository.findById(2L)).thenReturn(customer);

        when(game.isAvailableForRent()).thenReturn(true);
        when(game.getStockForRent()).thenReturn(5);

        when(game.getRentPrice()).thenReturn(10.0);

        when(customer.hasCustomerCard()).thenReturn(true);
        when(customer.getCustomerCard()).thenReturn(card);

        Rental savedRental = mock(Rental.class);

        when(rentalRepository.findReturnedByGameAndCustomer(1L, 2L))
                .thenReturn(Optional.empty());

        when(rentalRepository.save(any(Rental.class))).thenReturn(savedRental);

        Rental result = useCase.execute(1L, 2L, LocalDate.now().plusDays(5));

        verify(game).decreaseRentStock();
        verify(gameRepository).save(game);
        verify(rentalRepository).save(any(Rental.class));
        verify(updateCustomerSpendUseCase).execute(eq(2L), eq(10.0 * (1 - 0.05))); 

        assertSame(savedRental, result);
    }
}
