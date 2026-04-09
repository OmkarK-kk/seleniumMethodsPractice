package locators;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_with_Text {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		
		driver.get("https://demo.opencart.com/");
		System.out.println(driver.getTitle());
		driver.findElement(By.xpath("//a[text()='Software']")).click();
	//	driver.findElement(By.xpath("//a[contains(text(),'Soft')]")).click();
		

	}

}
