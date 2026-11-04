
package week10;

import week10.PrioityTodo.Priority;

// 우선순위를 가지는 Todo
// 속성 : priority 추가
// Todo를 상속해서

public class PrioityTodo extends Todo {
	enum Priority { LOW, NORMAL, HIGH };
    private Priority priority;

    public PrioityTodo(int todoNo, String title,
            String assignee, Priority priority) {
        super(todoNo, title, assignee);
        this.priority = priority;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("우선순위: " + priority);
    }
}
