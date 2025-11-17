package BackEnd;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;



class UserManagerTest {

    @Autowired
    
    private UserManager userManager;

    private User user;

    @BeforeEach
    void setUp() {
        user = new User(
            10,
            "Alice",
            "Smith",
            "alice.smith@example.com",
            Role.ADMIN
        );
    }

    @Test
    void userManagerExistsTest() {
        assertNotNull(userManager, "UserManager should be initialized");
    }

    @Test
    void addUserTest() {
        userManager.addUser(user);
        int exists = userManager.userExists(user.getId());
        assertEquals(1, exists, "User should exist after being added");
    }

    @Test
    void getUserByIdTest() {
        userManager.addUser(user);
        User retrieved = userManager.getUserById(user.getId());
        assertNotNull(retrieved, "Retrieved user should not be null");
        assertEquals(user.getId(), retrieved.getId(), "ID should match");
        assertEquals(user.getFirstName(), retrieved.getFirstName(), "First name should match");
        assertEquals(user.getLastName(), retrieved.getLastName(), "Last name should match");
        assertEquals(user.getEmail(), retrieved.getEmail(), "Email should match");
        assertEquals(user.getRole(), retrieved.getRole(), "Role should match");
    }

    @Test
    void updateUserTest() {
        userManager.addUser(user);

        // Change properties
        user.setFirstName("Bob");
        user.setLastName("Johnson");
        user.setEmail("bob.johnson@example.com");
        user.setRole(Role.EMPLOYEE);

        userManager.updateUser(user);

        // Retrieve and check updated values
        User updated = userManager.getUserById(user.getId());
        assertEquals("Bob", updated.getFirstName(), "First name should be updated");
        assertEquals("Johnson", updated.getLastName(), "Last name should be updated");
        assertEquals("bob.johnson@example.com", updated.getEmail(), "Email should be updated");
        assertEquals(Role.EMPLOYEE, updated.getRole(), "Role should be updated");
    }

    @Test
    void multipleUserUpdatesTest() {
        userManager.addUser(user);

        user.setFirstName("Charlie");
        userManager.updateUser(user);

        User firstUpdate = userManager.getUserById(user.getId());
        assertEquals("Charlie", firstUpdate.getFirstName(), "First name should reflect first update");

        user.setEmail("charlie@example.com");
        userManager.updateUser(user);

        User secondUpdate = userManager.getUserById(user.getId());
        assertEquals("Charlie", secondUpdate.getFirstName(), "First name should remain the same");
        assertEquals("charlie@example.com", secondUpdate.getEmail(), "Email should reflect second update");
    }
}
