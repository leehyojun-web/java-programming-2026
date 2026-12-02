package borrow;

public class RaspberryPi extends Equipment {

	   private int memorySize;
	   private String model;

	    public RaspberryPi(int equipmentNo, String name, int maxRentalDays,
	                       int memorySize, String model) {
	        super(equipmentNo, name, maxRentalDays);
	        this.memorySize = memorySize;
	        this.model = model;
	    }

	    public int getMemorySize() {
	        return memorySize;
	    }

	    public String getModel() {
	        return model;
	    }

	    @Override
	    public void printInfo() {
	        System.out.println("장비번호: " + getEquipmentId());
	        System.out.println("장비명: " + getName());
	        System.out.println("최대대여가능일수: " + getMaxRentalDays());
	        System.out.println("대여중여부: " + isRented());
	        System.out.println("대여일: " + getRentalDays());
	        System.out.println("메모리크기: " + getMemorySize());
	        System.out.println("모델: " + getModel());
	    }

	    @Override
	    public String toCsvLine() {
	        return "RASPBERRY_PI:" + getEquipmentId() + ","
	                + getEquipmentName() + ","
	                + getMaxRentalDays() + ","
	                + isBorrowed() + ","
	                + getRentalDays() + ","
	                + memorySize + ","
	                + model;
	    }

		private String isRented() {
			return null;
		}

		private String getName() {
			return null;
		}

		public static Equipment fromCsvLine(String string) {
			return null;
		}
	}

