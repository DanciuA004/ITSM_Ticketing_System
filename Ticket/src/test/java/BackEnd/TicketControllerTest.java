package BackEnd;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Optional;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class TicketControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private TicketRepository ticketRepository;

	@Test
	public void createsTicketSuccessfully() throws Exception {

		String requestBody = """
				{
				    "title": "Printer broken",
				    "description": "Cannot print in lab 3",
				    "priority": "P1",
				    "type": "INCIDENT",
				    "category": "Hardware",
				    "email": "student@example.com"
				}
				""";

		Ticket saved = new Ticket();
		saved.setId(1);
		saved.setTitle("Printer broken");

		when(ticketRepository.save(any())).thenReturn(saved);

		mockMvc.perform(post("/api/tickets").contentType(MediaType.APPLICATION_JSON).content(requestBody))
				.andExpect(status().isOk()).andExpect(jsonPath("$.ticket.id").value(1))
				.andExpect(jsonPath("$.ticket.title").value("Printer broken"));
	}

	@Test
	public void returns400WhenTitleIsMissing() throws Exception {
		String requestBody = """
				{
				    "title": "",
				    "description": "Cannot print in lab 3",
				    "priority": "P1",
				    "type": "INCIDENT",
				    "category": "Hardware",
				    "email": "student@example.com"
				}
				""";

		mockMvc.perform(post("/api/tickets").contentType(MediaType.APPLICATION_JSON).content(requestBody))
				.andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").value("Title is required"));

		// make sure we never try to save an invalid ticket
		verify(ticketRepository, never()).save(any());
	}

	@Test
	public void returns400WhenDescriptionIsMissing() throws Exception {
		String requestBody = """
				{
				    "title": "Printer broken",
				    "description": "",
				    "priority": "P1",
				    "type": "INCIDENT",
				    "category": "Hardware",
				    "email": "student@example.com"
				}
				""";

		mockMvc.perform(post("/api/tickets").contentType(MediaType.APPLICATION_JSON).content(requestBody))
				.andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").value("Description is required"));

		// make sure we never try to save an invalid ticket
		verify(ticketRepository, never()).save(any());
	}

	@Test
	public void returns400WhenPriorityIsMissing() throws Exception {
		String requestBody = """
				{
				    "title": "Printer broken",
				    "description": "Cannot print in lab 3",
				    "priority": "",
				    "type": "INCIDENT",
				    "category": "Hardware",
				    "email": "student@example.com"
				}
				""";

		mockMvc.perform(post("/api/tickets").contentType(MediaType.APPLICATION_JSON).content(requestBody))
				.andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").value("Priority is required"));

		// make sure we never try to save an invalid ticket
		verify(ticketRepository, never()).save(any());
	}

	@Test
	public void returns400WhenCategoryIsMissing() throws Exception {
		String requestBody = """
				{
				    "title": "Printer broken",
				    "description": "Cannot print in lab 3",
				    "priority": "P1",
				    "type": "INCIDENT",
				    "category": "",
				    "email": "student@example.com"
				}
				""";

		mockMvc.perform(post("/api/tickets").contentType(MediaType.APPLICATION_JSON).content(requestBody))
				.andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").value("Category is required"));

		// make sure we never try to save an invalid ticket
		verify(ticketRepository, never()).save(any());
	}

	@Test
	public void returns400WhenEmailIsMissing() throws Exception {
		String requestBody = """
				{
				    "title": "Printer broken",
				    "description": "Cannot print in lab 3",
				    "priority": "P1",
				    "type": "INCIDENT",
				    "category": "Hardware",
				    "email": ""
				}
				""";

		mockMvc.perform(post("/api/tickets").contentType(MediaType.APPLICATION_JSON).content(requestBody))
				.andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").value("email is required"));

		// make sure we never try to save an invalid ticket
		verify(ticketRepository, never()).save(any());
	}
	
	@Test
	public void returns400WhenTypeIsMissing() throws Exception {
		String requestBody = """
				{
				    "title": "Printer broken",
				    "description": "Cannot print in lab 3",
				    "priority": "P1",
				    "type": "",
				    "category": "Hardware",
				    "email": "student@example.com"
				}
				""";

		mockMvc.perform(post("/api/tickets").contentType(MediaType.APPLICATION_JSON).content(requestBody))
				.andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").value("Type is required"));

		// make sure we never try to save an invalid ticket
		verify(ticketRepository, never()).save(any());
	}
	
	@Test
	public void returns400WhenEmailFormatIsIncorrect() throws Exception {
		String requestBody = """
				{
				    "title": "Printer broken",
				    "description": "Cannot print in lab 3",
				    "priority": "P1",
				    "type": "INCIDENT",
				    "category": "Hardware",
				    "email": "student"
				}
				""";

		mockMvc.perform(post("/api/tickets").contentType(MediaType.APPLICATION_JSON).content(requestBody))
				.andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").value("Please enter a valid email"));

		// make sure we never try to save an invalid ticket
		verify(ticketRepository, never()).save(any());
	}

	@Test
	public void findTicketById() throws Exception {
		String requestBody = """
				{
				    "title": "Printer broken",
				    "description": "Cannot print in lab 3",
				    "priority": "P1",
				    "type": "INCIDENT",
				    "category": "Hardware",
				    "email": "student@example.com"
				}
				""";

		Ticket saved = new Ticket();
		saved.setId(5);
		saved.setTitle("Printer broken");

		when(ticketRepository.findById((long) 5).thenReturn(Optional.of(t)));

		mockMvc.perform(post("/api/tickets").contentType(MediaType.APPLICATION_JSON).content(requestBody));
		mockMvc.perform(get("/api/tickets/{id}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.ticket.id").value(5));
	}

	@Test
	public void findTicketByEmail() throws Exception {
		String requestBody = """
				{
				    "title": "Printer broken",
				    "description": "Cannot print in lab 3",
				    "priority": "P1",
				    "type": "INCIDENT",
				    "category": "Hardware",
				    "email": "student@example.com"
				}
				""";

		Ticket saved = new Ticket();
		
		when(ticketRepository.findByEmail("student@example.com").thenReturn(Optional.of(t)));
		
		mockMvc.perform(post("/api/tickets").contentType(MediaType.APPLICATION_JSON).content(requestBody));
		mockMvc.perform(get("/api/tickets"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.ticket.email").value("student@example.com"));
	}

	@Test
	public void findTicketByTitle() throws Exception {
		String requestBody = """
				{
				    "title": "Printer broken",
				    "description": "Cannot print in lab 3",
				    "priority": "P1",
				    "type": "INCIDENT",
				    "category": "Hardware",
				    "email": "student@example.com"
				}
				""";

		Ticket saved = new Ticket();

		when(ticketRepository.findByTitleContainingIgnoreCase("printer broken").thenReturn(Optional.of(t)));

		mockMvc.perform(post("/api/tickets").contentType(MediaType.APPLICATION_JSON).content(requestBody));
		mockMvc.perform(get("/api/tickets"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.ticket.title").value("Printer broken"));
	}
}
