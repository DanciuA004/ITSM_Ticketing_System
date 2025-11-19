package BackEnd;

import static org.junit.jupiter.api.Assertions.*;

import javax.sql.DataSource;

<<<<<<< HEAD
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.boot.jdbc.test.autoconfigure.JdbcTest;
import org.springframework.boot.test.context.SpringBootTest;

@Transactional
@ExtendWith(SpringExtension.class)
@SpringBootTest
public class TicketManagerTest {
    @Autowired
    private NamedParameterJdbcTemplate namedjdbcTemplate;


    @Test
	public void existsTest() {
        TicketManager manager = new TicketManager(this.namedjdbcTemplate);
		assertNotNull(manager);
	}

    @Test
    public void testAddTicket() {
        Ticket newTicket = new Ticket();
        TicketManager manager = new TicketManager(this.namedjdbcTemplate);

=======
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
>>>>>>> BE-User
        manager.upload(newTicket);
        assertEquals(1, manager.search(000001));
        //get ticket info and put into ticket item and send back
        //search ticket by ID
    }
}
