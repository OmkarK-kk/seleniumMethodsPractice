package actionActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://tutorialsninja.com/demo/index.php");
		
		WebElement desktop = driver.findElement(By.xpath("//a[text()='Desktops']"));
		
		Actions act = new Actions(driver);
		
		//act.contextClick(desktop).perform();
		act.contextClick(desktop).click().perform();

	}

}
