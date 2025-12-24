package com.nightsky.spring.data.rest.example.core.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;

import com.nightsky.spring.data.rest.example.core.model.AppUser;

public class AppUserJdbcRepositoryImpl implements AppUserJdbcRepository {

    private NamedParameterJdbcTemplate  jdbcTemplate;

    @Override
    public Page<AppUser> namedCharles(Pageable pageable) {
        var query =
        """
            SELECT * FROM app_user WHERE first_name = :firstName;
        """;
        SqlParameterSource namedParameters = new MapSqlParameterSource("firstName", "Charles");
        List<AppUser> results = jdbcTemplate.query(query, namedParameters, new AppUserRowMapper());
        return new PageImpl<>(results, pageable, results.size());
    }

    @Autowired
    public void setJdbcTemplate(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    class AppUserRowMapper implements RowMapper<AppUser> {

        @Override
        public AppUser mapRow(ResultSet rs, int rowNumber) throws SQLException {
            var id = rs.getString("id");
            var firstName = rs.getString("first_name");
            var lastName = rs.getString("last_name");
            OffsetDateTime createdAt = rs.getObject("created_at", OffsetDateTime.class);
            OffsetDateTime updatedAt = rs.getObject("updated_at", OffsetDateTime.class);
            long version = rs.getLong("version");

            AppUser user = new AppUser();
            user.setId(id);
            user.setFirstName(firstName);
            user.setLastName(lastName);
            user.setCreatedAt(createdAt);
            user.setUpdatedAt(updatedAt);
            user.setVersion(version);
            
            return user;
        }

    }

}
