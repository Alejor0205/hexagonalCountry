package com.dardan.country.infrastructure.adapter;

import com.dardan.country.domain.model.Country;
import com.dardan.country.domain.model.CountryId;
import com.dardan.country.domain.port.CountryRepositoryPort;
import com.dardan.country.infrastructure.mapper.CountryPersistenceMapper;
import com.dardan.country.infrastructure.persistence.CountryEntity;
import com.dardan.country.infrastructure.persistence.CountryJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class CountryRepositoryAdapter implements CountryRepositoryPort {

    private final CountryJpaRepository repository;
    private final CountryPersistenceMapper mapper;

    public CountryRepositoryAdapter(CountryJpaRepository repository, CountryPersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Country save(Country country) {
        CountryEntity entity = mapper.toEntity(country);
        CountryEntity saved = repository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Country> findById(CountryId id) {
        return repository.findById(id.value()).map(mapper::toDomain);
    }

    @Override
    public boolean existsByCode(String code) {
        return repository.findByCode(code).isPresent();
    }
}
