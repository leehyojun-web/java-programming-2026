package borrow;

public abstract class Equipment {
   private int equipmentId;
   private String equipmentName;
   private int maxRentalDays;
   private boolean borrowed;
   private int rentalDays;
   public Equipment(int equipmentId, String equipmentName, int maxRentalDays) {
       this.equipmentId = equipmentId;
       this.equipmentName = equipmentName;
       this.maxRentalDays = maxRentalDays;
       this.borrowed = false;
       this.rentalDays = 0;
   }
   public boolean borrow(int days) {
       if (borrowed || days > maxRentalDays) {
           return false;
       }
       borrowed = true;
       rentalDays = days;
       return true;
   }
   public boolean returnEquipment() {
       if (!borrowed) {
           return false;
       }
       borrowed = false;
       rentalDays = 0;
       return true;
   }
   public abstract void printInfo();
   
   public abstract String toCsvLine();
   public int getEquipmentId() {
       return equipmentId;
   }
   public String getEquipmentName() {
       return equipmentName;
   }
   public int getMaxRentalDays() {
       return maxRentalDays;
   }
   public boolean isBorrowed() {
       return borrowed;
   }
   public int getRentalDays() {
       return rentalDays;
   }
   
   
}
