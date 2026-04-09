package basicMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicMethods {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Get method
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//GetTitle
		String title = driver.getTitle();
		System.out.println(title);
		
		//GetCurrentURL
		String url = driver.getCurrentUrl();
		System.out.println(url);
		
		//GetPageSource
		String pSource = driver.getPageSource();
		System.out.println(pSource);
		
		//getTagName
		String text=  driver.findElement(By.id("name")).getTagName();
		System.out.println(text);
		
		//to close current window
		driver.close();
		
	}

}
