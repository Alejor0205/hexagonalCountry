package com.dardan.country.domain.typemedia.port.repository;

import com.dardan.country.domain.typemedia.model.aggregate.TypeMedia;
import com.dardan.country.domain.typemedia.model.valueobject.TypeMediaId;

import java.util.List;
import java.util.Optional;

public interface TypeMediaRepositoryPort {
    TypeMedia save(TypeMedia typeMedia);
    Optional<TypeMedia> findById(TypeMediaId id);
    List<TypeMedia> findAll();
    boolean existsByName(String name);
    void deleteById(TypeMediaId id);
}
