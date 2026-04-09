package actionClassss;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop_01 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html#google_vignette");
		WebElement source = driver.findElement(By.id("box2"));
		WebElement dest = driver.findElement(By.id("box105"));
		
		WebElement source1 = driver.findElement(By.id("box5"));
		WebElement dest1 = driver.findElement(By.id("box101"));
		
		Actions act = new Actions(driver);
		act.dragAndDrop(source, dest).build().perform();
		Thread.sleep(2000);
		act.dragAndDrop(source1, dest1).build().perform();
	}

}
