
package person;

// Person 상속
public class Student extends Person {

    // 속성
    private String studentId;

    // 생성자
    public Student(String name, int age, String studentId) {
        super(name, age);
        this.studentId = studentId;
    }

    // Getter & Setter
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    // 출력 메서드 오버라이딩
    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("학번: " + studentId);
    }

    // 학생 전용 메서드
    public void study() {
        System.out.println("공부 중입니다.");
    }

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + "]";
	}
}
