package fileHandling;
import java.io.FileWriter;
import java.io.IOException;


public class writeToFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			FileWriter myWriter =  new FileWriter("D:\\Text Files in Java\\Tanya1.txt");
			myWriter.write("WElcome to coforge...! Parties or not happy...! why?\n");
			myWriter.write("WE will start selenium next\n");
			myWriter.write("tomorrow is saturday");
			myWriter.close();
			System.out.println("successfully wrote to the file");
			
			
		} catch (IOException e)
		{
			System.out.println("An error occured");
			e.printStackTrace();

			
		}

	}

}
