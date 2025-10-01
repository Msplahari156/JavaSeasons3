package testjava;

import java.io.File;
import java.io.IOException;

public class NewFileCreation2 {

	public static void main(String[] args) throws IOException {
		
		//not giving the path
		File file=new File("sample.txt");
		try {
		System.out.println(file.createNewFile());
		}
		catch(IOException e) {
			e.printStackTrace();
		}
		
		
		System.out.println("end of program");
	}
}
