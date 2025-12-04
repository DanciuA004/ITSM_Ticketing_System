package BackEnd;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import java.util.Optional;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
public class AuthControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private UserRepository userRepository;

	@Test
	public void loginSucceedsWhenUserExists() throws Exception {
		String requestBody = """
				{
				  "email": "test@example.com",
				  "password": "secret123"
				}
				""";

		User fake = new User();
		fake.setId(1);
		fake.setEmail("test@example.com");
		fake.setRole(Role.END_USER);
		fake.setPassword(BCrypt.hashpw("secret123", BCrypt.gensalt()));

		when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(fake));

		mockMvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON).content(requestBody))
				.andExpect(status().isOk()).andExpect(jsonPath("$.message").value("Login successful"))
				.andExpect(jsonPath("$.user.email").value("test@example.com")).andExpect(jsonPath("$.token").exists());
	}

	@Test
	public void loginFailsWhenUserNotFound() throws Exception {
		String requestBody = """
				{
				  "email": "unknown@example.com",
				  "password": "anything"
				}
				""";

		when(userRepository.findByEmail("unknown@example.com")).thenReturn(Optional.empty());

		mockMvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON).content(requestBody))
				.andExpect(status().isUnauthorized())
				.andExpect(jsonPath("$.message").value("Invalid email or password"));

		verify(userRepository, never()).save(any());
	}

	@Test
	public void loginFailsWhenPasswordIsIncorrect() throws Exception {
		String requestBody = """
				{
				  "email": "test@example.com",
				  "password": "wrongpass"
				}
				""";

		User fake = new User();
		fake.setId(1);
		fake.setEmail("test@example.com");
		fake.setRole(Role.END_USER);
		fake.setPassword(BCrypt.hashpw("correctpass", BCrypt.gensalt()));

		when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(fake));

		mockMvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON).content(requestBody))
				.andExpect(status().isUnauthorized())
				.andExpect(jsonPath("$.message").value("Invalid email or password"));

		verify(userRepository, never()).save(any());
	}

	@Test
	public void registerSucceedsForNewUser() throws Exception {
		String requestBody = """
				{
				  "firstName": "Charlie",
				  "lastName": "Brown",
				  "email": "charlie@example.com",
				  "password": "secret123",
				  "confirm": "secret123"
				}
				""";

		when(userRepository.findByEmail("charlie@example.com")).thenReturn(Optional.empty());

		User saved = new User();
		saved.setFirstName("Charlie");
		saved.setLastName("Brown");
		saved.setId(100);
		saved.setEmail("charlie@example.com");
		saved.setRole(Role.END_USER);
		saved.setPassword(BCrypt.hashpw("secret123", BCrypt.gensalt()));

		when(userRepository.save(any(User.class))).thenReturn(saved);

		System.out.println("This is the" + saved.getFirstName());
		
		mockMvc.perform(post("/api/auth/register").contentType(MediaType.APPLICATION_JSON).content(requestBody))
				.andExpect(status().isOk()).andExpect(jsonPath("$.message").value("Registration successful"))
				.andExpect(jsonPath("$.user.email").value("charlie@example.com"));
	}

	@Test
	public void registerFailsWhenPasswordsDoNotMatch() throws Exception {
		String requestBody = """
				{
				  "firstName": "Alice",
				  "lastName": "Brown",
				  "email": "alice@example.com",
				  "password": "secret123",
				  "confirm": "different"
				}
				""";

		mockMvc.perform(post("/api/auth/register").contentType(MediaType.APPLICATION_JSON).content(requestBody))
				.andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").value("Passwords do not match"));

		verify(userRepository, never()).save(any());
	}

	@Test
	public void registerFailsWhenEmailAlreadyExists() throws Exception {
		String requestBody = """
				{
				  "firstName": "Bob",
				  "lastName": "Brown",
				  "email": "bob@example.com",
				  "password": "secret123",
				  "confirm": "secret123"
				}
				""";

		User existing = new User();
		existing.setId(42);
		existing.setEmail("bob@example.com");

		when(userRepository.findByEmail("bob@example.com")).thenReturn(Optional.of(existing));

		mockMvc.perform(post("/api/auth/register").contentType(MediaType.APPLICATION_JSON).content(requestBody))
				.andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").value("Email already registered"));

		verify(userRepository, never()).save(any());
	}

	@Test
	public void registerFailsFirstNameEmpty() throws Exception {
		String requestBody = """
				{
				  "firstName": "",
				  "lastName": "Brown",
				  "email": "bob@example.com",
				  "password": "secret123",
				  "confirm": "secret123"
				}
				""";

		mockMvc.perform(post("/api/auth/register").contentType(MediaType.APPLICATION_JSON).content(requestBody))
				.andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").value("First name is required"));

		verify(userRepository, never()).save(any());
	}
	
	@Test
	public void registerFailsLastNameEmpty() throws Exception {
		String requestBody = """
				{
				  "firstName": "fail",
				  "lastName": "",
				  "email": "bob@example.com",
				  "password": "secret123",
				  "confirm": "secret123"
				}
				""";

		mockMvc.perform(post("/api/auth/register").contentType(MediaType.APPLICATION_JSON).content(requestBody))
				.andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").value("Last name is required"));

		verify(userRepository, never()).save(any());
	}

}
