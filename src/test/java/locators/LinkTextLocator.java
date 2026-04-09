package locators;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkTextLocator {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		
		driver.get("https://demo.opencart.com/");
		
		
		//LinkText
		/*
		 * driver.findElement(By.linkText("Wish List (0)")).click(); Thread.sleep(20);
		 * driver.findElement(By.linkText("Shopping Cart")).click();
		 */
		  
		//Partial LinkText
		/*
		 * driver.findElement(By.partialLinkText("Soft")).click(); Thread.sleep(40);
		 * driver.findElement(By.partialLinkText("Came")).click();
		 */
		
		//ClassName
		driver.findElement(By.className("list-unstyled")).click();
	}
}
