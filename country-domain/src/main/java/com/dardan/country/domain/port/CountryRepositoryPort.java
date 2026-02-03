package com.dardan.country.domain.port;

import com.dardan.country.domain.model.Country;
import com.dardan.country.domain.model.CountryId;

import java.util.Optional;

public interface CountryRepositoryPort {
    Country save(Country country);
    Optional<Country> findById(CountryId id);
    boolean existsByCode(String code);
}
