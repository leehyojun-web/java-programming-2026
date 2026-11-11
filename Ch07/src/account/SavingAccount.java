package account;

public class SavingAccount extends Account {

    public SavingAccount(String owner, int balance) {
        super(owner, balance);
    }

    @Override
    public void deposit(int money) {
    	System.out.println("적금은 출금이 안됩니다. 만기까지 기다리세요");
    }
}
