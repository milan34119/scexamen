package com.team13.softwarecraftmanship.application.usecases;

import com.team13.softwarecraftmanship.application.queries.GetAllGamesUseCase;
import com.team13.softwarecraftmanship.domain.model.Game;
import com.team13.softwarecraftmanship.domain.repository.GameRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GetAllGamesUseCaseTest {

    @Mock
    GameRepository gameRepository;

    @InjectMocks
    GetAllGamesUseCase useCase;

    @Test
    void returnsAllGames() {
        List<Game> games = List.of(mock(Game.class), mock(Game.class));

        when(gameRepository.findAll()).thenReturn(games);

        List<Game> result = useCase.execute();

        assertEquals(games, result);
        verify(gameRepository).findAll();
    }
}
