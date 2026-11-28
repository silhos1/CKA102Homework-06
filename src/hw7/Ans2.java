package hw7;

import java.io.FileWriter;
import java.io.IOException;

public class Ans2 {

	public static void main(String[] args) {

		try {

			FileWriter fw = new FileWriter("./src/hw7/Data.txt", true);

			for (int i = 0; i < 10; i++) {

				int i1 = (int) (Math.random() * 1000 + 1);
				String str = i1 + "\n";

				fw.write(str, 0, str.length());

			}

			fw.close();
			
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
