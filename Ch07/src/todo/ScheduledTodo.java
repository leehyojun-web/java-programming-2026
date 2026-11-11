package todo;

import java.time.LocalDate;

// 속성 : 마감일 추가
// Todo를 상속

public class ScheduledTodo extends Todo {

    // 속성
    private LocalDate dueDate;

    // 생성자
    public ScheduledTodo(int todoNo, String title,
                         String assignee, LocalDate dueDate) {
        super(todoNo, title, assignee);
        this.dueDate = dueDate;
    }

    // Getter & Setter
    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

	public void abstracPrint() {
		System.out.println("나는 이효준");
	}
    // 출력 메서드
    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("마감일: " + dueDate);
    }
}
