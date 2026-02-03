package com.dardan.country.application.typemedia.usecase;

import com.dardan.country.application.typemedia.command.UpdateTypeMediaCommand;
import com.dardan.country.application.typemedia.dto.TypeMediaResponse;
import com.dardan.country.application.typemedia.port.TimeProviderPort;
import com.dardan.country.domain.typemedia.port.repository.TypeMediaRepositoryPort;
import com.dardan.country.domain.typemedia.model.aggregate.TypeMedia;
import com.dardan.country.domain.typemedia.model.valueobject.TypeMediaId;

import java.util.Objects;

public class UpdateTypeMediaUseCase {
    private final TypeMediaRepositoryPort repository;
    private final TimeProviderPort timeProvider;

    public UpdateTypeMediaUseCase(TypeMediaRepositoryPort repository, TimeProviderPort timeProvider) {
        this.repository = Objects.requireNonNull(repository, "repository is required");
        this.timeProvider = Objects.requireNonNull(timeProvider, "timeProvider is required");
    }

    public TypeMediaResponse execute(UpdateTypeMediaCommand command) {
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        if (command.id() == null || command.id().isBlank()) {
            throw new IllegalArgumentException("id is required");
        }

        TypeMedia typeMedia = repository.findById(new TypeMediaId(command.id()))
                .orElseThrow(() -> new IllegalArgumentException("TypeMedia not found"));

        if (command.name() != null) {
            typeMedia.rename(command.name());
        }
        if (command.description() != null) {
            typeMedia.changeDescription(command.description());
        }
        typeMedia.touchUpdatedAt(timeProvider.now());

        TypeMedia saved = repository.save(typeMedia);
        return TypeMediaResponseMapper.toResponse(saved);
    }
}
