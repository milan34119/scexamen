package com.team13.softwarecraftmanship.domain.events;

public record GameRentedEvent(
        Long gameId,
        Long customerId,
        double finalPrice
) {}