package exceptionss;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaleElement {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://aaplesarkar.mahaonline.gov.in/en/Registration/Register");
		
		WebElement practice = driver.findElement(By.xpath("//span[text()='Service Information']"));
		practice.click();
		
		driver.navigate().back();
		
		try
		{
			practice.click();
		}
		catch(StaleElementReferenceException e)
		{
			WebElement practice1 = driver.findElement(By.xpath("//span[text()='Service Information']"));
			practice1.click();
		}

	}

}
