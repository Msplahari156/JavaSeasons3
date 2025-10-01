package testjava;

import java.io.BufferedReader;

import java.io.FileReader;
import java.io.IOException;

public class ReadFile2 {

	public static void main(String[] args) throws IOException {
		
		
			FileReader reader=new FileReader("E:\\\\javaworkspace\\\\SeleniumSeasons\\\\sample.txt");
			BufferedReader bufferReader=new BufferedReader(reader);
			//we are passing the filereader obj to bufferreader
			String line;
			while((line=bufferReader.readLine())!=null)
			{
				System.out.println(line);
				
			}
			
			reader.close();
			bufferReader.close();
		System.out.println("end of the program");
	
	

	}

}
