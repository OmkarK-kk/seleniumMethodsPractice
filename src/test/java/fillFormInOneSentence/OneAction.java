package fillFormInOneSentence;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OneAction {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//input[@placeholder='Username']")))
				.click()
				.sendKeys("Admin", Keys.TAB)
				.sendKeys("admin123",Keys.ENTER).build().perform();
		
		

	}

}
