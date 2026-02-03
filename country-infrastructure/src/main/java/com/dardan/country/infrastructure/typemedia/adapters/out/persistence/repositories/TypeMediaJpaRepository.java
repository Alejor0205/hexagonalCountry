package com.dardan.country.infrastructure.typemedia.adapters.out.persistence.repositories;

import com.dardan.country.infrastructure.typemedia.adapters.out.persistence.entity.TypeMediaJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface TypeMediaJpaRepository extends JpaRepository<TypeMediaJpaEntity, UUID> {
    Optional<TypeMediaJpaEntity> findByName(String name);
}
