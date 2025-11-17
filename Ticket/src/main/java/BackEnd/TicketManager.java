package BackEnd;

<<<<<<< HEAD
import java.util.Optional;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Service
public class TicketManager {

    @Autowired
    private TicketRepository repository;
    

    public TicketManager(NamedParameterJdbcTemplate jdbcTemplate) {
        //this.table = jdbcTemplate;
    }

    @RequestMapping("/upload")
    public String upload() {

        Ticket ticket = new Ticket();
        ticket.setType(Type.INCIDENT);
        ticket.setTitle("Title 4");
        ticket.setAssignees("User4");
        ticket.setCategory("FaultAgain");
        ticket.setEndUser("User4");
        String result = "Error";
        try {
            repository.save(ticket);
            result = "Done";
        } catch (DataAccessException e) {
            System.out.println("Error");
            System.out.println(e);

        }
        return result;
    }

    @RequestMapping("/search")
    public String search() {

        Optional<Ticket> answer;
        Long id = (long) 000001;
        Ticket ticket = new Ticket();
        ticket.setTitle("No");
        try {
            answer = repository.findById(id);
            ticket = answer.orElse(null);
        } catch (DataAccessException e) {
            System.out.println("Error");
            System.out.println(e);

        }
        
        String res = "No";

        if(ticket != null){
            res = ticket.title;
        }

        return res;
    }

    public void setDataSource(DataSource dataSource) {
        //this.table = new NamedParameterJdbcTemplate(dataSource);
=======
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
>>>>>>> BE-User
    }
    

}
