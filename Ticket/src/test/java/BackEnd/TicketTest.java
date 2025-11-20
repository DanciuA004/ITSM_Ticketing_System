package BackEnd;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TicketTest {
	
	private Ticket newTicket;
	
	private User newUser;
	
	@BeforeEach void newTicket() {
		this.newTicket = new Ticket();
	}
	
	@BeforeEach
    void newUser() {
        this.newUser = new User(1, "John", "Doe", "john.doe@example.com", Role.EMPLOYEE);
    }

	@Test
	void existsTest() {
		assertNotNull(newTicket);
	}
	
	@Test
	void titleTest() {
		newTicket.setTitle("Ticket 1");
		assertEquals(newTicket.title, "Ticket 1");
	}
	
	@Test
	void titleInputTest() {
		newTicket.setTitle("Ticket 2");
		String ticketTitle = newTicket.getTitle();
		assertEquals("Ticket 2", ticketTitle);
	}
	
	@Test
	void assigneeTest() {
		assertEquals(newTicket.assignees, Collections.<User>emptySet());
	}
	
	@Test
	void assigneeAddTest() {
		newTicket.addAssignee(newUser);
		assertEquals(newTicket.getAssignees(), new HashSet<User>(Arrays.asList(newUser)));
	}
	
	@Test
	void multipleAssigneeAddTest() {
		newTicket.addAssignee(newUser);
		User newUser2 = new User(2, "Alice", "Smith", "Alice.Smith@example.com", Role.ADMIN);
		newTicket.addAssignee(newUser2);
		assertEquals(newTicket.getAssignees(), new HashSet<>(Arrays.asList(newUser, newUser2)));
	}
	
	@Test
	void assigneeRemoveTest() {
		newTicket.addAssignee(newUser);
		assertEquals(newTicket.getAssignees(), new HashSet<>(Arrays.asList(newUser)));
		newTicket.removeAssignee(newUser);
		assertEquals(newTicket.getAssignees(), new HashSet<>(Arrays.asList()));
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
		User newUser2 = new User(2, "Alice", "Smith", "Alice.Smith@example.com", Role.ADMIN);
		newTicket.setAssignees(new HashSet<User>(Arrays.asList(newUser, newUser2)));
		assertEquals(new HashSet<User>(Arrays.asList(newUser, newUser2)), newTicket.getAssignees());
	}

}
