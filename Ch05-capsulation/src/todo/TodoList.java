package todo;

public class TodoList {
	static int TODO_SIZE = 10;
	
	private Todo[] todos;
	private int todoCount = 0;
	private final int todoSize;
	
	public TodoList(){
		this.todos = new Todo[TODO_SIZE];
		this.todoSize = TODO_SIZE;
	}
	
	public TodoList(int todoSize) {
		this.todos = new Todo[todoSize];
		this.todoSize = todoSize;
	}
	// 할일 추가
	void addTodo(Todo todo) {
		
		this.todos[this.todoCount++] = todo;
	}
	
	// 할일들 보기
	void printAll() {
//		for (Todo todo : todos) {
//		todo.print();
//	}
		for (int i = 0; i< todoCount; i++) {
			todos[i].print();
		}
	}
}
