package BackEnd;

import java.util.HashMap;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

public class TicketManager {

    private final NamedParameterJdbcTemplate table;

    public TicketManager(NamedParameterJdbcTemplate jdbcTemplate) {
        this.table = jdbcTemplate;
    }

    public void upload(Ticket newTicket) {
    }

    public int search(int id) {
        Ticket ticket = new Ticket();
        String findTicket = "SELECT COUNT(title) FROM Tickets WHERE id=:id";
        Map<String, Integer> parameters = new HashMap<String, Integer>();
        parameters.put("id", 000001);
        return table.queryForObject(findTicket, parameters, Integer.class);
    }
    

}
