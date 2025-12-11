package BackEnd;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Interface for repository that links to users table, functions can be used to query table.
 */
public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User> findByEmail(String email);
}
