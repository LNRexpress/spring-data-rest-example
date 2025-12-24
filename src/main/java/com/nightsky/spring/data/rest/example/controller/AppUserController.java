package com.nightsky.spring.data.rest.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.ExampleMatcher.StringMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nightsky.spring.data.rest.example.core.model.AppUser;
import com.nightsky.spring.data.rest.example.core.repository.AppUserRepository;
import com.nightsky.spring.data.rest.example.core.specs.AppUserSpecs;

/**
 * Exposes three search endpoints. Each search endpoint showcases a different way
 * of searching using Spring Data.
 * <ol>
 *   <li>search() - search by example</li>
 *   <li>namedChris() - search by Specification</li>
 *   <li>namedCharles() - native SQL query using a fragment interface backed by an
 *       implementation that executes a native SQL query in a NamedParameterJdbcTemplate.</li>
 * </ol>
 */
@RestController
public class AppUserController {

    private AppUserRepository appUserRepository;

    @PostMapping(
        path = "/api/appUsers/search",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public PagedModel<EntityModel<AppUser>> search(
        @RequestBody AppUser probe,
        Pageable pageable,
        PagedResourcesAssembler<AppUser> assembler)
    {
        var exampleMatcher = ExampleMatcher
            .matchingAny()
            .withIgnoreCase()
            .withStringMatcher(StringMatcher.CONTAINING)
            .withIgnoreNullValues()
            .withIgnorePaths("createdAt", "updatedAt", "version");

        Page<AppUser> page = appUserRepository.findAll(Example.of(probe, exampleMatcher), pageable);

        return assembler.toModel(page);
    }

    @GetMapping(
        path = "/api/appUsers/namedChris",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public PagedModel<EntityModel<AppUser>> namedChris(
        Pageable pageable,
        PagedResourcesAssembler<AppUser> assembler)
    {
        Page<AppUser> page = appUserRepository.findAll(AppUserSpecs.namedChris(), pageable);

        return assembler.toModel(page);
    }

    @GetMapping(
        path = "/api/appUsers/namedCharles",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public PagedModel<EntityModel<AppUser>> namedCharles(
        Pageable pageable,
        PagedResourcesAssembler<AppUser> assembler)
    {
        Page<AppUser> page = appUserRepository.namedCharles(pageable);
        return assembler.toModel(page);
    }

    @Autowired
    public void setAppUserRepository(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

}
