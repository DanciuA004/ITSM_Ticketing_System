package BackEnd;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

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

	@Column(name = "contact_email")
	private String email;

	public Ticket() {

	}

	public void setTitle(String newTitle) {
		title = newTitle;
	}

	public String getTitle() {
		return title;
	}

	public void setAssignees(Set<User> assignees) {
		this.assignees = assignees;
	}

	public Set<User> getAssignees() {
		return assignees;
	}

	public void addAssignee(User assignee) {
		assignees.add(assignee);
	}

	public void removeAssignee(User assignee) {
		assignees.remove(assignee);
	}

	public void setType(Type type) {
		this.type = type;
	}

	public Type getType() {
		return this.type;
	}

	public void setEndUser(String user) {
		this.endUser = user;
	}

	public String getEndUser() {
		return endUser;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getCategory() {
		return this.category;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getDescription() {
		return description;
	}

	public void setPriority(String priority) {
		this.priority = priority;

	}

	public String getPriority() {
		return priority;
	}

	public void setEmail(String email) {
		this.email = email;

	}

	public String getEmail() {
		return email;
	}

	public void setId(Integer id) {
		this.id = id;
	}
	
	public Integer getId() {
		return id;
	}

}
