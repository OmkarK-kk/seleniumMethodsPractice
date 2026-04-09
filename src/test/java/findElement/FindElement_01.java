package findElement;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElement_01 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//findElement - find single element
		WebElement d=driver.findElement(By.xpath("//input[@id='name']"));
		d.sendKeys("-0998892");
		
		//FindElements- find list of elements
		List <WebElement> cheboxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
		System.out.println(cheboxes);
		
		List<WebElement> ch = driver.findElements(By.id("ui"));

	}

}
