package basicMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get_Methods {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//to get current url
		String url = driver.getCurrentUrl();
		System.out.println(url);
		
		String title = driver.getTitle();
		System.out.println(title);
		
		//String pageSource = driver.getPageSource();
		//System.out.println(pageSource);
		
		String text = driver.findElement(By.xpath("//button[@type='submit']")).getText();
		System.out.println(text);
		
		WebElement upld = driver.findElement(By.xpath("//button[@type='submit']"));
		System.out.println(upld.getTagName());
		
		System.out.println(upld.getCssValue(text));
		
		

	}

}
