package account;

public abstract class Account {

    private String owner;
    private int balance;

    public Account(String owner, int balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public void deposit(int money) {
    	this.balance += money;
    }
    public void withdraw(int money) {
    }
package account;

// 입출금계좌
// Account 상속

public class CheckingAccount extends Account {

    // 생성자
    public CheckingAccount(String owner, int balance) {
        super(owner, balance);
    }

    // 입금
    @Override
    public void deposit(int money) {
        if (money > 0) {
            balance += money;
            System.out.println(money + "원 입금되었습니다.");
        } else {
            System.out.println("잘못된 입금 금액입니다.");
        }
    }

    // 출금
    @Override
    public void withdraw(int money) {
        if (money <= 0) {
            System.out.println("잘못된 출금 금액입니다.");
        } else if (money > balance) {
            System.out.println("잔액이 부족합니다.");
        } else {
            balance -= money;
            System.out.println(money + "원 출금되었습니다.");
        }
    }

    // 출력
    @Override
    public void printInfo() {
        System.out.println("=== 입출금계좌 ===");
        super.printInfo();
    }
}
    

    public int getBalance() {
	return balance;
}

public void setBalance(int balance) {
	this.balance = balance;
}

	public void printInfo() {
        System.out.println("예금주: " + owner);
        System.out.println("잔고: " + balance + "원");
    }
}
