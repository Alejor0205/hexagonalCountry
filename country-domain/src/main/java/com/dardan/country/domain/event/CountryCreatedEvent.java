package com.dardan.country.domain.event;

import com.dardan.country.domain.model.CountryId;

import java.time.Instant;

public final class CountryCreatedEvent {
    private final CountryId countryId;
    private final Instant occurredAt;

    public CountryCreatedEvent(CountryId countryId, Instant occurredAt) {
        if (countryId == null) {
            throw new IllegalArgumentException("countryId is required");
        }
        if (occurredAt == null) {
            throw new IllegalArgumentException("occurredAt is required");
        }
        this.countryId = countryId;
        this.occurredAt = occurredAt;
    }

    public CountryId countryId() {
        return countryId;
    }

    public Instant occurredAt() {
        return occurredAt;
    }
}
