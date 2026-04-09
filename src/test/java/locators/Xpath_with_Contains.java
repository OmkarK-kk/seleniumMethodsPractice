package locators;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_with_Contains {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		
		driver.get("https://testautomationpractice.blogspot.com/");
		System.out.println(driver.getTitle());
		//System.out.println(driver.getPageSource());
		//System.out.println(driver.getCurrentUrl());
	
		driver.findElement(By.xpath("//input[contains(@id,'na')]")).sendKeys("omkar");
		
		driver.findElement(By.xpath("//input[contains(@id, 'ema')]")).sendKeys("omkar@gmail.com");
	}

}
