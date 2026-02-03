package com.dardan.country.domain.model;

import java.util.Objects;

public final class CountryName {
    private final String value;

    public CountryName(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("CountryName cannot be null or blank");
        }
        if (value.length() > 120) {
            throw new IllegalArgumentException("CountryName length must be <= 120");
        }
        this.value = value;
    }

    public String value() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CountryName)) return false;
        CountryName that = (CountryName) o;
        return value.equals(that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
