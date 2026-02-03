package com.dardan.country.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CountryJpaRepository extends JpaRepository<CountryEntity, String> {
    Optional<CountryEntity> findByCode(String code);
}
