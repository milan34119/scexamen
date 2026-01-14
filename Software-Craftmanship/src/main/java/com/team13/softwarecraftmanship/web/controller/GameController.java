package com.team13.softwarecraftmanship.web.controller;

import com.team13.softwarecraftmanship.application.commands.AddGameUseCase;
import com.team13.softwarecraftmanship.application.commands.MarkGameAsSoldUseCase;
import com.team13.softwarecraftmanship.application.commands.UpdateCustomerSpendUseCase;
import com.team13.softwarecraftmanship.application.commands.UpdateGameStockUseCase;
import com.team13.softwarecraftmanship.application.queries.GetAllGamesUseCase;
import com.team13.softwarecraftmanship.domain.model.Customer;
import com.team13.softwarecraftmanship.domain.model.Game;
import com.team13.softwarecraftmanship.web.dto.GameRequest;
import com.team13.softwarecraftmanship.web.dto.GameResponse;
import com.team13.softwarecraftmanship.web.dto.ErrorResponse;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/games")
public class GameController {

    
    private final AddGameUseCase addGameUseCase;
    private final GetAllGamesUseCase getAllGamesUseCase;
    private final MarkGameAsSoldUseCase markGameAsSoldUseCase;
    private final UpdateGameStockUseCase updateGameStockUseCase;
    private final UpdateCustomerSpendUseCase updateCustomerSpendUseCase;

    public GameController(AddGameUseCase addGameUseCase, GetAllGamesUseCase getAllGamesUseCase, MarkGameAsSoldUseCase markGameAsSoldUseCase, UpdateGameStockUseCase updateGameStockUseCase, UpdateCustomerSpendUseCase updateCustomerSpendUseCase) {
        this.addGameUseCase = addGameUseCase;
        this.getAllGamesUseCase = getAllGamesUseCase;
        this.markGameAsSoldUseCase = markGameAsSoldUseCase;
        this.updateGameStockUseCase = updateGameStockUseCase;
        this.updateCustomerSpendUseCase = updateCustomerSpendUseCase;
    }

    @PostMapping("/add")
        public ResponseEntity<?> addGame(@RequestBody GameRequest request) {
            // moet minstens 1 van stockForSale of stockForRent gespecifieerd zijn
            Integer sale = request.stockForSale;
            Integer rent = request.stockForRent;
            boolean hasSale = sale != null && sale > 0;
            boolean hasRent = rent != null && rent > 0;
            if (!hasSale && !hasRent) {
                return ResponseEntity.status(400)
                        .body(new ErrorResponse(400, "Please specify a positive stock amount for sale (stockForSale) or rent (stockForRent)."));
            }

            int stockForSale = hasSale ? sale : 0;
            Game game = addGameUseCase.execute(
                    request.title,
                    request.platform,
                    request.price,
                    request.secondHand,
                    request.releaseDate,
                    stockForSale
            );

            // indien stockForRent gespecifieerd is, voeg deze toe aan de stock
            if (hasRent) {
                game = updateGameStockUseCase.addToStock(game.getId(), rent, "rent");
            }

            GameResponse response = new GameResponse(
                    game.getId(),
                    game.getTitle(),
                    game.getPlatform(),
                    game.getPrice(),
                    game.getRentPrice(),
                    game.isSecondHand(),
                    game.isAvailableForSale(),
                    game.isAvailableForRent(),
                    game.getReleaseDate(),
                    game.getStockForSale(),
                    game.getStockForRent()
            );
            return ResponseEntity.ok(response);
        }

    @GetMapping("/all")
    public List<GameResponse> getAllGames() {
        return getAllGamesUseCase.execute().stream()
                .map(game -> new GameResponse(
                        game.getId(),
                        game.getTitle(),
                        game.getPlatform(),
                        game.getPrice(),
                        game.getRentPrice(),
                        game.isSecondHand(),
                        game.isAvailableForSale(),
                        game.isAvailableForRent(),
                        game.getReleaseDate(),
                        game.getStockForSale(),
                        game.getStockForRent()
                ))
                .collect(Collectors.toList());
    }

    @PatchMapping("/{gameId}/sell/{customerId}")
    public ResponseEntity<?> markAsSold(@PathVariable("gameId") Long gameId, @PathVariable("customerId") Long customerId) {
        try {
            Game game = markGameAsSoldUseCase.execute(gameId);
            Customer customer = updateCustomerSpendUseCase.execute(customerId, game.getPrice());


            GameResponse response = new GameResponse(
                    game.getId(),
                    game.getTitle(),
                    game.getPlatform(),
                    game.getPrice(),
                    game.getRentPrice(),
                    game.isSecondHand(),
                    game.isAvailableForSale(),
                    game.isAvailableForRent(),
                    game.getReleaseDate(),
                    game.getStockForSale(),
                    game.getStockForRent()
            );

            return ResponseEntity.ok(response);
        } catch (IllegalStateException e) {
            String message = e.getMessage() != null ? e.getMessage() : "Cannot sell: no stock or already sold";
            return ResponseEntity.status(409)
                    .body(new ErrorResponse(409, message));
        }
    }

    @PatchMapping("/{gameId}/stock")
    public ResponseEntity<GameResponse> updateStock(@PathVariable("gameId") Long gameId,
                                                    @RequestParam(name = "amount") int amount,
                                                    @RequestParam(name = "type", required = false) String type) {
        Game game = updateGameStockUseCase.addToStock(gameId, amount, type);
        GameResponse response = new GameResponse(
                game.getId(),
                game.getTitle(),
                game.getPlatform(),
                game.getPrice(),
                game.getRentPrice(),
                game.isSecondHand(),
                game.isAvailableForSale(),
                game.isAvailableForRent(),
                game.getReleaseDate(),
                game.getStockForSale(),
                game.getStockForRent()
        );
        return ResponseEntity.ok(response);
    }

}
