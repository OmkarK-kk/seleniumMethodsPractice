package locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class All_Locators {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//ID Locator
		driver.findElement(By.id("name")).sendKeys("Omkar");
		
		//className Locator
		//driver.findElement(By.className("form-control")).sendKeys("okok@gmail.com");
		
		//LinkText
		//driver.findElement(By.linkText("Email:")).sendKeys("okok@gmail.com");
		driver.findElement(By.partialLinkText("Email")).sendKeys("okok@gmail");

	}

}
