package exceptionss;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class StaleElementUsingWait {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://aaplesarkar.mahaonline.gov.in/en/Registration/Register");
		
		WebElement practice = driver.findElement(By.xpath("//span[text()='Service Information']"));
		practice.click();
		
		driver.navigate().back();
		
		WebElement practice2 = driver.findElement(By.xpath("//span[text()='Service Information']"));
		practice2.click();
		
		
	}

}
