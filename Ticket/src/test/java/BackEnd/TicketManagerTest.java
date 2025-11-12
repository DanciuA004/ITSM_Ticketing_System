package BackEnd;

import static org.junit.jupiter.api.Assertions.*;

import javax.sql.DataSource;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

public class TicketManagerTest {
    @Autowired
    private NamedParameterJdbcTemplate jdbcTemplate;

    private Ticket newTicket;
    private TicketManager manager;
	
	@BeforeEach void newTicket() {
		this.newTicket = new Ticket();
        manager = new TicketManager(jdbcTemplate);
    }

    @Test
	void existsTest() {
		assertNotNull(this.manager);
	}

    @Test
    void testAddTicket() {
        manager.upload(newTicket);
        assertEquals(1, manager.search(000001));
        //get ticket info and put into ticket item and send back
        //search ticket by ID
    }
}
