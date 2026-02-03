package com.dardan.country.application.typemedia.usecase;

import com.dardan.country.application.typemedia.command.ListTypeMediaCommand;
import com.dardan.country.application.typemedia.dto.TypeMediaListResponse;
import com.dardan.country.application.typemedia.dto.TypeMediaResponse;
import com.dardan.country.domain.typemedia.port.repository.TypeMediaRepositoryPort;

import java.util.List;
import java.util.Objects;

public class ListTypeMediaUseCase {
    private final TypeMediaRepositoryPort repository;

    public ListTypeMediaUseCase(TypeMediaRepositoryPort repository) {
        this.repository = Objects.requireNonNull(repository, "repository is required");
    }

    public TypeMediaListResponse execute(ListTypeMediaCommand command) {
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }

        List<TypeMediaResponse> items = repository.findAll()
                .stream()
                .map(TypeMediaResponseMapper::toResponse)
                .toList();

        return new TypeMediaListResponse(items);
    }
}
