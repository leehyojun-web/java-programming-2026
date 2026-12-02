package borrow;

public class Laptop extends Equipment {

    private int screenSize;
    private int weight;

    public Laptop(int equipmentId, String equipmentName,
                  int maxRentalDays, int screenSize, int weight) {

        super(equipmentId, equipmentName, maxRentalDays);

        this.screenSize = screenSize;
        this.weight = weight;
    }

    public Laptop(int equipmentId, String equipmentName,
                  int maxRentalDays, boolean borrowed,
                  int rentalDays, int screenSize, int weight) {

        super(equipmentId, equipmentName, maxRentalDays);

        this.screenSize = screenSize;
        this.weight = weight;

        if (borrowed) {
            borrow(rentalDays);
        }
    }

    @Override
    public void printInfo() {

        String status = isBorrowed()
                ? "대여중 (대여일: " + getRentalDays() + "일)"
                : "대여가능";

        System.out.println("장비번호: " + getEquipmentId()
                + ", 장비명: " + getEquipmentName()
                + ", 최대대여가능일수: " + getMaxRentalDays() + "일"
                + ", 상태: " + status
                + ", 화면크기: " + screenSize + "인치"
                + ", 무게: " + weight + "g");
    }

    @Override
    public String toCsvLine() {

        return "LAPTOP:" + getEquipmentId() + ","
                + getEquipmentName() + ","
                + getMaxRentalDays() + ","
                + isBorrowed() + ","
                + getRentalDays() + ","
                + screenSize + ","
                + weight;
    }

    public int getScreenSize() {
        return screenSize;
    }

    public int getWeight() {
        return weight;
    }

    public static Laptop fromCsvLine(String line) {

        line = line.replaceFirst("^LAPTOP:", "");

        String[] fields = line.split(",");

        return new Laptop(
                Integer.parseInt(fields[0]),
                fields[1],
                Integer.parseInt(fields[2]),
                Boolean.parseBoolean(fields[3]),
                Integer.parseInt(fields[4]),
                Integer.parseInt(fields[5]),
                Integer.parseInt(fields[6])
        );
    }
}