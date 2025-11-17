package BackEnd;
<<<<<<< HEAD
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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

	@Column(name="assignee")
	public String assignee;

	@Column(name="ticket_type")
	@Enumerated(EnumType.STRING)
	private Type type;

	@Column(name="associated_end_user")
	private String endUser;

	@Column(name="category")
=======
import java.util.ArrayList;

public class Ticket {
	
	public String title = "Ticket 1";
	public Integer id = 000001;
	public ArrayList<String> assignees = new ArrayList<String>();
	private Type type;
	private String endUser;
>>>>>>> BE-User
	private String category;
	
	public Ticket() {
		
	}
	
	public void setTitle(String newTitle) {
		title = newTitle;
	}
	
	public String getTitle() {
		return title;
	}
<<<<<<< HEAD

	public void setAssignees(String assignee) {
		this.assignee = assignee;
	}

	public String getAssignee() {
		return assignee;
=======
	
	public void addAssignee(String assignee) {
		assignees.add(assignee);
	}
	
	public void removeAssignee(String assignee) {
		assignees.remove(assignee);
>>>>>>> BE-User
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
