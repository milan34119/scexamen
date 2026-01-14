package com.team13.softwarecraftmanship.application.usecases;

import com.team13.softwarecraftmanship.application.queries.FindGameByTitleUseCase;
import com.team13.softwarecraftmanship.domain.model.Game;
import com.team13.softwarecraftmanship.domain.repository.GameRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FindGameByTitleUseCaseTest {

    @Mock
    GameRepository gameRepository;

    @InjectMocks
    FindGameByTitleUseCase useCase;

    @Test
    void returnsGamesFromRepository() {
        List<Game> expected = List.of(mock(Game.class), mock(Game.class));

        when(gameRepository.findByTitleIgnoreCase("halo"))
                .thenReturn(expected);

        List<Game> result = useCase.execute("halo");

        assertEquals(expected.size(), result.size());
        assertSame(expected, result);
        verify(gameRepository).findByTitleIgnoreCase("halo");
    }
}
