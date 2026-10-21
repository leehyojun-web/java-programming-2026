
package todo;

import java.time.LocalDate;
import java.util.Scanner;

public class TodoMain {

    public static void main(String[] args) {
    	TodoList todoList = new TodoList();
    	todoList.addTodo(new Todo(1, "시험준비", LocalDate.now(), "me"));
    	todoList.addTodo(new Todo(2, "다음주 시험준비", LocalDate.parse("2026-10-28"), "me"));
    	todoList.printAll();
    	
    }
}