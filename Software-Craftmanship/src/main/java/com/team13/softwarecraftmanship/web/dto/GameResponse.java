package com.team13.softwarecraftmanship.web.dto;

import java.time.LocalDate;

public record GameResponse(
        Long id,
        String title,
        String platform,
        double price,
        double rentPrice,
        boolean secondHand,
        boolean availableForSale,
        boolean availableForRent,
        LocalDate releaseDate,
        int stockForSale,
        int stockForRent
) {}
