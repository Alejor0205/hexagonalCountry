package com.dardan.country.application.typemedia.usecase;

import com.dardan.country.application.typemedia.dto.TypeMediaResponse;
import com.dardan.country.domain.typemedia.model.aggregate.TypeMedia;

final class TypeMediaResponseMapper {
    private TypeMediaResponseMapper() {
    }

    static TypeMediaResponse toResponse(TypeMedia typeMedia) {
        return new TypeMediaResponse(
                typeMedia.id().value().toString(),
                typeMedia.name().value(),
                typeMedia.description().orElse(null),
                typeMedia.createdAt(),
                typeMedia.updatedAt()
        );
    }
}
