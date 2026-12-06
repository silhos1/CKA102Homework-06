package hw9;

// for Ans2
public class Student extends Thread {

	BankAccount account;
	boolean isOver = false;

	public Student() {
	}

	public Student(BankAccount account) {
		this.account = account;
	}

	@Override
	public void run() {
		
//		int count = 0;
		for (int i = 0; i < 10; i++) {
//			count++;
			account.withdraw(1000);
//			System.out.println(count);	
		}
		isOver = true;

	}
}
