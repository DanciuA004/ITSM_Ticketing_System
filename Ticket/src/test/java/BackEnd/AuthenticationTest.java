package BackEnd;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AuthenticationTest {

	@Autowired
	private WebApplicationContext context;

	private MockMvc mockMvc;

	@Before
	public void setup() {
		mockMvc = MockMvcBuilders
				.webAppContextSetup(context)
				.apply(springSecurity())
				.build();
	}

	// Test that unauthenticated users are redirected when accessing root path
	@Test
	public void unauthenticatedUserRedirectedFromRoot() throws Exception {
		mockMvc.perform(get("/"))
				.andExpect(status().is3xxRedirection());
	}

	// Test that unauthenticated users can access /login
	@Test
	public void unauthenticatedUserCanAccessLogin() throws Exception {
		mockMvc.perform(get("/login"))
				.andExpect(status().isOk());
	}

	// Test that unauthenticated users can POST to /register
	@Test
	public void unauthenticatedUserCanPostToRegister() throws Exception {
		String requestBody = """
				{
				  "email": "uniqueuser@example.com",
				  "password": "password123",
				  "firstName": "Test",
				  "lastName": "User"
				}
				""";

		mockMvc.perform(post("/register")
				.contentType(MediaType.APPLICATION_JSON)
				.content(requestBody))
				.andExpect(status().is2xxSuccessful());
	}

	// Test that unauthenticated users cannot access /api/tickets (redirected to login)
	@Test
	public void unauthenticatedUserCannotAccessTickets() throws Exception {
		mockMvc.perform(get("/api/tickets"))
				.andExpect(status().is3xxRedirection());
	}

	// Test that authenticated users can access /api/tickets
	@Test
	@WithMockUser(roles = "USER")
	public void authenticatedUserCanAccessTickets() throws Exception {
		mockMvc.perform(get("/api/tickets"))
				.andExpect(status().isOk());
	}

	// Test that unauthenticated users cannot POST to /api/tickets (redirected to login)
	@Test
	public void unauthenticatedUserCannotCreateTicket() throws Exception {
		String requestBody = """
				{
				    "title": "Test Ticket",
				    "description": "Test Description",
				    "priority": "P1",
				    "type": "INCIDENT",
				    "category": "Hardware",
				    "email": "test@example.com"
				}
				""";

		mockMvc.perform(post("/api/tickets")
				.contentType(MediaType.APPLICATION_JSON)
				.content(requestBody))
				.andExpect(status().is3xxRedirection());
	}

	// Test that authenticated users can POST to /api/tickets
	@Test
	@WithMockUser(roles = "USER")
	public void authenticatedUserCanCreateTicket() throws Exception {
		String requestBody = """
				{
				    "title": "Test Ticket",
				    "description": "Test Description",
				    "priority": "P1",
				    "type": "INCIDENT",
				    "category": "Hardware",
				    "email": "test@example.com"
				}
				""";

		mockMvc.perform(post("/api/tickets")
				.contentType(MediaType.APPLICATION_JSON)
				.content(requestBody))
				.andExpect(status().isOk());
	}

	// Test that unauthenticated users cannot access /login-success (redirected to login)
	@Test
	public void unauthenticatedUserCannotAccessLoginSuccess() throws Exception {
		mockMvc.perform(get("/login-success"))
				.andExpect(status().is3xxRedirection());
	}

	// Test that authenticated users can access /login-success
	@Test
	@WithMockUser(roles = "USER")
	public void authenticatedUserCanAccessLoginSuccess() throws Exception {
		mockMvc.perform(get("/login-success"))
				.andExpect(status().isOk());
	}

	// Test that /api/auth/login endpoint requires authentication (not in permitAll)
	@Test
	public void unauthenticatedUserCannotAccessApiAuthLogin() throws Exception {
		String requestBody = """
				{
				  "email": "test@example.com",
				  "password": "password123"
				}
				""";

		mockMvc.perform(post("/api/auth/login")
				.contentType(MediaType.APPLICATION_JSON)
				.content(requestBody))
				.andExpect(status().is3xxRedirection()); // Redirected to login
	}

	// Test that /api/auth/register endpoint requires authentication (not in permitAll)
	@Test
	public void unauthenticatedUserCannotAccessApiAuthRegister() throws Exception {
		String requestBody = """
				{
				  "firstName": "John",
				  "lastName": "Doe",
				  "email": "newuser@example.com",
				  "password": "password123",
				  "confirm": "password123"
				}
				""";

		mockMvc.perform(post("/api/auth/register")
				.contentType(MediaType.APPLICATION_JSON)
				.content(requestBody))
				.andExpect(status().is3xxRedirection()); // Redirected to login
	}

	// Test that authenticated users have access to /login and /login-success
	@Test
	@WithMockUser(roles = "USER")
	public void authenticatedUserCanAccessPublicAndProtectedPages() throws Exception {
		mockMvc.perform(get("/login"))
				.andExpect(status().isOk());

		mockMvc.perform(get("/login-success"))
				.andExpect(status().isOk());
	}

	// Test that authenticated users with default role can access protected endpoints
	@Test
	@WithMockUser
	public void authenticatedUserWithDefaultRoleCanAccessProtectedResources() throws Exception {
		mockMvc.perform(get("/api/tickets"))
				.andExpect(status().isOk());
	}

	// Test that GET requests to non-existent protected endpoints redirect to login
	@Test
	public void unauthenticatedUserRedirectedFromNonExistentProtectedPath() throws Exception {
		mockMvc.perform(get("/api/protected/random"))
				.andExpect(status().is3xxRedirection());
	}

	// Test that authenticated users can access non-existent protected paths (will get 404 but pass auth)
	@Test
	@WithMockUser(roles = "USER")
	public void authenticatedUserGetsNotFoundForNonExistentPath() throws Exception {
		mockMvc.perform(get("/api/protected/random"))
				.andExpect(status().isNotFound());
	}
}
