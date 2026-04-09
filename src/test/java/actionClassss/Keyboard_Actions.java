package actionClassss;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Keyboard_Actions {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://text-compare.com/");
		driver.findElement(By.xpath("//textarea[@name='text1']")).sendKeys("Welcome To Automation");
		
		Actions ac = new Actions(driver);
		
		//CTRL+A
		ac.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).build().perform();
		
		//CTRL+C
		ac.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).build().perform();
		
		//TAB
		ac.keyDown(Keys.TAB).keyUp(Keys.TAB).build().perform();
		
		//CTRL+V
		ac.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).build().perform();
		
		//To ENTER
		ac.keyDown(Keys.ENTER).keyUp(Keys.ENTER).build().perform();
		
		//CTRL+SHIFT+A
		//ac.keyDown(Keys.CONTROL).keyDown(Keys.SHIFT).sendKeys("A").keyUp(Keys.SHIFT).keyUp(Keys.CONTROL).perform();	

	}
}
