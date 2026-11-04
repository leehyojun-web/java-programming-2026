
package todo;

import java.time.LocalDate;

//할일 : 번호, 제목, 마감일, 담당자
public class Todo {

    //속성
    private int number;
    private String title;
    private LocalDate dueDate;
    private String assignee;
    
	public Todo(int number, String title, LocalDate dueDate, String assignee) {
		this.number = number;
		this.title = title;
		this.dueDate = dueDate;
		this.assignee = assignee;
	}

	public int getNumber() {
		return number;
	}

	public void setNumber(int number) {
		this.number = number;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public LocalDate getDueDate() {
		return dueDate;
	}

	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}

	public String getAssignee() {
		return assignee;
	}

	public void setAssignee(String assignee) {
		this.assignee = assignee;
	}
	
	public void print() {
		System.out.println(this.title);
		System.out.println(this.dueDate);
		System.out.println(this.assignee);
		System.out.println(this.number);

}

    
}

