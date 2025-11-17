package BackEnd;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UserTest {

    private User user;

    @BeforeEach
    void setUp() {
        user = new User(
            1,
            "John",
            "Doe",
            "john.doe@example.com",
            Role.EMPLOYEE
        );
    }

    @Test
    void existsTest() {
        assertNotNull(user, "User should be created");
    }

    @Test
    void idTest() {
        assertEquals(1, user.getId(), "InitialID 1");
        user.setId(2);
        assertEquals(2, user.getId(), "UpdatedID 2");
    }

    @Test
    void firstNameTest() {
        assertEquals("John", user.getFirstName(), "Initial first name should be John");
        user.setFirstName("Alice");
        assertEquals("Alice", user.getFirstName(), "Updated first name should be Alice");
    }

    @Test
    void lastNameTest() {
        assertEquals("Doe", user.getLastName(), "Initial last name should be Doe");
        user.setLastName("Smith");
        assertEquals("Smith", user.getLastName(), "Updated last name should be Smith");
    }

    @Test
    void emailTest() {
        assertEquals("john.doe@example.com", user.getEmail(), "Initial email should match");
        user.setEmail("alice.smith@example.com");
        assertEquals("alice.smith@example.com", user.getEmail(), "Updated email should match");
    }

    @Test
    void roleTest() {
        assertEquals(Role.EMPLOYEE, user.getRole(), "Initial role should be EMPLOYEE");
        user.setRole(Role.ADMIN);
        assertEquals(Role.ADMIN, user.getRole(), "Updated role should be ADMIN");
    }
}
