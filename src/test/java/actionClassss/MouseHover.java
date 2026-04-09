package actionClassss;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.flipkart.com/");
		WebElement Login =driver.findElement(By.xpath("//div[@class='H6-NpN _3N4_BX']"));
		
		Actions act = new Actions(driver);
		act.moveToElement(Login).build().perform();
		
		Actions action = new Actions(driver);
		action.moveToElement(Login).build().perform();
		action.moveToElement(Login).build().perform();

	}

}
