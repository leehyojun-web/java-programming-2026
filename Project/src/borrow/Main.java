package borrow;

public class Main {

	public static void main(String[] args) {
		Equipment equipment = new Laptop(301, "맥북", 1, 24, 1000);
		equipment.printInfo();
		
		System.out.println("첫 대여:" + equipment.borrow(1));
		equipment.printInfo();
		System.out.println("중복 대여:" + equipment.borrow(1));
		System.out.println("첫 반납:" + equipment.returnEquipment());
		System.out.println("중복 반납:" + equipment.returnEquipment());
		equipment.printInfo();
	}

}
