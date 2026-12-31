package demo;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.DataClassRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

@Repository
public class PersonRepository {
    private static final String COLUMNS = "SELECT id, first_name, last_name, city FROM person ";
    private static final RowMapper<Person> PERSON = new DataClassRowMapper<>(Person.class);

    private final JdbcTemplate jdbc;

    public PersonRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Person> findByCity(String city) {
        return jdbc.query(COLUMNS + "WHERE city = ? ORDER BY last_name", PERSON, city);
    }

    public Optional<Person> findById(long id) {
        return jdbc.query(COLUMNS + "WHERE id = ?", PERSON, id).stream().findFirst();
    }

    public long add(String firstName, String lastName, String city) {
        var key = new GeneratedKeyHolder();
        jdbc.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO person (first_name, last_name, city) VALUES (?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, firstName);
            ps.setString(2, lastName);
            ps.setString(3, city);
            return ps;
        }, key);
        return key.getKeyAs(Number.class).longValue();
    }

    public boolean delete(long id) {
        return jdbc.update("DELETE FROM person WHERE id = ?", id) == 1;
    }
}
