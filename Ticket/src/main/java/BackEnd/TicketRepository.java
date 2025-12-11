package BackEnd;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

/**
 * Interface for repository that links to ticket table, functions can be used to query table.
 */
public interface TicketRepository extends JpaRepository<Ticket,Integer>{

    List<Ticket> findByEmail(String email);

    List<Ticket> findByTitleContainingIgnoreCase(String titlePart);

    List<Ticket> findByEmailAndPriority(String email, String priority);

}
