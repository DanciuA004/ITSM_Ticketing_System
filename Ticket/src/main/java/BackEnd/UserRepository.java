package BackEnd;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String email);
    
    @Query(value = "SELECT t.* FROM tickets t WHERE t.id IN (SELECT ticket_id FROM users_tickets_assigned WHERE user_id = :user)", nativeQuery = true)
    List<Ticket> findAssignees(@Param("user") Integer user);

}