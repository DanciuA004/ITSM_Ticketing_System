package BackEnd;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="tickets", schema="tickets")
public class Ticket {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	public Integer id;

	@Column(name="title")
	public String title;

	@ElementCollection(targetClass = String.class, fetch = FetchType.EAGER)
	@Column(name="assignee")
	public ArrayList<String> assignees = new ArrayList<String>();

	@Column(name="ticket_type")
	@Enumerated(EnumType.STRING)
	private Type type;

	@Column(name="associated_end_user")
	private String endUser;

	@Column(name="category")
	private String category;
	
	public Ticket() {
		
	}
	
	public void setTitle(String newTitle) {
		title = newTitle;
	}
	
	public String getTitle() {
		return title;
	}

	public void setAssignees(ArrayList<String> assignees) {
		this.assignees = assignees;
	}

	public ArrayList<String> getAssignees() {
		return assignees;
	}
	
	public void addAssignee(String assignee) {
		assignees.add(assignee);
	}
	
	public void removeAssignee(String assignee) {
		assignees.remove(assignee);
	}

	public void setType(Type type) {
		this.type = type;
	}

	public Type getType() {
		return this.type;
	}

	public void setEndUser(String user){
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
}
