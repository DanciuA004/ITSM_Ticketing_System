package BackEnd;

import java.util.List;
// import java.util.HashMap;
// import java.util.Map;
import java.util.Optional;
import javax.sql.DataSource;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;

@RestController
@Service
public class UserManager {

    @Autowired
    private UserRepository repository;

    //private final NamedParameterJdbcTemplate jdbcTemplate;

    public UserManager(NamedParameterJdbcTemplate jdbcTemplate) {
        //this.jdbcTemplate = jdbcTemplate;
    }

    @RequestMapping("/user/upload")
    public String upload() {

        User user = new User();
        user.setFirstName("Initial");
        user.setLastName("User");
        user.setEmail("InitialUser@FakeEmail.com");
        user.setRole(Role.ADMIN);
        String result = "Error";
        try {
            repository.save(user);
            result = "Done";
        } catch (DataAccessException e) {
            System.out.println("Error");
            System.out.println(e);
        }
        return result;
    }

    @RequestMapping("/user/search")
    public String search() {

        Optional<User> answer;
        Long id = (long) 000001;
        User user = new User();
        user.setFirstName("Initial");
        try {
            answer = repository.findById(id);
            user = answer.orElse(null);
        } catch (DataAccessException e) {
            System.out.println("Error");
            System.out.println(e);
        }

        String res = "No";

        if (user != null) {
            res = user.getFirstName();
        }

        return res;
    }
    
    @RequestMapping("/user/assignees")
    List<Ticket> findAssignees(){
    	return repository.findAssignees();
    }
    
    //Query q = repository.createNamedQuery();
    

    public void setDataSource(DataSource dataSource) {
        //this.table = new NamedParameterJdbcTemplate(dataSource);
    }

    // // Add a new user
    // public void addUser(User user) {
    //     String sql = "INSERT INTO users (id, first_name, last_name, email, role) " +
    //                  "VALUES (:id, :firstName, :lastName, :email, :role)";

    //     Map<String, Object> params = new HashMap<>();
    //     params.put("id", user.getId());
    //     params.put("firstName", user.getFirstName());
    //     params.put("lastName", user.getLastName());
    //     params.put("email", user.getEmail());
    //     params.put("role", user.getRole().name());

    //     jdbcTemplate.update(sql, params);
    // }

    // Check if a user exists by ID
    // public int userExists(int id) {
    //     String sql = "SELECT COUNT(*) FROM users WHERE id = :id";

    //     Map<String, Object> params = new HashMap<>();
    //     params.put("id", id);

    //     return jdbcTemplate.queryForObject(sql, params, Integer.class);
    // }

    // // Update an existing user
    // public void updateUser(User user) {
    //     String sql = "UPDATE users SET first_name = :firstName, last_name = :lastName, " +
    //                  "email = :email, role = :role WHERE id = :id";

    //     Map<String, Object> params = new HashMap<>();
    //     params.put("id", user.getId());
    //     params.put("firstName", user.getFirstName());
    //     params.put("lastName", user.getLastName());
    //     params.put("email", user.getEmail());
    //     params.put("role", user.getRole().name());

    //     jdbcTemplate.update(sql, params);
    // }

    // // Retrieve a user by ID
    // public User getUserById(int id) {
    //     String sql = "SELECT id, first_name, last_name, email, role FROM users WHERE id = :id";

    //     Map<String, Object> params = new HashMap<>();
    //     params.put("id", id);

    //     return jdbcTemplate.queryForObject(sql, params, (rs, rowNum) ->
    //         new User(
    //             rs.getInt("id"),
    //             rs.getString("first_name"),
    //             rs.getString("last_name"),
    //             rs.getString("email"),
    //             Role.valueOf(rs.getString("role"))
    //         )
    //     );
    // }
}
