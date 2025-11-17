package BackEnd;

import java.util.HashMap;
import java.util.Map;

import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserManager {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public UserManager(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Add a new user
    public void addUser(User user) {
        String sql = "INSERT INTO users (id, first_name, last_name, email, role) " +
                     "VALUES (:id, :firstName, :lastName, :email, :role)";

        Map<String, Object> params = new HashMap<>();
        params.put("id", user.getId());
        params.put("firstName", user.getFirstName());
        params.put("lastName", user.getLastName());
        params.put("email", user.getEmail());
        params.put("role", user.getRole().name());

        jdbcTemplate.update(sql, params);
    }

    // Check if a user exists by ID
    public int userExists(int id) {
        String sql = "SELECT COUNT(*) FROM users WHERE id = :id";

        Map<String, Object> params = new HashMap<>();
        params.put("id", id);

        return jdbcTemplate.queryForObject(sql, params, Integer.class);
    }

    // Update an existing user
    public void updateUser(User user) {
        String sql = "UPDATE users SET first_name = :firstName, last_name = :lastName, " +
                     "email = :email, role = :role WHERE id = :id";

        Map<String, Object> params = new HashMap<>();
        params.put("id", user.getId());
        params.put("firstName", user.getFirstName());
        params.put("lastName", user.getLastName());
        params.put("email", user.getEmail());
        params.put("role", user.getRole().name());

        jdbcTemplate.update(sql, params);
    }

    // Retrieve a user by ID
    public User getUserById(int id) {
        String sql = "SELECT id, first_name, last_name, email, role FROM users WHERE id = :id";

        Map<String, Object> params = new HashMap<>();
        params.put("id", id);

        return jdbcTemplate.queryForObject(sql, params, (rs, rowNum) ->
            new User(
                rs.getInt("id"),
                rs.getString("first_name"),
                rs.getString("last_name"),
                rs.getString("email"),
                Role.valueOf(rs.getString("role"))
            )
        );
    }
}
