package BackEnd;

import java.util.HashMap;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TicketManager {

    private NamedParameterJdbcTemplate table;

    public TicketManager(NamedParameterJdbcTemplate jdbcTemplate) {
        this.table = jdbcTemplate;
    }

    @RequestMapping("/upload")
    public String upload() {
        String uploadTicket = "INSERT INTO tickets VALUES (000002,:title,:user,:user,:req,:category)";
        Map<String, String> parameters = new HashMap<String, String>();
        parameters.put("title", "Title 2");
        parameters.put("user", "Test_user2");
        parameters.put("user", "Test_user2");
        parameters.put("req", "Request");
        parameters.put("category", "Hardware");

        table.update(uploadTicket, parameters);
        return "Done";
    }

    @RequestMapping("/search")
    public String search() {
        Ticket ticket = new Ticket();
        String findTicket = "SELECT COUNT(id) FROM tickets";
        Map<String, Integer> parameters = new HashMap<String, Integer>();
        int answer = table.queryForObject(findTicket, parameters, Integer.class);
        return String.valueOf(answer);
    }

    public void setDataSource(DataSource dataSource) {
        this.table = new NamedParameterJdbcTemplate(dataSource);
    }
    

}
