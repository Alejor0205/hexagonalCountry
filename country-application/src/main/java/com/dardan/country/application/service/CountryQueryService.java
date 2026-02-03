package com.dardan.country.application.service;

import com.dardan.country.application.dto.CountryOutputDto;
import com.dardan.country.domain.model.Country;
import com.dardan.country.domain.model.CountryId;
import com.dardan.country.domain.port.CountryRepositoryPort;

import java.util.Objects;

public class CountryQueryService {
    private final CountryRepositoryPort repository;

    public CountryQueryService(CountryRepositoryPort repository) {
        this.repository = Objects.requireNonNull(repository, "repository is required");
    }

    public CountryOutputDto findById(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id is required");
        }

        Country country = repository.findById(new CountryId(id))
                .orElseThrow(() -> new IllegalArgumentException("Country not found"));

        return new CountryOutputDto(country.id().value(), country.name().value(), country.code().value());
    }
}
