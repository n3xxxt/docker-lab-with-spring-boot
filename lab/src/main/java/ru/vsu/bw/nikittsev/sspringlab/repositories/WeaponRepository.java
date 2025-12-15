package ru.vsu.bw.nikittsev.sspringlab.repositories;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import ru.vsu.bw.nikittsev.sspringlab.models.Weapon;

import java.sql.SQLException;
import java.util.List;

@Repository
public class WeaponRepository {

    private final JdbcTemplate jdbcTemplate;

    private static final String INSERT_WEAPON_SQL = """
        INSERT INTO weapons (user_id, weapon_type, serial_number, caliber, status, notes)
        VALUES (?, ?, ?, ?, ?, ?)
        """;

    private static final String FIND_BY_ID_SQL = """
        SELECT weapon_id, user_id, weapon_type, serial_number, caliber, status, notes 
        FROM weapons 
        WHERE weapon_id = ?
        """;

    private static final String FIND_BY_USER_ID_SQL = """
        SELECT weapon_id, user_id, weapon_type, serial_number, caliber, status, notes 
        FROM weapons 
        WHERE user_id = ?
        """;

    private static final String UPDATE_WEAPON_SQL = """
        UPDATE weapons 
        SET weapon_type = ?, serial_number = ?, caliber = ?, status = ?, notes = ?
        WHERE weapon_id = ?
        """;

    private static final String DELETE_WEAPON_SQL = """
        DELETE FROM weapons 
        WHERE weapon_id = ?
        """;

    private static final String FIND_BY_SERIAL_AND_USER_SQL = """
        SELECT weapon_id, user_id, weapon_type, serial_number, caliber, status, notes 
        FROM weapons 
        WHERE user_id = ? AND serial_number LIKE ?
        """;

    public WeaponRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Weapon> rowMapper = (rs, rowNum) -> {
        Weapon weapon = new Weapon();
        weapon.setWeaponId(rs.getInt("weapon_id"));
        weapon.setUserId(rs.getInt("user_id"));
        weapon.setWeaponType(rs.getString("weapon_type"));
        weapon.setSerialNumber(rs.getString("serial_number"));
        weapon.setCaliber(Float.valueOf(rs.getString("caliber")));
        weapon.setStatus(rs.getString("status"));
        weapon.setNotes(rs.getString("notes"));
        return weapon;
    };

    public void save(Weapon weapon) {
        jdbcTemplate.update(INSERT_WEAPON_SQL,
                weapon.getUserId(),
                weapon.getWeaponType(),
                weapon.getSerialNumber(),
                weapon.getCaliber(),
                weapon.getStatus(),
                weapon.getNotes());
    }

    public Weapon findById(Integer weaponId) {
        return jdbcTemplate.query(FIND_BY_ID_SQL, rowMapper, weaponId)
                .stream()
                .findFirst()
                .orElse(null);
    }

    public List<Weapon> findByUserId(int userId) {
        return jdbcTemplate.query(FIND_BY_USER_ID_SQL, rowMapper, userId);
    }

    public void update(Weapon weapon) {
        jdbcTemplate.update(UPDATE_WEAPON_SQL,
                weapon.getWeaponType(),
                weapon.getSerialNumber(),
                weapon.getCaliber(),
                weapon.getStatus(),
                weapon.getNotes(),
                weapon.getWeaponId());
    }

    public void delete(Integer weaponId) {
        jdbcTemplate.update(DELETE_WEAPON_SQL, weaponId);
    }

    public List<Weapon> findBySerialAndUser(String searchTerm, int userId) {
        return jdbcTemplate.query(FIND_BY_SERIAL_AND_USER_SQL,
                rowMapper,
                userId,
                "%" + searchTerm + "%");
    }
}