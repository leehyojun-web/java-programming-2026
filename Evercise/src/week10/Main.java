
package week10;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

    	// 업캐스팅
    	Todo todo = new ScheduledTodo(1, "프로젝트 준비",
    	        "me", LocalDate.now());

    	todo.printInfo();

    	TodoList todoList = new TodoList(5);

    	todoList.addTodo(todo);

    	Todo priorityTodo = new PrioityTodo(2, "시험 공부",
    	        "me", PrioityTodo.Priority.HIGH);

    	todoList.addTodo(priorityTodo);

        Todo recurringTodo = new RecurringTodo(3, "운동하기",
                "me", Week.MONDAY, 3);

        todoList.addTodo(recurringTodo);

        Todo normalTodo = new Todo(4, "방 청소", "me");

        todoList.addTodo(normalTodo);

        // 모든 할일 출력
        System.out.println("===== 할일 목록 =====");
        todoList.printAll();
        
    }
}
