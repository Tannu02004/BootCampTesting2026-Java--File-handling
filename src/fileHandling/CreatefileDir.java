package fileHandling;

import java.io.File;
import java.io.IOException;

public class CreatefileDir {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			File myobj = new File("D:\\Text Files in Java");
			if (myobj.createNewFile()) {
				System.out.println("File created:" + myobj.getName());
				System.out.println("Absolute Path:" + myobj.getAbsolutePath());
			} else {
				System.out.println("file already exists");
			}
			
		}catch (IOException e) {
			System.out.println("An error occurred");
			e.printStackTrace();
		}

	}

}
