package actionClassss;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver(); 
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement name =driver.findElement(By.xpath("//input[@id='name']"));
		name.sendKeys("Omkar");
		
		Actions act = new Actions(driver);
		//act.doubleClick(name).perform();
		act.doubleClick(name).build().perform();
		act.doubleClick(name).build().perform();
	}

}
