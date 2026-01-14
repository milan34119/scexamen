package com.team13.softwarecraftmanship.web.controller;

import com.team13.softwarecraftmanship.application.commands.RentGameUseCase;
import com.team13.softwarecraftmanship.application.commands.ReturnRentalUseCase;
import com.team13.softwarecraftmanship.application.queries.GetRentalsByCustomerEmailUseCase;
import com.team13.softwarecraftmanship.application.queries.GetRentalsByGameTitleUseCase;
import com.team13.softwarecraftmanship.domain.model.Rental;
import com.team13.softwarecraftmanship.web.dto.RentalResponse;
import com.team13.softwarecraftmanship.web.dto.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/rentals")
public class RentalController {

    private final RentGameUseCase rentGameUseCase;
    private final GetRentalsByGameTitleUseCase getRentalsByGameTitleUseCase;
    private final GetRentalsByCustomerEmailUseCase getRentalsByCustomerEmailUseCase;
        private final ReturnRentalUseCase returnRentalUseCase;

        public RentalController(
                        RentGameUseCase rentGameUseCase,
                        GetRentalsByGameTitleUseCase getRentalsByGameTitleUseCase,
                        GetRentalsByCustomerEmailUseCase getRentalsByCustomerEmailUseCase,
                        ReturnRentalUseCase returnRentalUseCase) {
                this.rentGameUseCase = rentGameUseCase;
                this.getRentalsByGameTitleUseCase = getRentalsByGameTitleUseCase;
                this.getRentalsByCustomerEmailUseCase = getRentalsByCustomerEmailUseCase;
                this.returnRentalUseCase = returnRentalUseCase;
        }

    @PostMapping("/rent/game/{gameId}/customer/{customerId}")
        public ResponseEntity<?> rentGame(
            @PathVariable("gameId") Long gameId,
            @PathVariable("customerId") Long customerId,
            @RequestParam(name = "days", required = false) Integer days) {
                        if (days != null && days <= 0) {
                                return ResponseEntity.status(409)
                                        .body(new ErrorResponse(409, "Rental duration must be a positive number of days"));
                        }

                        int daysToRent = (days != null) ? days : 7;
                        if (daysToRent > 30) {
                                return ResponseEntity.status(409)
                                        .body(new ErrorResponse(409, "Maximum rental duration is 30 days"));
                        }
                LocalDate returnDate = LocalDate.now().plusDays(daysToRent);

                try {
                        Rental rental = rentGameUseCase.execute(gameId, customerId, returnDate);

                        RentalResponse response = new RentalResponse(
                                        rental.getId(),
                                        rental.getGame().getTitle(),
                                        rental.getCustomer().getName(),
                                        rental.getRentalDate(),
                                        rental.getReturnDate(),
                                        rental.getPrice()
                                );

                        return ResponseEntity.ok(response);
                } catch (IllegalArgumentException e) {
                        return ResponseEntity.notFound().build(); // 404 als game of customer niet gevonden
                } catch (IllegalStateException e) {
                        String message = e.getMessage() != null ? e.getMessage() : "Conflict while renting game";
                        return ResponseEntity.status(409)
                                .body(new ErrorResponse(409, message)); // 409 als game niet beschikbaar is / geen stock
                }

    }

    @GetMapping("/game/{title}")
    public List<RentalResponse> getRentalsByGame(@PathVariable("title") String title) {
        return getRentalsByGameTitleUseCase.execute(title)
                .stream()
                .map(r -> new RentalResponse(
                        r.getId(),
                        r.getGame().getTitle(),
                        r.getCustomer().getName(),
                        r.getRentalDate(),
                        r.getReturnDate(),
                        r.getPrice()
                ))
                .toList();
    }

    @GetMapping("/customer/{email}")
    public List<RentalResponse> getRentalsByCustomer(@PathVariable("email") String email) {
        return getRentalsByCustomerEmailUseCase.execute(email)
                .stream()
                .map(r -> new RentalResponse(
                        r.getId(),
                        r.getGame().getTitle(),
                        r.getCustomer().getName(),
                        r.getRentalDate(),
                        r.getReturnDate(),
                        r.getPrice()
                ))
                .toList();
    }

        @PatchMapping("/{rentalId}/return")
        public ResponseEntity<?> returnRental(@PathVariable("rentalId") Long rentalId) {
                try {
                        Rental rental = returnRentalUseCase.execute(rentalId);
                        RentalResponse response = new RentalResponse(
                                        rental.getId(),
                                        rental.getGame().getTitle(),
                                        rental.getCustomer().getName(),
                                        rental.getRentalDate(),
                                        rental.getReturnDate(),
                                        rental.getPrice()
                                );
                        return ResponseEntity.ok(response);
                } catch (IllegalArgumentException e) {
                        return ResponseEntity.notFound().build(); // 404 als rental niet gevonden
                } catch (IllegalStateException e) {
                        String message = e.getMessage() != null ? e.getMessage() : "Rental already returned";
                        return ResponseEntity.status(409)
                                .body(new ErrorResponse(409, message)); // 409 als rental al returned is
                }
        }
}
