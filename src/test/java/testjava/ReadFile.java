package testjava;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ReadFile {

	public static void main(String[] args) throws IOException {
		
		
			FileReader reader=new FileReader("E:\\\\javaworkspace\\\\SeleniumSeasons\\\\sample.txt");
			while(reader.read()!=-1)
			{
				System.out.println(reader.read());
				
			}
			reader.close();
		
		//the above gives ascii code of each char
	

	}

}
