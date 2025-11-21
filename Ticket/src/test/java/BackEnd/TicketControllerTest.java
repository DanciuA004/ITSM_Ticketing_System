package BackEnd;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;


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

        mockMvc.perform(post("/api/tickets")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ticket.id").value(1))
                .andExpect(jsonPath("$.ticket.title").value("Printer broken"));
    }
}
