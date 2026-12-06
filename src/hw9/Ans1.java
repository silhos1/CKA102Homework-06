package hw9;

public class Ans1 {

	public static void main(String[] args) {

		Eat athlete1 = new Eat("饅頭人");
		Eat athlete2 = new Eat("詹姆士");
		
		System.out.println("-----大胃王快食比賽開始！-----");
		
		athlete1.start();
		athlete2.start();
		
		Eat.ready = true;
		
		try {
			
			athlete1.join();
			athlete2.join();
			
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println("-----大胃王快食比賽結束！-----");
		
	}

}
