package week08.employee;

import java.time.LocalDate;

public class Employee {
	
	// 1. 속성들(필드)
	int employeeNo;
	String name;
	String department;
	LocalDate hireDate;
	String job;
	int salary;
	
	
	// 2. 생성자들
	// 생성자 오버로딩
	// 생성자 (1)
	// new Employee(1001, "김민수", "개발부", LocalDate.parse("2024-04-04", "소프트웨어 개발", 3500000);
	Employee(int employeeNo, String name, String department, LocalDate hireDate, String job, int salary){
		this.employeeNo = employeeNo;
		this.department = department;
		this.name = name;
		this.hireDate = hireDate;
		this.job = job;
		this.salary = salary;
	}
	
	// 생성자 (2)
	// new Employee(1005, "박지훈);
	Employee(int employeeNo, String name) {
		this.employeeNo = employeeNo;
		this.name = name;
		this.department = "미정";
		this.hireDate = LocalDate.now();
		this.job = "미정";
		this.salary = 0;
		
	}
	
	// 생성자 (3) - 기본 생성자
	Employee(){
			
	}
		
	
	
	// 3. 메서드들
	void print() {
		System.out.println("employeeNo:" + this.employeeNo);
		System.out.println("name:" + this.name);
		System.out.println("department:" + this.department);
		System.out.println("hireDate:" + this.hireDate);
		System.out.println("job:" + this.job);
		System.out.println("salary:" + this.salary);

		
	}
	
}
