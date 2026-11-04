
package week10;

public class TodoList {

    static int TODO_SIZE = 10;

    private Todo[] todos;
    private int todoCount = 0;
    private final int todoSize;

    // 기본 생성자
    public TodoList() {
        this.todos = new Todo[TODO_SIZE];
        this.todoSize = TODO_SIZE;
    }

    // 생성자
    public TodoList(int todoSize) {
        this.todos = new Todo[todoSize];
        this.todoSize = todoSize;
    }

    // 할일 추가
    void addTodo(Todo todo) {
        if (this.todoCount < this.todoSize) {
            this.todos[this.todoCount++] = todo;
        } else {
            System.out.println("할일 목록이 가득 찼습니다.");
        }
    }

    // 할일들 보기
    void printAll() {
        for (int i = 0; i < todoCount; i++) {
            todos[i].printInfo();
        }
    }
}
