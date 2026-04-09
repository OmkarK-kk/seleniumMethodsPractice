package locators;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_StartWith {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//starts-with
		driver.findElement(By.xpath("//input[starts-with(@id,'name')]")).sendKeys("Omkar");
		driver.findElement(By.xpath("//textarea[starts-with(@id,'textarea')]")).sendKeys("Tise");

	}

}
