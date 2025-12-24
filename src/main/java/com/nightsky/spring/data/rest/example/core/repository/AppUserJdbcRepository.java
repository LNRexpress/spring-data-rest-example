package com.nightsky.spring.data.rest.example.core.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.nightsky.spring.data.rest.example.core.model.AppUser;

public interface AppUserJdbcRepository {

    public Page<AppUser> namedCharles(Pageable pageable);

}
