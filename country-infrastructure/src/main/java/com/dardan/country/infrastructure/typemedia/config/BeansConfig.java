package com.dardan.country.infrastructure.typemedia.config;

import com.dardan.country.application.typemedia.port.TimeProviderPort;
import com.dardan.country.application.typemedia.port.TypeMediaFactoryPort;
import com.dardan.country.application.typemedia.port.TypeMediaIdGeneratorPort;
import com.dardan.country.application.typemedia.usecase.CreateTypeMediaUseCase;
import com.dardan.country.application.typemedia.usecase.DeleteTypeMediaUseCase;
import com.dardan.country.application.typemedia.usecase.GetTypeMediaByIdUseCase;
import com.dardan.country.application.typemedia.usecase.ListTypeMediaUseCase;
import com.dardan.country.application.typemedia.usecase.UpdateTypeMediaUseCase;
import com.dardan.country.domain.typemedia.model.aggregate.TypeMedia;
import com.dardan.country.domain.typemedia.model.valueobject.TypeMediaId;
import com.dardan.country.domain.typemedia.port.repository.TypeMediaRepositoryPort;
import com.dardan.country.infrastructure.typemedia.adapters.out.persistence.mappers.TypeMediaPersistenceMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;
import java.util.UUID;

@Configuration
public class BeansConfig {

    @Bean
    public TypeMediaPersistenceMapper typeMediaPersistenceMapper() {
        return new TypeMediaPersistenceMapper();
    }

    @Bean
    public TimeProviderPort timeProviderPort() {
        return LocalDateTime::now;
    }

    @Bean
    public TypeMediaIdGeneratorPort typeMediaIdGeneratorPort() {
        return () -> new TypeMediaId(UUID.randomUUID());
    }

    @Bean
    public TypeMediaFactoryPort typeMediaFactoryPort() {
        return (id, name, description, createdAt, updatedAt) ->
                new TypeMedia(id, name, description, createdAt, updatedAt);
    }

    @Bean
    public CreateTypeMediaUseCase createTypeMediaUseCase(
            TypeMediaRepositoryPort repository,
            TypeMediaFactoryPort factory,
            TypeMediaIdGeneratorPort idGenerator,
            TimeProviderPort timeProvider
    ) {
        return new CreateTypeMediaUseCase(repository, factory, idGenerator, timeProvider);
    }

    @Bean
    public GetTypeMediaByIdUseCase getTypeMediaByIdUseCase(TypeMediaRepositoryPort repository) {
        return new GetTypeMediaByIdUseCase(repository);
    }

    @Bean
    public ListTypeMediaUseCase listTypeMediaUseCase(TypeMediaRepositoryPort repository) {
        return new ListTypeMediaUseCase(repository);
    }

    @Bean
    public UpdateTypeMediaUseCase updateTypeMediaUseCase(TypeMediaRepositoryPort repository, TimeProviderPort timeProvider) {
        return new UpdateTypeMediaUseCase(repository, timeProvider);
    }

    @Bean
    public DeleteTypeMediaUseCase deleteTypeMediaUseCase(TypeMediaRepositoryPort repository) {
        return new DeleteTypeMediaUseCase(repository);
    }
}
