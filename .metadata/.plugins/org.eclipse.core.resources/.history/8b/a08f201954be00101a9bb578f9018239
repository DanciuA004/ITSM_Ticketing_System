package BackEnd;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TicketTest {
	
	private Ticket newTicket;
	
	@BeforeEach void newTicket() {
		this.newTicket = new Ticket();
	}
	
	private void provideInput(String input) {
		ByteArrayInputStream testInput = new ByteArrayInputStream(input.getBytes());
	    System.setIn(testInput);
	}

	@Test
	void existsTest() {
		assertNotNull(newTicket);
	}
	
	@Test
	void titleTest() {
		assertEquals(newTicket.Title, "Ticket 1");
	}
	
	@Test
	void titleInputTest() {
		newTicket.setTitle("Ticket 2");
		String ticketTitle = newTicket.getTitle();
		assertEquals("Ticket 2", ticketTitle);
	}
}
