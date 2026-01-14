package com.team13.softwarecraftmanship.application.usecases;

import com.team13.softwarecraftmanship.application.queries.GetAvailableGamesUseCase;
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
class GetAvailableGamesUseCaseTest {

    @Mock
    GameRepository gameRepository;

    @InjectMocks
    GetAvailableGamesUseCase useCase;

    @Test
void returnsOnlyGamesThatAreAvailableForSaleOrRent() {
    Game availableRent = mock(Game.class);
    when(availableRent.isAvailableForRent()).thenReturn(true);

    Game availableSale = mock(Game.class);
    when(availableSale.isAvailableForSale()).thenReturn(true);

    Game unavailable = mock(Game.class);
    when(unavailable.isAvailableForRent()).thenReturn(false);
    when(unavailable.isAvailableForSale()).thenReturn(false);

    when(gameRepository.findAll()).thenReturn(List.of(availableRent, availableSale, unavailable));

    List<Game> result = useCase.execute();

    assertEquals(2, result.size());
    assertEquals(List.of(availableRent, availableSale), result);
}
}
