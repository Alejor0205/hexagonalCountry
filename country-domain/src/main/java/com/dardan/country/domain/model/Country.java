package com.dardan.country.domain.model;

import java.util.Objects;

public final class Country {
    private final CountryId id;
    private CountryName name;
    private CountryCode code;

    public Country(CountryId id, CountryName name, CountryCode code) {
        this.id = Objects.requireNonNull(id, "id is required");
        this.name = Objects.requireNonNull(name, "name is required");
        this.code = Objects.requireNonNull(code, "code is required");
    }

    public CountryId id() {
        return id;
    }

    public CountryName name() {
        return name;
    }

    public CountryCode code() {
        return code;
    }

    public void rename(CountryName newName) {
        this.name = Objects.requireNonNull(newName, "newName is required");
    }

    public void changeCode(CountryCode newCode) {
        this.code = Objects.requireNonNull(newCode, "newCode is required");
    }
}
