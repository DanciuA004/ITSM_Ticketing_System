package BackEnd;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

	private final TicketRepository ticketRepository;

	public TicketController(TicketRepository ticketRepository) {
		this.ticketRepository = ticketRepository;
	}

	@PostMapping
	public ResponseEntity<?> createTicket(@RequestBody TicketCreateRequest req) {

		// server-side validation for required fields
		if (req.getTitle() == null || req.getTitle().trim().isEmpty()) {
			return ResponseEntity.badRequest().body(Map.of("message", "Title is required"));
		}
		
		if (req.getDescription() == null || req.getDescription().trim().isEmpty()) {
			return ResponseEntity.badRequest().body(Map.of("message", "Description is required"));
		}


		Ticket t = new Ticket();
		t.setTitle(req.getTitle());
		t.setDescription(req.getDescription());
		t.setPriority(req.getPriority());
		t.setCategory(req.getCategory());
		t.setEmail(req.getEmail());

		// forces given incident/request param to match enum format
		if (req.getType() != null) {
			t.setType(Type.forceEnum(req.getType()));
		}

		Ticket saved = ticketRepository.save(t);

		return ResponseEntity.ok(Map.of("ticket", saved));
	}
}
