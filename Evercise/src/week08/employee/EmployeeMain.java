
package week08.employee;

import java.time.LocalDate;
import java.util.Scanner;

public class EmployeeMain {

    public static void main(String[] args) {

        // 개별 객체 생성 (배열 입력과 중복되므로 주석 처리)
        Employee employee1 = new Employee(
            1001, "김민수", "개발부",
            LocalDate.parse("2024-04-04"),
            "소프트웨어 개발", 3500000
        );
        employee1.print();

        Employee employee2 = new Employee(1005, "박지훈");
        employee2.print();

        Employee employee3 = new Employee();
        employee3.print();


        // 객체 배열
        Employee[] employees = new Employee[4];

        Scanner scanner = new Scanner(System.in);

        // 직원 3명 입력
        for (int i = 0; i < 3; i++) {

            System.out.println("employeeNo:");
            int employeeNo = scanner.nextInt();
            scanner.nextLine();

            System.out.println("name:");
            String name = scanner.nextLine();

            System.out.println("department:");
            String department = scanner.nextLine();

            System.out.println("hireDate(yyyy-MM-dd):");
            String date = scanner.nextLine();
            LocalDate hireDate = LocalDate.parse(date);

            System.out.println("job:");
            String job = scanner.nextLine();

            System.out.println("salary:");
            int salary = scanner.nextInt();
            scanner.nextLine();

            // 입력 저장
            employees[i] = new Employee(
                employeeNo, name, department,
                hireDate, job, salary
            );
        }

        // 임의 저장
        employees[3] = new Employee(1005, "박지훈");


        // 전체 사원 정보 출력 (for-each)
        for (Employee employee : employees) {
            employee.print();
        }


        // 부서명이 미정인 사원 정보 출력 1 (일반 for문)
        // 아래 for-each문과 기능이 중복되어 주석 처리
        for (int i = 0; i < employees.length; i++) {
            if ("미정".equals(employees[i].department)) {
                employees[i].print();
            }
        }


        // 부서명이 미정인 사원 정보 출력 2 (for-each)
        System.out.println("부서명이 미정인 사원:");

        for (Employee employee : employees) {
            if ("미정".equals(employee.department)) {
                employee.print();
            }
        }

        scanner.close();
    }
}
