package com.dardan.country.domain.model;

import java.util.Objects;

public final class CountryId {
    private final String value;

    public CountryId(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("CountryId cannot be null or blank");
        }
        this.value = value;
    }

    public String value() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CountryId)) return false;
        CountryId countryId = (CountryId) o;
        return value.equals(countryId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
