package fileHandling;
import java.io.File;

public class DeleteFiles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File myobj = new File("\"D:\\Text Files in Java\\abc.txt\"");
		if (myobj.delete()) {
			System.out.println("Deleted the file:" + myobj.getName());
		}else {
			System.out.println("File is already deleted");
		}
			

	}

}
