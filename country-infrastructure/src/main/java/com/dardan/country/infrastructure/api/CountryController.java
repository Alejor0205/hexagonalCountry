package com.dardan.country.infrastructure.api;

import com.dardan.country.application.command.CreateCountryCommand;
import com.dardan.country.application.dto.CountryOutputDto;
import com.dardan.country.application.service.CountryCommandService;
import com.dardan.country.application.service.CountryQueryService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/countries")
public class CountryController {

    private final CountryCommandService commandService;
    private final CountryQueryService queryService;

    public CountryController(CountryCommandService commandService, CountryQueryService queryService) {
        this.commandService = commandService;
        this.queryService = queryService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CountryOutputDto create(@Valid @RequestBody CreateCountryRequest request) {
        CreateCountryCommand command = new CreateCountryCommand(request.id(), request.name(), request.code());
        return commandService.create(command);
    }

    @GetMapping("/{id}")
    public CountryOutputDto findById(@PathVariable("id") String id) {
        return queryService.findById(id);
    }

    public record CreateCountryRequest(
            @NotBlank String id,
            @NotBlank String name,
            @NotBlank String code
    ) {}
}
