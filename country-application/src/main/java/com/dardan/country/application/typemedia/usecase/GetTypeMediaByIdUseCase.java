package com.dardan.country.application.typemedia.usecase;

import com.dardan.country.application.typemedia.command.GetTypeMediaByIdCommand;
import com.dardan.country.application.typemedia.dto.TypeMediaResponse;
import com.dardan.country.domain.typemedia.port.repository.TypeMediaRepositoryPort;
import com.dardan.country.domain.typemedia.model.valueobject.TypeMediaId;

import java.util.Objects;

public class GetTypeMediaByIdUseCase {
    private final TypeMediaRepositoryPort repository;

    public GetTypeMediaByIdUseCase(TypeMediaRepositoryPort repository) {
        this.repository = Objects.requireNonNull(repository, "repository is required");
    }

    public TypeMediaResponse execute(GetTypeMediaByIdCommand command) {
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        if (command.id() == null || command.id().isBlank()) {
            throw new IllegalArgumentException("id is required");
        }

        var typeMedia = repository.findById(new TypeMediaId(command.id()))
                .orElseThrow(() -> new IllegalArgumentException("TypeMedia not found"));

        return TypeMediaResponseMapper.toResponse(typeMedia);
    }
}
