package hw7;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Ans4 {

	public static void main(String[] args) {

		File dir = new File("C:\\\\data\\\\");
		File file1 = new File(dir, "Object.ser");
		if (!dir.exists())
			dir.mkdir();

		Animal[] pets = new Animal[4];
		pets[0] = new Dog("Doggo");
		pets[1] = new Cat("Catto");
		pets[2] = new Dog("Doggy");
		pets[3] = new Cat("Catty");
		

		try {

			FileOutputStream fos = new FileOutputStream(file1);
			ObjectOutputStream oos = new ObjectOutputStream(fos);

			for (int i = 0; i < pets.length; i++)
				oos.writeObject(pets[i]);
			System.out.println("Success");
			
			oos.close();
			fos.close();

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
