package BackEnd;
import java.util.ArrayList;

public class Ticket {
	
	public String title = "Ticket 1";
	public Integer id = 000001;
	public ArrayList<String> assignees = new ArrayList<String>();
	private Type type;
	private String endUser;
	private String category;
	
	public Ticket() {
		
	}
	
	public void setTitle(String newTitle) {
		title = newTitle;
	}
	
	public String getTitle() {
		return title;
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
