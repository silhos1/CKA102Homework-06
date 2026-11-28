package hw7;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Ans3 {

	public static void copyFile(File f1, File f2) {

		try {

			FileInputStream fis = new FileInputStream(f1);
			BufferedInputStream bis = new BufferedInputStream(fis);

			FileOutputStream fos = new FileOutputStream(f2);
			BufferedOutputStream bos = new BufferedOutputStream(fos);

			byte[] buf = new byte[4096];
			int len;
			while ((len = bis.read(buf)) != -1) {
				bos.write(buf, 0, len);
			}
			bos.flush();
			
			System.out.println("Successful!");

			bos.close();
			fos.close();
			bis.close();
			fis.close();

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	// main
	public static void main(String[] args) {

		File fileInput = new File("./src/hw7/test.jpg");
		File fileOutput = new File("./src/hw7/test2.jpg");

		copyFile(fileInput, fileOutput);


	}

}
