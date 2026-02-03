package com.dardan.country.application.service;

import com.dardan.country.application.command.CreateCountryCommand;
import com.dardan.country.application.dto.CountryOutputDto;
import com.dardan.country.domain.model.Country;
import com.dardan.country.domain.model.CountryCode;
import com.dardan.country.domain.model.CountryId;
import com.dardan.country.domain.model.CountryName;
import com.dardan.country.domain.port.CountryRepositoryPort;

import java.util.Objects;

public class CountryCommandService {
    private final CountryRepositoryPort repository;

    public CountryCommandService(CountryRepositoryPort repository) {
        this.repository = Objects.requireNonNull(repository, "repository is required");
    }

    public CountryOutputDto create(CreateCountryCommand command) {
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        if (repository.existsByCode(command.code())) {
            throw new IllegalArgumentException("Country code already exists");
        }

        Country country = new Country(
                new CountryId(command.id()),
                new CountryName(command.name()),
                new CountryCode(command.code())
        );

        Country saved = repository.save(country);
        return new CountryOutputDto(saved.id().value(), saved.name().value(), saved.code().value());
    }
}
