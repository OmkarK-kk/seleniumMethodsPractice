package locators;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassNameLocator {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//driver.findElement(By.className("form-control")).sendKeys("Aman");
		driver.findElement(By.className("form-control")).sendKeys("Amaan@gmail.com");
		driver.findElement(By.className("hasDatepicker")).sendKeys("08/09/2024");


	}

}
