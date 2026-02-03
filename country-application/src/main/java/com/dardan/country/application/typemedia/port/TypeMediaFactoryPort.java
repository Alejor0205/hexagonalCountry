package com.dardan.country.application.typemedia.port;

import com.dardan.country.domain.typemedia.model.aggregate.TypeMedia;
import com.dardan.country.domain.typemedia.model.valueobject.TypeMediaId;

import java.time.LocalDateTime;

public interface TypeMediaFactoryPort {
    TypeMedia create(TypeMediaId id, String name, String description, LocalDateTime createdAt, LocalDateTime updatedAt);
}
