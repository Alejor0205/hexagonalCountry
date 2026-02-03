package com.dardan.country.infrastructure.typemedia.adapters.out.persistence.mappers;

import com.dardan.country.domain.typemedia.model.aggregate.TypeMedia;
import com.dardan.country.domain.typemedia.model.valueobject.TypeMediaId;
import com.dardan.country.infrastructure.typemedia.adapters.out.persistence.entity.TypeMediaJpaEntity;

public class TypeMediaPersistenceMapper {

    public TypeMediaJpaEntity toEntity(TypeMedia domain) {
        return new TypeMediaJpaEntity(
                domain.id().value(),
                domain.name(),
                domain.description().orElse(null),
                domain.createdAt(),
                domain.updatedAt()
        );
    }

    public TypeMedia toDomain(TypeMediaJpaEntity entity) {
        return new TypeMedia(
                new TypeMediaId(entity.getId()),
                entity.getName(),
                entity.getDescription(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
