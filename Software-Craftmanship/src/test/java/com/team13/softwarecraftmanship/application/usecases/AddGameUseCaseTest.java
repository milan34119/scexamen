package com.team13.softwarecraftmanship.application.usecases;

import com.team13.softwarecraftmanship.application.commands.AddGameUseCase;
import com.team13.softwarecraftmanship.domain.model.Game;
import com.team13.softwarecraftmanship.domain.repository.GameRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AddGameUseCaseTest {

    @Mock
    GameRepository gameRepository;

    @InjectMocks
    AddGameUseCase useCase;

    @Test
    void increasesStockWhenGameAlreadyExists() {
        Game existingGame = new Game.Builder()
                .title("Halo")
                .platform("Xbox")
                .price(50)
                .releaseDate(LocalDate.now())
                .stockForSale(1)
                .build();

        when(gameRepository.findByTitlePlatformAndSecondHand("Halo", "Xbox", false))
                .thenReturn(Optional.of(existingGame));

        when(gameRepository.save(existingGame))
                .thenReturn(existingGame);

        Game result = useCase.execute("Halo", "Xbox", 50, false, LocalDate.now(), 0);

        assertEquals(2, result.getStockForSale());
        verify(gameRepository).save(existingGame);
    }

    @Test
    void createsNewGameWhenNotExisting() {
        when(gameRepository.findByTitlePlatformAndSecondHand("Halo", "Xbox", false))
                .thenReturn(Optional.empty());

        when(gameRepository.save(any(Game.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Game result = useCase.execute("Halo", "Xbox", 50, false, LocalDate.now(), 3);

        assertEquals("Halo", result.getTitle());
        assertEquals("Xbox", result.getPlatform());
        assertEquals(50, result.getPrice());
        assertEquals(3, result.getStockForSale());
        assertEquals(0, result.getStockForRent());

        verify(gameRepository).save(any(Game.class));
    }
}
