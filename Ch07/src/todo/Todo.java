package todo;

//todo 클래스
// 속성 : 번호, 제목, 담당자

public abstract class Todo {

    // 속성
    private int todoNo;
    private String title;
    private String assignee;

    // 생성자
    public Todo(int todoNo, String title, String assignee) {
        this.todoNo = todoNo;
        this.title = title;
        this.assignee = assignee;
    }

    // Getter & Setter
    public int getTodoNo() {
        return todoNo;
    }

    public void setTodoNo(int todoNo) {
        this.todoNo = todoNo;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAssignee() {
        return assignee;
    }

    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }

    	public void abstracPrint() {
    		
    	}
    // 출력 메서드
    public void printInfo() {
        System.out.println("번호: " + todoNo);
        System.out.println("제목: " + title);
        System.out.println("담당자: " + assignee);
    }
}
