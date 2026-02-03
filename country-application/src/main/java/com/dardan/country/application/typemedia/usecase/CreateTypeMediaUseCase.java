package com.dardan.country.application.typemedia.usecase;

import com.dardan.country.application.typemedia.command.CreateTypeMediaCommand;
import com.dardan.country.application.typemedia.dto.TypeMediaResponse;
import com.dardan.country.application.typemedia.port.TimeProviderPort;
import com.dardan.country.application.typemedia.port.TypeMediaFactoryPort;
import com.dardan.country.application.typemedia.port.TypeMediaIdGeneratorPort;
import com.dardan.country.domain.typemedia.port.repository.TypeMediaRepositoryPort;
import com.dardan.country.domain.typemedia.model.aggregate.TypeMedia;

import java.util.Objects;

public class CreateTypeMediaUseCase {
    private final TypeMediaRepositoryPort repository;
    private final TypeMediaFactoryPort factory;
    private final TypeMediaIdGeneratorPort idGenerator;
    private final TimeProviderPort timeProvider;

    public CreateTypeMediaUseCase(
            TypeMediaRepositoryPort repository,
            TypeMediaFactoryPort factory,
            TypeMediaIdGeneratorPort idGenerator,
            TimeProviderPort timeProvider
    ) {
        this.repository = Objects.requireNonNull(repository, "repository is required");
        this.factory = Objects.requireNonNull(factory, "factory is required");
        this.idGenerator = Objects.requireNonNull(idGenerator, "idGenerator is required");
        this.timeProvider = Objects.requireNonNull(timeProvider, "timeProvider is required");
    }

    public TypeMediaResponse execute(CreateTypeMediaCommand command) {
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        if (repository.existsByName(command.name())) {
            throw new IllegalArgumentException("TypeMedia name already exists");
        }

        var now = timeProvider.now();
        var id = idGenerator.nextId();
        TypeMedia typeMedia = factory.create(id, command.name(), command.description(), now, now);

        TypeMedia saved = repository.save(typeMedia);
        return TypeMediaResponseMapper.toResponse(saved);
    }
}
