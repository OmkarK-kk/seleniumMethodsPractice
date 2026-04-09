package actionClassss;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardActions_01 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://text-compare.com/");
		driver.findElement(By.id("inputText1")).sendKeys("Welcome to home");
		
		Actions act = new Actions(driver);
		
		//Enter
	//	act.sendKeys(Keys.ENTER).perform();
	//	act.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
		
		//ctrl+A
	//	act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
		
		//ctrl+c
	//	act.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
		
		//ctrl+A+C
		act.keyDown(Keys.CONTROL).sendKeys("A").sendKeys("C").keyUp(Keys.CONTROL).perform();
		
		//TAB
		//act.sendKeys(Keys.TAB).perform();
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		
		//ctrl+V
		act.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();
		
		//backspace
	//	act.sendKeys(Keys.BACK_SPACE).perform();
		act.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		
		//space
	//	act.sendKeys(Keys.SPACE).perform();
		act.keyDown(Keys.SPACE).keyUp(Keys.SPACE).perform();
		
		//ctrl+SHIFT+A
		act.keyDown(Keys.CONTROL).keyDown(Keys.SHIFT).sendKeys("A").keyUp(Keys.SHIFT).keyUp(Keys.CONTROL).perform();
		
	}

}
