package BackEnd;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TicketTest {
	
	private Ticket newTicket;
	
	@BeforeEach void newTicket() {
		this.newTicket = new Ticket();
	}

	@Test
	void existsTest() {
		assertNotNull(newTicket);
	}
	
	@Test
	void titleTest() {
		assertEquals(newTicket.title, "Ticket 1");
	}
	
	@Test
	void titleInputTest() {
		newTicket.setTitle("Ticket 2");
		String ticketTitle = newTicket.getTitle();
		assertEquals("Ticket 2", ticketTitle);
	}
	
	@Test
	void idTest() {
		assertEquals(newTicket.id, 000001);
	}
	
	@Test
	void assigneeTest() {
		assertEquals(newTicket.assignees, Arrays.asList());
	}
	
	@Test
	void assigneeAddTest() {
		newTicket.addAssignee("Laptop Support");
		assertEquals(newTicket.assignees, Arrays.asList("Laptop Support"));
	}
	
	@Test
	void multipleAssigneeAddTest() {
		newTicket.addAssignee("Laptop Support");
		newTicket.addAssignee("Desktop Support");
		assertEquals(newTicket.assignees, Arrays.asList("Laptop Support", "Desktop Support"));
	}
	
	@Test
	void assigneeRemoveTest() {
		newTicket.addAssignee("Laptop Support");
		assertEquals(newTicket.assignees, Arrays.asList("Laptop Support"));
		newTicket.removeAssignee("Laptop Support");
		assertEquals(newTicket.assignees, Arrays.asList());
	}
}
