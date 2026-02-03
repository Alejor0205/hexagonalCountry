package com.dardan.country.application.typemedia.dto;

import java.time.LocalDateTime;

public record TypeMediaResponse(
        String id,
        String name,
        String description,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
