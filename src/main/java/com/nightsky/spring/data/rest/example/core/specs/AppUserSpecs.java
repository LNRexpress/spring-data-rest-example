package com.nightsky.spring.data.rest.example.core.specs;

import org.springframework.data.jpa.domain.Specification;

import com.nightsky.spring.data.rest.example.core.model.AppUser;

public class AppUserSpecs {

    private AppUserSpecs() { }

    public static Specification<AppUser> namedChris() {
        return (root, query, builder) -> builder.equal(root.get("firstName"), "Chris");
    }

}
