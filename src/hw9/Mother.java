package hw9;

// for Ans2
public class Mother extends Thread {

	BankAccount account;
	boolean isOver = false;

	public Mother() {
	}

	public Mother(BankAccount account) {
		this.account = account;		
	}

	@Override
	public void run() {
		
//		int count = 0;
		for (int i = 0; i < 10; i++) {
//			count++;
			account.transfer(2000);
//			System.out.println(count);
			
		}
		isOver = true;

	}
}
