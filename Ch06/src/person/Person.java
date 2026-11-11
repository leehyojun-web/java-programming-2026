
package person;

public class Person extends Object {

    // 속성
    private String name;
    private int age;

    // 생성자
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getter & Setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // 출력 메서드
    public void printInfo() {
        System.out.println("이름: " + name);
        System.out.println("나이: " + age);
        
        
    }

	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + "]";
	}
}


// protected string fieldsTostring()