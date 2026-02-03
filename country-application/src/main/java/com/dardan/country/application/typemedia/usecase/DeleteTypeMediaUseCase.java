package com.dardan.country.application.typemedia.usecase;

import com.dardan.country.application.typemedia.command.DeleteTypeMediaCommand;
import com.dardan.country.domain.typemedia.port.repository.TypeMediaRepositoryPort;
import com.dardan.country.domain.typemedia.model.valueobject.TypeMediaId;

import java.util.Objects;

public class DeleteTypeMediaUseCase {
    private final TypeMediaRepositoryPort repository;

    public DeleteTypeMediaUseCase(TypeMediaRepositoryPort repository) {
        this.repository = Objects.requireNonNull(repository, "repository is required");
    }

    public void execute(DeleteTypeMediaCommand command) {
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        if (command.id() == null || command.id().isBlank()) {
            throw new IllegalArgumentException("id is required");
        }

        repository.deleteById(new TypeMediaId(command.id()));
    }
}
