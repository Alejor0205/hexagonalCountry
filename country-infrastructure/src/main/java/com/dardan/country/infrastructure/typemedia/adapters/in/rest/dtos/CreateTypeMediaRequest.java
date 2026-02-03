package com.dardan.country.infrastructure.typemedia.adapters.in.rest.dtos;

import jakarta.validation.constraints.NotBlank;

public record CreateTypeMediaRequest(
        @NotBlank String name,
        String description
) {
}
