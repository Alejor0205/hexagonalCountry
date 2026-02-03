package com.dardan.country.infrastructure.typemedia.adapters.in.rest.dtos;

import java.time.Instant;

public record ErrorResponse(
        Instant timestamp,
        int status,
        String error,
        String message,
        String path
) {
}
