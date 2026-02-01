package fileHandling;
import java.io.File;

public class GetFileInformation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File myobj = new File("D:\\\\Text Files in Java\\\\Tanya1.txt");
		if (myobj.exists()) {
			System.out.println("File name:" + myobj.getName());
			System.out.println("Absolute path:" + myobj.getAbsolutePath());
			System.out.println("writeable:" + myobj.canWrite());
			System.out.println("Readable:" + myobj.canRead());
			System.out.println("File size in bytes:" + myobj.length());
		}else {
			System.out.println("the file does not exist");
		}

	}

}
