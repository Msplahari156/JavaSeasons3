package testjava;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class PropertiesBrowserLaunch {

	public static void main(String[] args) throws InterruptedException, IOException {
		FileInputStream fis= new FileInputStream("Properties\\config.properties");
		Properties pr=new Properties();
		pr.load(fis);
		
		
		//WebDriver driver=new ChromeDriver();
	//	WebDriver driver=new FirefoxDriver();
		
		WebDriver driver;
		 String browser=pr.getProperty("browser");
			
			switch(browser.toLowerCase()) {
				case "chrome":
				  driver =new ChromeDriver();
				  driver.get(pr.getProperty("url"));
					 driver.manage().window().maximize();
					 Thread.sleep(3000);
					 driver.quit();
					break;
				case "firefox":
					driver =new FirefoxDriver();
					driver.get(pr.getProperty("url"));
					 driver.manage().window().maximize();
					Thread.sleep(3000);
					driver.quit();
					break;
				case "edge":
					driver= new EdgeDriver();
					driver.get(pr.getProperty("url"));
					 driver.manage().window().maximize();
					Thread.sleep(3000);
					driver.quit();
					break;
				default: System.out.println("Enter correct browser value");		
			}
			
		
		
	}
	


}
