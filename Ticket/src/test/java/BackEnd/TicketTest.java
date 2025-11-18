package BackEnd;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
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
		assertEquals(newTicket.getAssignees(), Arrays.asList("Laptop Support"));
	}
	
	@Test
	void multipleAssigneeAddTest() {
		newTicket.addAssignee("Laptop Support");
		newTicket.addAssignee("Desktop Support");
		assertEquals(newTicket.getAssignees(), Arrays.asList("Laptop Support", "Desktop Support"));
	}
	
	@Test
	void assigneeRemoveTest() {
		newTicket.addAssignee("Laptop Support");
		assertEquals(newTicket.getAssignees(), Arrays.asList("Laptop Support"));
		newTicket.removeAssignee("Laptop Support");
		assertEquals(newTicket.getAssignees(), Arrays.asList());
	}

	@Test 
	void ticketTypeTest() {
		Type incident = Type.INCIDENT;
		assertEquals(Type.INCIDENT, incident, "Test the Type enum has type INCIDENT");

		Type request = Type.REQUEST;
		assertEquals(Type.REQUEST, request, "Test the Type enum has type REQUEST");
	}

	@Test
	void setTypeTest() {
		newTicket.setType(Type.INCIDENT);
		assertEquals(Type.INCIDENT, newTicket.getType(), "Test the Type has been set to Incident");

		newTicket.setType(Type.REQUEST);
		assertEquals(Type.REQUEST, newTicket.getType(), "Test the Type has been updated to Request");
	}

	@Test
	void setAssociatedEndUserTest(){
		newTicket.setEndUser("user0001");
		assertEquals("user0001", newTicket.getEndUser(), "Test the associated end user has been updated");

		newTicket.setEndUser("user0002");
		assertEquals("user0002", newTicket.getEndUser(), "Test the associated end user has been changed");
	}

	@Test
	void setCategoryTest() {
		newTicket.setCategory("Software Access");
		assertEquals("Software Access", newTicket.getCategory());

		newTicket.setCategory("New Hardware");
		assertEquals("New Hardware", newTicket.getCategory());
	}
	
	@Test
	void setAssigneesTest() {
		newTicket.setAssignees(new ArrayList<String>(Arrays.asList("Buenos Aires", "Córdoba", "La Plata")));
		assertEquals(Arrays.asList("Buenos Aires", "Córdoba", "La Plata"), newTicket.getAssignees());
	}

}
