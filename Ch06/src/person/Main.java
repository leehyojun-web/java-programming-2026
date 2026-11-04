
package person;

public class Main {

    public static void main(String[] args) {

        // 객체 생성
        Person person1 = new Person("김철수", 25);
        Student student1 = new Student("홍길동", 20, "20231026");

        // 1. 업캐스팅 (자동 형변환)
        Person person2 = student1;

        System.out.println("=== 업캐스팅 ===");
        person2.printInfo();

        // 2. 다운캐스팅 (강제 형변환)
        Student student2 = (Student) person2;

        System.out.println("=== 다운캐스팅 ===");
        student2.printInfo();
        student2.study();

        // 3. instanceof를 이용한 다운캐스팅
        if (person2 instanceof Student) {
            Student student3 = (Student) person2;
            System.out.println("=== instanceof ===");
            student3.printInfo();
        }

        // 4. 기본 자료형 강제 형변환
        double num = 95.7;
        int score = (int) num;

        System.out.println("=== 강제 형변환 ===");
        System.out.println("변환 전: " + num);
        System.out.println("변환 후: " + score);

        // 5. 일반 Person 객체 출력
        System.out.println("=== 일반 Person ===");
        person1.printInfo();
    }
}
