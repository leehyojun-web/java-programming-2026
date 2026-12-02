import java.util.Scanner;

import borrow.Equipment;
import borrow.EquipmentManager;
import borrow.Laptop;
import borrow.RaspberryPi;

void main() {

    String fileName = "equipment.csv";
    EquipmentManager manager = new EquipmentManager();
    manager.loadFromFile(fileName);

    try (Scanner scanner = new Scanner(System.in)) {

        while (true) {

            printMenu();

            int menu = scanner.nextInt();
            scanner.nextLine();

            switch (menu) {

                case 1:
                    manager.printAll();
                    break;

                case 2:
                    System.out.println("[장비 등록]");
                    System.out.println("CSV 형식으로 입력하세요.");
                    System.out.print("입력: ");

                    String line = scanner.nextLine();
                    String[] fields = line.split(":");
                    String type = fields[0];
                    Equipment equipment;

                    if (type.equals("LAPTOP")) {
                        equipment = Laptop.fromCsvLine(fields[1]);

                    } else if (type.equals("RASPBERRY_PI")) {
                        equipment = RaspberryPi.fromCsvLine(fields[1]);

                    } else {
                        throw new IllegalArgumentException(
                                "알 수 없는 장비 유형입니다: " + type);
                    }

                    manager.addEquipment(equipment);
                    System.out.println("장비 등록 완료");
                    break;

                case 3:
                    System.out.println("[장비 대여]");
                    System.out.print("장비번호: ");
                    int borrowId = scanner.nextInt();

                    System.out.print("대여일수: ");
                    int days = scanner.nextInt();
                    scanner.nextLine();

                    if (manager.borrowEquipment(borrowId, days)) {
                        System.out.println("대여 완료");
                    } else {
                        System.out.println("대여 실패");
                    }
                    break;

                case 4:
                    System.out.println("[장비 반납]");
                    System.out.print("장비번호: ");
                    int returnId = scanner.nextInt();
                    scanner.nextLine();

                    if (manager.returnEquipment(returnId)) {
                        System.out.println("반납 완료");
                    } else {
                        System.out.println("반납 실패");
                    }
                    break;

                case 5:
                    System.out.println("[장비 검색]");
                    System.out.print("장비번호: ");
                    int searchId = scanner.nextInt();
                    scanner.nextLine();

                    Equipment result = manager.findById(searchId);

                    if (result != null) {
                        result.printInfo();
                    } else {
                        System.out.println("장비를 찾을 수 없습니다.");
                    }
                    break;

                case 6:
                    manager.saveToFile(fileName);
                    System.out.println("저장 완료");
                    break;

                case 0:
                    manager.saveToFile(fileName);
                    System.out.println("프로그램을 종료합니다.");
                    return;

                default:
                    System.out.println("잘못된 메뉴입니다.");
                    break;
            }
        }
    }
}

void printMenu() {
    System.out.println();
    System.out.println("==================================");
    System.out.println("      장비 대여 관리 프로그램");
    System.out.println("==================================");
    System.out.println("  1. 전체 장비 조회");
    System.out.println("  2. 장비 등록");
    System.out.println("  3. 장비 대여");
    System.out.println("  4. 장비 반납");
    System.out.println("  5. 장비 검색");
    System.out.println("  6. 파일 저장");
    System.out.println("  0. 프로그램 종료");
    System.out.println("==================================");
    System.out.print("메뉴 선택: ");
}