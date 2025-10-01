package testjava;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PropertiesBrowserLaunch {

	public static void main(String[] args) throws FileNotFoundException, InterruptedException {
		FileInputStream fis= new FileInputStream("Properties\\config.properties");
		Properties pr=new Properties();
		WebDriver driver=new ChromeDriver();
		String url=pr.getProperty("url");
		 driver.get(url);
		 driver.manage().window().maximize();
		
		
		
		Thread.sleep(3000);
		driver.quit();
		
	}
	


}
