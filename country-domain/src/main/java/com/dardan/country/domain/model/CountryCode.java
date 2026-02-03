package com.dardan.country.domain.model;

import java.util.Objects;

public final class CountryCode {
    private final String value;

    public CountryCode(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("CountryCode cannot be null or blank");
        }
        if (value.length() != 2 && value.length() != 3) {
            throw new IllegalArgumentException("CountryCode length must be 2 or 3");
        }
        this.value = value.toUpperCase();
    }

    public String value() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CountryCode)) return false;
        CountryCode that = (CountryCode) o;
        return value.equals(that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
