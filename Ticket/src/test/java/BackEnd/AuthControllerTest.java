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
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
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
        fake.setPassword("secret123");

        when(userRepository.findByEmail("test@example.com"))
                .thenReturn(Optional.of(fake));

        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.message").value("Login successful"))
            .andExpect(jsonPath("$.user.email").value("test@example.com"))
            .andExpect(jsonPath("$.token").exists());
    }


    @Test
    public void loginFailsWhenUserNotFound() throws Exception {
        String requestBody = """
            {
              "email": "unknown@example.com",
              "password": "anything"
            }
            """;

        when(userRepository.findByEmail("unknown@example.com"))
                .thenReturn(Optional.empty());

        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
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
        fake.setPassword("correctpass");

        when(userRepository.findByEmail("test@example.com"))
                .thenReturn(Optional.of(fake));

        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
            .andExpect(status().isUnauthorized())
            .andExpect(jsonPath("$.message").value("Invalid email or password"));

        verify(userRepository, never()).save(any());
    }

}
