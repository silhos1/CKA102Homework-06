package hw9;

// for Ans1
public class Eat extends Thread {

	private int count;
	private String name;
	public static boolean ready = false;

	public Eat() {
	}

	public Eat(String name) {
		this.name = name;
	}

	public void run() {
		while (!ready) {
		}

		while (true) {

			count++;
			System.out.println(name + "吃第" + count + "碗飯");

			try {

				int waitTime = (int) (Math.random() * 2501) + 500;
				Thread.sleep(waitTime);

			} catch (InterruptedException e) {
				e.printStackTrace();
			}

			if (count >= 10) {
				System.out.println(name + "吃完了！");
				break;
			}

		}
	}

}
