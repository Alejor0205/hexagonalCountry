package com.dardan.country.infrastructure.typemedia.adapters.in.rest.dtos;

import java.time.LocalDateTime;

public record TypeMediaResponse(
        String id,
        String name,
        String description,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
