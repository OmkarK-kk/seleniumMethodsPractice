package actionClassss;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Sliderr {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://jqueryui.com/slider/");
		
		driver.switchTo().frame(0);
		
		WebElement slider1 = driver.findElement(By.xpath("//span[@tabindex='0']"));
		
		Actions act = new Actions(driver);
		
		System.out.println("Default Location :"+slider1.getLocation());
		act.dragAndDropBy(slider1, 50, 10).perform();
		System.out.println("Current Location :"+slider1.getLocation());
		
		System.out.println("Current Location :"+slider1.getLocation().getX()); //Get X value
		System.out.println("Current Location :"+slider1.getLocation().getY()); //Get Y value

	}

}
