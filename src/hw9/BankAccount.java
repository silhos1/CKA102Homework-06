package hw9;

// for Ans2
public class BankAccount {

	int bankAccount = 0;
	int hasMoney = -1;

	synchronized public void transfer(int money) {

		while (bankAccount > 3000) {

			try {
				System.out.println("媽媽看到了餘額在3000以上，暫停匯款");
				wait();
			} catch (InterruptedException ie) {
//				ie.printStackTrace();
				return;
			}

		}
		if (bankAccount < 2000 && hasMoney == 0) {
			System.out.println("媽媽被熊大要求匯款");
		}

		bankAccount += money;
		System.out.println("媽媽存了2000，帳戶共有：" + bankAccount);
		notify();

	}

	synchronized public void withdraw(int money) {

		while (bankAccount < money) {
			try {

				System.out.println("熊大看到帳戶沒錢，暫停提款");
				hasMoney = 0;
				wait();

			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		if (bankAccount > 3000 && hasMoney == 1) {
			System.out.println("熊大已被告知帳戶已經有錢！");
		}

		bankAccount -= money;
		System.out.println("熊大領了1000，帳戶共有：" + bankAccount);

		if (bankAccount <= 2000) {
			System.out.println("熊大看到餘額在2000以下，要求匯款");
			notify();
		}

	}

}
