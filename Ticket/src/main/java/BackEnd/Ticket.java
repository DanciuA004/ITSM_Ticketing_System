package BackEnd;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

/**
 * Ticket Entity Class, outlining the attributes of a ticket and their mapping to the columns in the database.
 */
@Entity
@Table(name = "tickets", schema = "tickets")
public class Ticket {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	public Integer id;

	@Column(name = "title")
	public String title;

	@ManyToMany
	@JoinTable(name = "users_tickets_assigned", joinColumns = @JoinColumn(name = "ticket_id"), inverseJoinColumns = @JoinColumn(name = "user_id"))
	public Set<User> assignees = new HashSet<User>();

	@Column(name = "ticket_type")
	@Enumerated(EnumType.STRING)
	private Type type;

	@Column(name = "associated_end_user")
	private String endUser;

	@Column(name = "category")
	private String category;

	@Column(name = "description")
	private String description;

	@Column(name = "priority")
	private String priority;

	@Column(name = "email")
	private String email;

	/**
	 * Default constructor.
	 */
	public Ticket() {}

	/**
	 * Setter for title.
	 * @param newTitle New title for the ticket 
	 */
	public void setTitle(String newTitle) {
		title = newTitle;
	}

	/**
	 * Getter for title.
	 * @return Ticket title
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * Setter for assignees.
	 * @param assignees New set of user assignees for the ticket
	 */
	public void setAssignees(Set<User> assignees) {
		this.assignees = assignees;
	}

	/**
	 * Getter for assignees.
	 * @return Set of user assignees associated with the ticket
	 */
	public Set<User> getAssignees() {
		return assignees;
	}

	/**
	 * Method to asign a user to a tickets assignees.
	 * @param assignee The user to add to the set of assignees
	 */
	public void addAssignee(User assignee) {
		assignees.add(assignee);
	}

	/**
	 * Method to remove a user from the assignee set of a ticket.
	 * @param assignee The user to remove from the set of assignees
	 */
	public void removeAssignee(User assignee) {
		assignees.remove(assignee);
	}

	/**
	 * Setter for type.
	 * @param type New type for the ticket
	 */
	public void setType(Type type) {
		this.type = type;
	}

	/**
	 * Getter for ticket type.
	 * @return Ticket type 
	 */
	public Type getType() {
		return this.type;
	}

	/**
	 * Setter for end user associated with the ticket.
	 * @param user The user associated with the ticket
	 */
	public void setEndUser(String user) {
		this.endUser = user;
	}

	/**
	 * Getter for end user associated with the ticket.
	 * @return The end user associated with the ticket
	 */
	public String getEndUser() {
		return endUser;
	}

	/**
	 * Setter for the category of the ticket.
	 * @param category The new category of the ticket
	 */
	public void setCategory(String category) {
		this.category = category;
	}

	/**
	 * Getter for the category.
	 * @return The category of the ticket
	 */
	public String getCategory() {
		return this.category;
	}

	/**
	 * Setter for the description of the ticket.
	 * @param description The new description of the ticket
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * Getter for the description of the ticket.
	 * @return The description of the ticket
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * Setter for the priority of the ticket.
	 * @param priority The new priority of the ticket
	 */
	public void setPriority(String priority) {
		this.priority = priority;
	}

	/**
	 * Getter for the priority of the ticket.
	 * @return The priority of the ticket
	 */
	public String getPriority() {
		return priority;
	}

	/**
	 * Setter for the email user attached to ticket.
	 * @param email The email the user has input to attach to the ticket
	 */
	public void setEmail(String email) {
		this.email = email;

	}

	/**
	 * Getter for the email attached to the ticket.
	 * @return The email the user has attached to the ticket
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * Setter for the ticket ID
	 * @param ID Number to set as user ID, must be unique in the ticket table
	 */
	public void setId(Integer id) {
		this.id = id;
	}
	
	/**
	 * Getter for the ticket ID
	 * @return ID number of the ticket
	 */
	public Integer getId() {
		return id;
	}

}
