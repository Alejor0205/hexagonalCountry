package com.dardan.country.infrastructure.config;

import com.dardan.country.application.service.CountryCommandService;
import com.dardan.country.application.service.CountryQueryService;
import com.dardan.country.domain.port.CountryRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationWiringConfig {

    @Bean
    public CountryCommandService countryCommandService(CountryRepositoryPort repository) {
        return new CountryCommandService(repository);
    }

    @Bean
    public CountryQueryService countryQueryService(CountryRepositoryPort repository) {
        return new CountryQueryService(repository);
    }
}
