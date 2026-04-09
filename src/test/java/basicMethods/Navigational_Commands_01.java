package basicMethods;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigational_Commands_01 {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(2000);
		
		driver.navigate().to("https://www.jquery-az.com/boots/demo.php?ex=63.0_2");
		Thread.sleep(2000);
		
		driver.navigate().back();
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		
		driver.navigate().forward();
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		
		driver.navigate().refresh();

	}

}
