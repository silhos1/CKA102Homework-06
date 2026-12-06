package hw9;

public class Ans2 {

	public static void main(String[] args) {

		BankAccount account = new BankAccount();
		Mother mom = new Mother(account);
		Student student = new Student(account);

		mom.start();
		student.start();

		while (true) {

			if (student.isOver == true && mom.isAlive()) {
				mom.interrupt();
			}
			
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}

			if (student.isOver == true && !(mom.isAlive())) {
				break;
			}

		}

	}

}
