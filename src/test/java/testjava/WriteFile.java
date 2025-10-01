package testjava;

import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {

	public static void main(String[] args) {
		try {
			FileWriter fileWriter=new FileWriter("E:\\javaworkspace\\SeleniumSeasons\\sample.txt");
			fileWriter.write("this is first line i mam writing into file using java and maven");
			fileWriter.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		System.out.println("end of program");
	}
	

}
