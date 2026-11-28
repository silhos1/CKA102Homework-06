package hw7;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Ans5 {

	public static void main(String[] args) {

		File file1 = new File("C:\\data\\Object.ser");
		
		try {
			
			FileInputStream fis = new FileInputStream(file1);
			ObjectInputStream ois = new ObjectInputStream(fis);
			try {
				
				while (true) 
					((Animal) ois.readObject()).speak();
				
			}catch (Exception e) {
//				e.printStackTrace();
				System.out.println();
			}
			
			ois.close();
			fis.close();
			
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
