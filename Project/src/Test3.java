import borrow.Equipment;
import borrow.Laptop;
import borrow.RaspberryPi;

void main() {
    String line = "LAPTOP:101,학습용 노트북 A,7,true,5,16,1500";
    String[] fields = line.split(":");
    String type = fields[0];

    Equipment equipment = null;

    if (type.equals("LAPTOP")) {
        equipment = Laptop.fromCsvLine(fields[1]);
    } else if (type.equals("RASPBERRY_PI")) {
        equipment = RaspberryPi.fromCsvLine(fields[1]);
    } else {
        throw new IllegalArgumentException("알 수 없는 장비 유형입니다: " + type);
    }

    equipment.printInfo();
}