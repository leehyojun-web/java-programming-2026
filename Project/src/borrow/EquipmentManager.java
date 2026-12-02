package borrow;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class EquipmentManager {

    private static final int MAX_EQUIPMENT_COUNT = 100;

    private final Equipment[] equipments;

    private int equipmentCount = 0;

    // 생성자
    public EquipmentManager() {
        this.equipments = new Equipment[MAX_EQUIPMENT_COUNT];
    }

    // 장비 추가
    public void addEquipment(Equipment equipment) {
        if (equipment != null &&
                equipmentCount < MAX_EQUIPMENT_COUNT) {
            equipments[equipmentCount++] = equipment;
        }
    }

    // borrow (대여일수 지정)
    public boolean borrowEquipment(int equipmentId, int days) {
        for (int i = 0; i < equipmentCount; i++) {
            if (equipments[i] != null &&
                    equipments[i].getEquipmentId() == equipmentId) {

                return equipments[i].borrow(days);
            }
        }
        return false;
    }

    // borrow (최대대여가능일수)
    public boolean borrowEquipment(int equipmentId) {
        for (int i = 0; i < equipmentCount; i++) {
            if (equipments[i] != null &&
                    equipments[i].getEquipmentId() == equipmentId) {

                return equipments[i].borrow(
                        equipments[i].getMaxRentalDays());
            }
        }
        return false;
    }

    // return (장비 반납)
    public boolean returnEquipment(int equipmentId) {
        for (int i = 0; i < equipmentCount; i++) {
            if (equipments[i] != null &&
                    equipments[i].getEquipmentId() == equipmentId) {

                return equipments[i].returnEquipment();
            }
        }
        return false;
    }

    // findById (장비 검색)
    public Equipment findById(int id) {
        for (int i = 0; i < equipmentCount; i++) {
            if (equipments[i] != null &&
                    equipments[i].getEquipmentId() == id) {

                return equipments[i];
            }
        }
        return null;
    }

    // 전체 장비 출력
    public void printAll() {
        for (int i = 0; i < equipmentCount; i++) {
            if (equipments[i] != null) {
                equipments[i].printInfo();
            }
        }
    }

    // 파일 저장
    public void saveToFile(String fileName) {
        try (FileWriter writer =
                new FileWriter(fileName, StandardCharsets.UTF_8)) {

            for (int i = 0; i < equipmentCount; i++) {
                if (equipments[i] != null) {
                    String line = equipments[i].toCsvLine();
                    writer.write(line + System.lineSeparator());
                }
            }

        } catch (IOException e) {
            System.out.println("저장 실패: " + e.getMessage());
        }
    }

    // 파일 불러오기
    public void loadFromFile(String fileName) {

        File file = new File(fileName);
        equipmentCount = 0;

        try (Scanner scanner =
                new Scanner(file, StandardCharsets.UTF_8)) {

            while (scanner.hasNextLine()) {

                String line = scanner.nextLine().trim();

                // 빈 줄 건너뛰기
                if (line.isEmpty()) {
                    continue;
                }

                String[] fields = line.split(":", 2);

                if (fields.length != 2) {
                    System.out.println("잘못된 데이터: " + line);
                    continue;
                }

                String type = fields[0];
                Equipment equipment = null;

                if (type.equals("LAPTOP")) {

                    equipment = Laptop.fromCsvLine(fields[1]);

                } else if (type.equals("RASPBERRY_PI")) {

                    equipment = RaspberryPi.fromCsvLine(fields[1]);

                } else {

                    throw new IllegalArgumentException(
                            "알 수 없는 장비 유형입니다: " + type);
                }

                // 장비 추가 메서드 사용
                addEquipment(equipment);
            }

            System.out.println("장비 " + equipmentCount + "개 불러오기 완료");

        } catch (IllegalArgumentException | IOException |
                 IndexOutOfBoundsException e) {

            System.out.println("불러오기 실패: " + e.getMessage());
        }
    }
}