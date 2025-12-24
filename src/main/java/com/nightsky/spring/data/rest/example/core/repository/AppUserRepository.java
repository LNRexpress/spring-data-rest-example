package com.nightsky.spring.data.rest.example.core.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;

import com.nightsky.spring.data.rest.example.core.model.AppUser;

@Repository
@RepositoryRestResource
public interface AppUserRepository extends JpaRepository<AppUser, String>, JpaSpecificationExecutor<AppUser>, AppUserJdbcRepository {
}
