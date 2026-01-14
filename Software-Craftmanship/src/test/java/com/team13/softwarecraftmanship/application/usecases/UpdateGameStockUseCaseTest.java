package com.team13.softwarecraftmanship.application.usecases;

import com.team13.softwarecraftmanship.application.commands.UpdateGameStockUseCase;
import com.team13.softwarecraftmanship.domain.model.Game;
import com.team13.softwarecraftmanship.domain.repository.GameRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;

import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UpdateGameStockUseCaseTest {

    @Mock GameRepository gameRepository;

    @InjectMocks UpdateGameStockUseCase useCase;

    @Test
    void throwsWhenGameNotFound() {
        when(gameRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> useCase.addToStock(1L, 5, "sale"));
    }

    @Test
    void increasesSaleStock() {
        Game game = mock(Game.class);
        when(gameRepository.findById(1L)).thenReturn(Optional.of(game));
        when(gameRepository.save(game)).thenReturn(game);
        when(game.getStockForSale()).thenReturn(10);

        Game result = useCase.addToStock(1L, 5, "sale");

        verify(game).setStockForSale(15);
        verify(gameRepository).save(game);
        assertSame(game, result);
    }

    @Test
    void increasesRentStock() {
        Game game = mock(Game.class);
        when(gameRepository.findById(1L)).thenReturn(Optional.of(game));
        when(gameRepository.save(game)).thenReturn(game);
        when(game.getStockForRent()).thenReturn(3);

        Game result = useCase.addToStock(1L, 2, "rent");

        verify(game).setStockForRent(5);
        verify(gameRepository).save(game);
        assertSame(game, result);
    }

    @Test
    void negativeAmountsClampToZero() {
        Game game = mock(Game.class);
        when(gameRepository.findById(1L)).thenReturn(Optional.of(game));
        when(gameRepository.save(game)).thenReturn(game);

        when(game.getStockForSale()).thenReturn(2);

        useCase.addToStock(1L, -10, "sale");

        verify(game).setStockForSale(0); 
    }
}
