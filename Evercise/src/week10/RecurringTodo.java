
package week10;

// 반복되는 할일
// 속성 : 요일, 횟수
// Todo 상속해서
enum Week { SUNDAY, MONDAY, TUESDAY, WENDSDAY, TURSDAY, FRIDAY, SATURDAY };

public class RecurringTodo extends Todo {

    private Week week;
    private int cycle;

    public RecurringTodo(int todoNo, String title,
                         String assignee, Week week, int cycle) {
        super(todoNo, title, assignee);
        this.week = week;
        this.cycle = cycle;
    }

    public Week getWeek() {
        return week;
    }

    public void setWeek(Week week) {
        this.week = week;
    }

    public int getCycle() {
        return cycle;
    }

    public void setCycle(int cycle) {
        this.cycle = cycle;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("요일: " + week);
        System.out.println("반복 횟수: " + cycle);
    }
}
