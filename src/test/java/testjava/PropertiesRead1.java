package testjava;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesRead1 {

	public static void main(String[] args) throws IOException {
		
		//assignment11
		
		//new FileInputStream("E:\\javaworkspace\\JavaSeasons3\\Properties\\config.properties");
		//within project so give from folderand file name
	FileInputStream fis =new FileInputStream("Properties\\config.properties");
	Properties pr=	new Properties();
	pr.load(fis);//this loads the fis file to properties file
	
	System.out.println(pr.getProperty("browser"));
	pr.setProperty("101","priya"); //to write property both strings
	
	FileOutputStream fos=new FileOutputStream("Properties\\config.properties");
	pr.store(fos, null); //saves permanantly and appends
	
	
	
	
	
	}

}
