package BackEnd;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {

        if (req.getEmail() == null || req.getEmail().trim().isEmpty()
            || req.getPassword() == null || req.getPassword().trim().isEmpty()) {

            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Email and password are required"));
        }

        Optional<User> userOpt = userRepository.findByEmail(req.getEmail());
        User user = userOpt.get();

        // Token generation to match frontend
        String token = UUID.randomUUID().toString();

        return ResponseEntity.ok(
            Map.of(
                "message", "Login successful",
                "user", user,
                "token", token
            )
        );
    }
}
