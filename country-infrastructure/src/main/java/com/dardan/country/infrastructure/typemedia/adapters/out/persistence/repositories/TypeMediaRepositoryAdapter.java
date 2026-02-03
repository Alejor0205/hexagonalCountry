package com.dardan.country.infrastructure.typemedia.adapters.out.persistence.repositories;

import com.dardan.country.domain.typemedia.model.aggregate.TypeMedia;
import com.dardan.country.domain.typemedia.model.valueobject.TypeMediaId;
import com.dardan.country.domain.typemedia.port.repository.TypeMediaRepositoryPort;
import com.dardan.country.infrastructure.typemedia.adapters.out.persistence.mappers.TypeMediaPersistenceMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class TypeMediaRepositoryAdapter implements TypeMediaRepositoryPort {
    private final TypeMediaJpaRepository jpaRepository;
    private final TypeMediaPersistenceMapper mapper;

    public TypeMediaRepositoryAdapter(TypeMediaJpaRepository jpaRepository, TypeMediaPersistenceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public TypeMedia save(TypeMedia typeMedia) {
        var entity = mapper.toEntity(typeMedia);
        var saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<TypeMedia> findById(TypeMediaId id) {
        return jpaRepository.findById(id.value()).map(mapper::toDomain);
    }

    @Override
    public List<TypeMedia> findAll() {
        return jpaRepository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public boolean existsByName(String name) {
        return jpaRepository.findByName(name).isPresent();
    }

    @Override
    public void deleteById(TypeMediaId id) {
        jpaRepository.deleteById(id.value());
    }
}
