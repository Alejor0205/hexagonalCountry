package com.dardan.country.application.typemedia.port;

import com.dardan.country.domain.typemedia.model.valueobject.TypeMediaId;

public interface TypeMediaIdGeneratorPort {
    TypeMediaId nextId();
}
