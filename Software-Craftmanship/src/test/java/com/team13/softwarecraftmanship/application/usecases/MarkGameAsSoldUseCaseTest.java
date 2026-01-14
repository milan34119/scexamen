package com.team13.softwarecraftmanship.application.usecases;

import com.team13.softwarecraftmanship.application.commands.MarkGameAsSoldUseCase;
import com.team13.softwarecraftmanship.domain.model.Game;
import com.team13.softwarecraftmanship.domain.repository.GameRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MarkGameAsSoldUseCaseTest {

    @Mock
    GameRepository gameRepository;

    @InjectMocks
    MarkGameAsSoldUseCase useCase;

    @Test
    void throwsExceptionWhenGameNotFound() {
        when(gameRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> useCase.execute(1L)
        );
    }

    @Test
    void throwsExceptionWhenGameNotAvailableForSale() {
        Game game = mock(Game.class);

        when(gameRepository.findById(1L)).thenReturn(Optional.of(game));
        when(game.isAvailableForSale()).thenReturn(false); 

        assertThrows(IllegalStateException.class,
                () -> useCase.execute(1L)
        );

        verify(gameRepository).findById(1L);
    }


    @Test
    void decreasesStockAndSavesGameWhenAvailable() {
        Game game = mock(Game.class);

        when(gameRepository.findById(1L)).thenReturn(Optional.of(game));
        when(game.isAvailableForSale()).thenReturn(true);
        when(game.getStockForSale()).thenReturn(3);
        when(gameRepository.save(game)).thenReturn(game);

        Game result = useCase.execute(1L);

        verify(game).decreaseSaleStock();
        verify(gameRepository).save(game);
        assertSame(game, result);
    }
}
