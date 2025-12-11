package BackEnd;

import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import org.apache.catalina.connector.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Backend API controller for fetching ticket data from the database.
 */
@RestController
@RequestMapping("/api/tickets")
public class TicketController {

	private final TicketRepository ticketRepository;
	
	// Basic email regex to match frontend: [^@\s]+@[^@\s]+\.[^@\s]+
    private static final Pattern EMAIL_REGEX =
            Pattern.compile("[^@\\s]+@[^@\\s]+\\.[^@\\s]+", Pattern.CASE_INSENSITIVE);


	/**
	 * Constructor initialises the TicketRepository datasource to send queries to.
	 * 
	 * @param ticketRepository The datasource holding the tickets table
	 */
	public TicketController(TicketRepository ticketRepository) {
		this.ticketRepository = ticketRepository;
	}

	/**
	 * Post mapping response for when a user submits a new ticket.
	 * 
	 * @param req The request body from the frontend holding the tickets data, compiled from user input
	 * @return Error message if a required field is not filled, else an OK response if ticket saved in DB successfully
	 */
	@PostMapping
	public ResponseEntity<?> createTicket(@RequestBody TicketCreateRequest req) {

		// server-side validation for required fields
		if (req.getTitle() == null || req.getTitle().trim().isEmpty()) {
			return ResponseEntity.badRequest().body(Map.of("message", "Title is required"));
		}

		if (req.getDescription() == null || req.getDescription().trim().isEmpty()) {
			return ResponseEntity.badRequest().body(Map.of("message", "Description is required"));
		}

		if (req.getPriority() == null || req.getPriority().trim().isEmpty()) {
			return ResponseEntity.badRequest().body(Map.of("message", "Priority is required"));
		}

		if (req.getCategory() == null || req.getCategory().trim().isEmpty()) {
			return ResponseEntity.badRequest().body(Map.of("message", "Category is required"));
		}

		if (req.getEmail() == null || req.getEmail().trim().isEmpty()) {
			return ResponseEntity.badRequest().body(Map.of("message", "email is required"));
		}
		
		if (!EMAIL_REGEX.matcher(req.getEmail().trim()).matches()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Please enter a valid email"));
        }
		
		if (req.getType() == null || req.getType().toString().trim().isEmpty()) {
			return ResponseEntity.badRequest().body(Map.of("message", "Type is required"));
		}

		// Create the ticket instance and fills it with the data entered by the user
		Ticket t = new Ticket();
		t.setTitle(req.getTitle());
		t.setDescription(req.getDescription());
		t.setPriority(req.getPriority());
		t.setCategory(req.getCategory());
		t.setEmail(req.getEmail());

		// Forces given incident/request param to match enum format
		t.setType(Type.forceEnum(req.getType()));

		Ticket saved = ticketRepository.save(t);

		// Forces the created ticket to be made successfully then returns it
		return ResponseEntity.ok(Map.of("ticket", saved));
	}

	/**
	 * Get mapping response when querying for a ticket by ID.
	 * 
	 * @param id ID of the ticket to query for
	 * @return OK response with ticket data if found, else a ticket not found message
	 */
	// this method is not used in release-1.0
	@GetMapping("/{id}")
	public ResponseEntity<?> getTicketById(@PathVariable("id") Integer id) {

		return ticketRepository.findById(id).<ResponseEntity<?>>map(t -> ResponseEntity.ok(Map.of("ticket", t)))
			.orElseGet(() -> ResponseEntity.status(404).body(Map.of("message", "Ticket not found.")));
	}
	
	/**
	 * Get mapping response when querying for a list of tickets.
	 * 
	 * @param email Not required. Used to query for tickets with this email
	 * @param title Not required. Used to query for tickets with this title
	 * @return List of tickets found by the query to DB using none, one or both parameters
	 */
	@GetMapping
	public ResponseEntity<?> searchTickets(@RequestParam(name = "email", required = false) String email,
		@RequestParam(name = "title", required = false) String title) {

		// In release-1.0 this is the only method used
		if (email == null && title == null) {
			List<Ticket> all = ticketRepository.findAll();
			ObjectMapper mapper = new ObjectMapper();
			String response = null;
			
			try {
				response = mapper.writeValueAsString(all);
			} catch (JsonProcessingException e) {
				e.printStackTrace();
			}

			if(response == null){
				return (ResponseEntity<?>) ResponseEntity.status(500);
			} else {
				return ResponseEntity.ok(all);
			}
		}

		if (email != null && title == null) {
			List<Ticket> byEmail = ticketRepository.findByEmail(email);
			
			return ResponseEntity.ok(Map.of("tickets", byEmail));
		}

		if (email == null && title != null) {
			List<Ticket> byTitle = ticketRepository.findByTitleContainingIgnoreCase(title);

			return ResponseEntity.ok(Map.of("tickets", byTitle));
		}

		List<Ticket> filtered = ticketRepository.findByEmail(email).stream()
			.filter(t -> t.getTitle() != null && t.getTitle().toLowerCase().contains(title.toLowerCase())).toList();
		
		return ResponseEntity.ok(Map.of("tickets", filtered));		
	}
}
