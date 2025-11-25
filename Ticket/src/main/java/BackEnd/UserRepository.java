package BackEnd;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface UserRepository extends JpaRepository<User,Long>{
	@Query(value = "SELECT t.* FROM tickets t WHERE t.id IN (SELECT ticket_id FROM users_tickets_assigned WHERE user_id = 1)", nativeQuery = true)
    List<Ticket> findAssignees();
}
