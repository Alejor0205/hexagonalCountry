package com.dardan.country.infrastructure.mapper;

import com.dardan.country.domain.model.Country;
import com.dardan.country.domain.model.CountryCode;
import com.dardan.country.domain.model.CountryId;
import com.dardan.country.domain.model.CountryName;
import com.dardan.country.infrastructure.persistence.CountryEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CountryPersistenceMapper {

    @Mapping(target = "id", expression = "java(country.id().value())")
    @Mapping(target = "name", expression = "java(country.name().value())")
    @Mapping(target = "code", expression = "java(country.code().value())")
    CountryEntity toEntity(Country country);

    default Country toDomain(CountryEntity entity) {
        return new Country(
                new CountryId(entity.getId()),
                new CountryName(entity.getName()),
                new CountryCode(entity.getCode())
        );
    }
}
