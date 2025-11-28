package BackEnd;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCrypt;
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

		if (req.getEmail() == null || req.getEmail().trim().isEmpty() || req.getPassword() == null
				|| req.getPassword().trim().isEmpty()) {

			return ResponseEntity.badRequest().body(Map.of("message", "Email and password are required"));
		}

		Optional<User> userOpt = userRepository.findByEmail(req.getEmail());

		// Basic email check
		if (userOpt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Invalid email or password"));
		}

		User user = userOpt.get();

		// Encrypted password check
		if (!BCrypt.checkpw(req.getPassword(), user.getPassword())) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Invalid email or password"));
		}

		String token = UUID.randomUUID().toString();

		return ResponseEntity.ok(Map.of("message", "Login successful", "user", user, "token", token));
	}

	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody RegisterRequest req) {

		// basic required checks
		if (req.getFirstName() == null || req.getFirstName().trim().isEmpty()) {
			return ResponseEntity.badRequest().body(Map.of("message", "First name is required"));
		}
		
		if (req.getLastName() == null || req.getLastName().trim().isEmpty()) {
			return ResponseEntity.badRequest().body(Map.of("message", "Last name is required"));
		}
		
		if (req.getEmail() == null || req.getEmail().trim().isEmpty()) {
			return ResponseEntity.badRequest().body(Map.of("message", "Email is required"));
		}

		if (req.getPassword() == null || req.getPassword().trim().isEmpty() || req.getConfirm() == null
				|| req.getConfirm().trim().isEmpty()) {
			return ResponseEntity.badRequest().body(Map.of("message", "Password and confirmation are required"));
		}

		// passwords need to match
		if (!req.getPassword().equals(req.getConfirm())) {
			return ResponseEntity.badRequest().body(Map.of("message", "Passwords do not match"));
		}

		// email needs to be unique
		Optional<User> existing = userRepository.findByEmail(req.getEmail());
		if (existing.isPresent()) {
			return ResponseEntity.badRequest().body(Map.of("message", "Email already registered"));
		}

		// build new user
		User user = new User();
		user.setFirstName(req.getFirstName());
		user.setLastName(req.getLastName());
		user.setEmail(req.getEmail());
		user.setRole(Role.END_USER); // Forces newly created users to have the USER role by default

		// Implements BCrypt to safely hash passwords
		String hashed = BCrypt.hashpw(req.getPassword(), BCrypt.gensalt());
		user.setPassword(hashed);

		User saved = userRepository.save(user);

		return ResponseEntity.ok(Map.of("message", "Registration successful", "user", saved));
	}
	
	@RequestMapping("assigned")
    List<Ticket> findAssignees(@RequestParam ("user") Integer user){
    	return userRepository.findAssignees(user);
    }


}
