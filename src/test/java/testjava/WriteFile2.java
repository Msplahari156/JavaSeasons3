package testjava;

import java.io.FileWriter;
import java.io.IOException;

public class WriteFile2 {

	public static void main(String[] args) {
		
		//append to the file
		try {
			FileWriter fileWriter=new FileWriter("E:\\javaworkspace\\SeleniumSeasons\\sample.txt",true);
			//true means appends the below to the above file
			fileWriter.write("\nthis is first line i mam writing into file using java and maven");
			fileWriter.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		System.out.println("end of program");
	}
	

}
