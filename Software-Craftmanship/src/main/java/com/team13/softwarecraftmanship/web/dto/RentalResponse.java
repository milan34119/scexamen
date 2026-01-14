package com.team13.softwarecraftmanship.web.dto;

import java.time.LocalDate;

public record RentalResponse(
        Long rentalId,
        String gameTitle,
        String customerName,
        LocalDate rentalDate,
        LocalDate returnDate,
        double price
) {}
