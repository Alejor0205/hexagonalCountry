package com.dardan.country.infrastructure.typemedia.adapters.in.rest.controllers;

import com.dardan.country.application.typemedia.command.CreateTypeMediaCommand;
import com.dardan.country.application.typemedia.command.GetTypeMediaByIdCommand;
import com.dardan.country.application.typemedia.command.ListTypeMediaCommand;
import com.dardan.country.application.typemedia.dto.TypeMediaListResponse;
import com.dardan.country.application.typemedia.usecase.CreateTypeMediaUseCase;
import com.dardan.country.application.typemedia.usecase.GetTypeMediaByIdUseCase;
import com.dardan.country.application.typemedia.usecase.ListTypeMediaUseCase;
import com.dardan.country.infrastructure.typemedia.adapters.in.rest.dtos.CreateTypeMediaRequest;
import com.dardan.country.infrastructure.typemedia.adapters.in.rest.dtos.TypeMediaResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/type-media")
public class TypeMediaController {

    private final CreateTypeMediaUseCase createUseCase;
    private final GetTypeMediaByIdUseCase getByIdUseCase;
    private final ListTypeMediaUseCase listUseCase;

    public TypeMediaController(
            CreateTypeMediaUseCase createUseCase,
            GetTypeMediaByIdUseCase getByIdUseCase,
            ListTypeMediaUseCase listUseCase
    ) {
        this.createUseCase = createUseCase;
        this.getByIdUseCase = getByIdUseCase;
        this.listUseCase = listUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TypeMediaResponse create(@Valid @RequestBody CreateTypeMediaRequest request) {
        var command = new CreateTypeMediaCommand(request.name(), request.description());
        var response = createUseCase.execute(command);
        return map(response);
    }

    @GetMapping("/{id}")
    public TypeMediaResponse getById(@PathVariable("id") String id) {
        var response = getByIdUseCase.execute(new GetTypeMediaByIdCommand(id));
        return map(response);
    }

    @GetMapping
    public List<TypeMediaResponse> list() {
        TypeMediaListResponse listResponse = listUseCase.execute(new ListTypeMediaCommand());
        return listResponse.items().stream().map(this::map).toList();
    }

    private TypeMediaResponse map(com.dardan.country.application.typemedia.dto.TypeMediaResponse response) {
        return new TypeMediaResponse(
                response.id(),
                response.name(),
                response.description(),
                response.createdAt(),
                response.updatedAt()
        );
    }
}
