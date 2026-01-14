package com.team13.softwarecraftmanship.web.dto;

import java.time.LocalDate;

public record RentalRequest(Long gameId, Long customerId, LocalDate returnDate) {}
