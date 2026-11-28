package hw7;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Ans1 {

	public static void main(String[] args) {

		try {

			File file1 = new File("./src/hw7/Sample.txt");
			FileReader fr = new FileReader(file1);
			BufferedReader br = new BufferedReader(new FileReader(file1));

			System.out.print("Sample.txt檔案共有");
			System.out.print(file1.length() + "個位元組，");

			int count = 0;
			while ((fr.read()) != -1) {
				count++;
			}
			System.out.print(count + "個字元，");

			count = 0;
			while ((br.readLine()) != null) {
				count++;
			}
			System.out.print(count + "列資料");

			br.close();
			fr.close();

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
