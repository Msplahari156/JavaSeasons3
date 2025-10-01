package testjava;

import java.io.File;
import java.io.IOException;

public class NewFileCreation {

	public static void main(String[] args) throws IOException {
		File file=new File("E:\\javaworkspace\\SeleniumSeasons\\sample.txt");
		try {
		System.out.println(file.createNewFile());
		}
		catch(IOException e) {
			e.printStackTrace();
		}
		
		
		System.out.println("end of program");
	}
}
