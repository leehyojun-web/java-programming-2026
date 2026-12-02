import borrow.Equipment;
import borrow.EquipmentManager;
import borrow.Laptop;
import borrow.RaspberryPi;

void main() {
	Equipment[] equipments = {
			new Laptop(101, "학습용 노트북 A", 7, 17, 1500),
			new RaspberryPi(201, "라즈베리파이", 3,24,"5")
	};
	
	EquipmentManager manager = new EquipmentManager();
	for (Equipment equipment : equipments) {
		manager.addEquipment(equipment);
	}
	
	manager.printAll();
	
	manager.borrowEquipment(101,5);
	manager.printAll();
	manager.borrowEquipment(201,1);
	manager.printAll();
	
	manager.borrowEquipment(201,3);
	manager.printAll();
	manager.borrowEquipment(201,1);
	manager.printAll();
	manager.returnEquipment(101);
	manager.printAll();
	manager.returnEquipment(101);
	manager.printAll();
	
//	manager.saveToFile("equipment.csv");
	manager.loadFromFile("equipment.csv");
	
}