package com.dardan.country.domain.typemedia.model.valueobject;

import java.util.Objects;
import java.util.UUID;

public final class TypeMediaId {
    private final UUID value;

    public TypeMediaId(UUID value) {
        if (value == null) {
            throw new IllegalArgumentException("TypeMediaId cannot be null");
        }
        this.value = value;
    }

    public TypeMediaId(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("TypeMediaId cannot be null or blank");
        }
        this.value = UUID.fromString(value);
    }

    public UUID value() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TypeMediaId)) return false;
        TypeMediaId that = (TypeMediaId) o;
        return value.equals(that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
