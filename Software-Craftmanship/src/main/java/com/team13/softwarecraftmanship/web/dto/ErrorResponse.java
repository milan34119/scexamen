package com.team13.softwarecraftmanship.web.dto;

public record ErrorResponse(
        int status,
        String message
) {}
