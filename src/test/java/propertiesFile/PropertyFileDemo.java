package propertiesFile;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PropertyFileDemo {

	public static void main(String[] args) throws IOException {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		Properties propert = new Properties();
		String path = "C:\\Users\\Omkar\\eclipse-workspace\\Selenium_practice\\src\\test\\java\\propertiesFile\\config.properties";
		FileInputStream fis = new FileInputStream(path);
		propert.load(fis);
		
		ReadPropertiesFile configFile = new ReadPropertiesFile();
		
		//Open URL
	//	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.get(configFile.getURL());
		
		//Username
	//	driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(configFile.getUsername());
		
	//	driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(configFile.getPassword());
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();

	}

}
