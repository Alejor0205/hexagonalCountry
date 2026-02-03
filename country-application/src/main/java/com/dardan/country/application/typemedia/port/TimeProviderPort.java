package com.dardan.country.application.typemedia.port;

import java.time.LocalDateTime;

public interface TimeProviderPort {
    LocalDateTime now();
}
