package ru.vsu.bw.nikittsev.sspringlab.repositories;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import ru.vsu.bw.nikittsev.sspringlab.models.User;

import java.util.Optional;

@Repository
public class UserRepository {

    private final JdbcTemplate jdbcTemplate;

    private static final String INSERT_USER_SQL = """
        INSERT INTO users (username, password_hash)
        VALUES (?, ?)
        """;

    private static final String FIND_BY_USERNAME_SQL = """
        SELECT user_id, username, password_hash FROM users
        WHERE username = ?
        """;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<User> rowMapper = (rs, rowNum) -> {
        User user = new User();
        user.setId(rs.getInt("user_id"));
        user.setUsername(rs.getString("username"));
        user.setPasswordHash(rs.getString("password_hash"));
        return user;
    };

    public void save(User user) {
        jdbcTemplate.update(INSERT_USER_SQL, user.getUsername(), user.getPasswordHash());

    }

    public Optional<User> findByUsername(String login) {
        return jdbcTemplate.query(FIND_BY_USERNAME_SQL, rowMapper, login)
                .stream()
                .findFirst();
    }
}