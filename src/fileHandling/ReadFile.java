package fileHandling;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class ReadFile {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			File myobj = new File("D:\\\\Text Files in Java\\\\Tanya1.txt");
			Scanner myReader = new Scanner(myobj);
			while (myReader.hasNextLine()) {
				String data = myReader.nextLine();
				System.out.println(data);
			}
			myReader.close();
			
		}catch (FileNotFoundException e) {
			System.out.println("and error occurred - File not Found");
			e.printStackTrace();
		}

	}

}
