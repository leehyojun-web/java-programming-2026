package account;

public abstract class CheckingAccount extends Account {

    public CheckingAccount(String owner, int balance) {
        super(owner, balance);
    }

    @Override
    public void deposit(int money) {
    	int balance = getBalance();
    	balance -= money;
    	setBalance(balance);
    	if (balance < money) {
    		//오류처리
    		
    	} else {
    		setBalance(balance - money);
    	}
    }
}