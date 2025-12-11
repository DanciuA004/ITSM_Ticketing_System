package BackEnd;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

/* Controller used to register an end-user, not used in release-1.0 */
@RestController
public class UserController {

    @Autowired
    private UserRepository repository;

    @Autowired
    private PasswordEncoder encoder;

    @PostMapping("/register")
    public String register(@RequestBody User user) {

        if (repository.findAll().stream().anyMatch(u -> u.getEmail().equals(user.getEmail()))) {
            return "Email already exists";
        }

        user.setPassword(encoder.encode(user.getPassword()));
        user.setRole(Role.END_USER);

        repository.save(user);

        return "Registration successful";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login"; 
    }

    @GetMapping("/login-success")
    public String loginSuccess() {
        return "You are logged in!";
    }
}
